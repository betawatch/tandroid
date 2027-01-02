// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Vibrator;
import android.text.InputFilter;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.Property;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CountDownLatch;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class b92 extends e implements ip5, fq7 {
    public long A0;
    public jlb B0;
    public nlb C0;
    public klb D0;
    public mlb E0;
    public mlb F0;
    public final long G0;
    public LinearLayout H;
    public w8d H0;
    public EditTextBoldCursor I;
    public x8d I0;
    public LinearLayout J;
    public boolean J0;
    public uba K;
    public boolean K0;
    public wre L;
    public boolean L0;
    public wre M;
    public boolean M0;
    public wre N;
    public boolean N0;
    public wre O;
    public boolean O0;
    public wre P;
    public fob P0;
    public k68 Q;
    public usd Q0;
    public wre R;
    public boolean R0;
    public wre S;
    public boolean S0;
    public wre T;
    public boolean T0;
    public mse U;
    public final ArrayList U0;
    public wre V;
    public final x82 V0;
    public LinearLayout W;
    public n39 W0;
    public LinearLayout X;
    public ValueAnimator X0;
    public wre Y;
    public wre Z;
    public vja a;
    public wre a0;
    public bf b;
    public wre b0;
    public UndoView c;
    public wre c0;
    public LinearLayout d;
    public wre d0;
    public id0 e;
    public wre e0;
    public c91 f;
    public wre f0;
    public y82 g0;
    public AnimatorSet h;
    public FrameLayout h0;
    public tte i0;
    public wre j0;
    public wre k0;
    public mn2 l0;
    public mse m0;
    public RadialProgressView n;
    public wre n0;
    public mse o0;
    public wre p0;
    public wre q0;
    public final md0 r;
    public wre r0;
    public final jp5 s;
    public wre s0;
    public wre t0;
    public wre u0;
    public wre v0;
    public zu3 w;
    public mse w0;
    public t1 x;
    public mse x0;
    public by9 y;
    public wre y0;
    public TLRPC.FileLocation z0;

    public b92(Bundle bundle) {
        super(bundle);
        this.U0 = new ArrayList();
        this.V0 = new x82(this);
        this.r = new md0((ave) null);
        this.A0 = bundle.getLong("chat_id", 0L);
        this.G0 = bundle.getLong("user_id", 0L);
        if (this.A0 == 0) {
            this.s = new jp5(0, false, false);
        } else {
            jlb O0 = getMessagesController().O0(Long.valueOf(this.A0));
            this.s = new jp5((O0 == null || !lc2.V(O0)) ? 2 : 1, true, true);
        }
    }

    public static SpannableStringBuilder h0(String str) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        spannableStringBuilder.append((CharSequence) "  d");
        dg4 dg4Var = new dg4(10);
        dg4Var.a.setTypeface(pm.r1("fonts/num.otf"));
        dg4Var.f = eve.v0(null, eve.uk, false);
        dg4Var.n = false;
        spannableStringBuilder.setSpan(dg4Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 0);
        return spannableStringBuilder;
    }

    public static String k0(w8d w8dVar) {
        String str = w8dVar.username;
        if (str != null) {
            return str;
        }
        ArrayList<wad> arrayList = w8dVar.usernames;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            wad wadVar = arrayList.get(i);
            i++;
            wad wadVar2 = wadVar;
            if (wadVar2.active) {
                return wadVar2.username;
            }
        }
        return null;
    }

    @Override // ip5
    public final boolean A() {
        return false;
    }

    public final void A0(boolean z, boolean z2) {
        if (this.n == null) {
            return;
        }
        AnimatorSet animatorSet = this.h;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.h = null;
        }
        if (!z2) {
            RadialProgressView radialProgressView = this.n;
            if (z) {
                radialProgressView.setAlpha(1.0f);
                this.n.setVisibility(0);
                this.f.setAlpha(1.0f);
                this.f.setVisibility(0);
                return;
            }
            radialProgressView.setAlpha(0.0f);
            this.n.setVisibility(4);
            this.f.setAlpha(0.0f);
            this.f.setVisibility(4);
            return;
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.h = animatorSet2;
        RadialProgressView radialProgressView2 = this.n;
        if (z) {
            radialProgressView2.setVisibility(0);
            this.f.setVisibility(0);
            AnimatorSet animatorSet3 = this.h;
            RadialProgressView radialProgressView3 = this.n;
            Property property = View.ALPHA;
            animatorSet3.playTogether(ObjectAnimator.ofFloat(radialProgressView3, (Property<RadialProgressView, Float>) property, 1.0f), ObjectAnimator.ofFloat(this.f, (Property<c91, Float>) property, 1.0f));
        } else {
            Property property2 = View.ALPHA;
            animatorSet2.playTogether(ObjectAnimator.ofFloat(radialProgressView2, (Property<RadialProgressView, Float>) property2, 0.0f), ObjectAnimator.ofFloat(this.f, (Property<c91, Float>) property2, 0.0f));
        }
        this.h.setDuration(180L);
        this.h.addListener(new a8((Object) this, z, (byte) 15));
        this.h.start();
    }

    public final void B0() {
        wre wreVar;
        wre wreVar2;
        w68 w68Var;
        int u0;
        ArrayList<Integer> arrayList;
        k68 k68Var = this.Q;
        if (k68Var != null) {
            jlb jlbVar = this.B0;
            wre wreVar3 = this.S;
            boolean z = (wreVar3 != null && wreVar3.getVisibility() == 0) || ((wreVar = this.V) != null && wreVar.getVisibility() == 0) || ((lc2.n0(this.B0) && lc2.N(this.B0)) || ((wreVar2 = this.R) != null && wreVar2.getVisibility() == 0));
            Paint paint = k68Var.n;
            int i = k68Var.a;
            ave aveVar = k68Var.d;
            if (jlbVar != null) {
                k68Var.w = z;
                k68Var.r = new tre(lw3.m(jlbVar.title, eve.i2.getFontMetricsInt(), false, null, 0), 13.0f, pm.o());
                w68 w68Var2 = k68Var.x;
                if (w68Var2 != null) {
                    w68Var2.e(null);
                }
                xtb xtbVar = jlbVar.emoji_status;
                if (xtbVar instanceof ztb) {
                    ztb ztbVar = (ztb) xtbVar;
                    int i2 = w68.j;
                    int i3 = ztbVar.center_color | (-16777216);
                    w68Var = new w68(i3, i3, i3, ztbVar.document_id);
                    k68Var.x = w68Var;
                } else {
                    if (lc2.I(jlbVar) >= 0) {
                        w68 c = w68.c(i, lc2.I(jlbVar));
                        c.a = pm.M(11.0f);
                        c.d();
                        w68Var = c;
                    } else {
                        w68Var = null;
                    }
                    k68Var.x = w68Var;
                }
                if (w68Var != null) {
                    w68Var.e(k68Var);
                }
                amc amcVar = jlbVar.color;
                if (amcVar instanceof dmc) {
                    dmc dmcVar = (dmc) amcVar;
                    boolean a = aveVar != null ? aveVar.a() : eve.I.o();
                    int i4 = (!a || (dmcVar.flags & 1) == 0) ? dmcVar.accent_color : dmcVar.dark_accent_color;
                    if (!a || (arrayList = dmcVar.dark_colors) == null) {
                        arrayList = dmcVar.colors;
                    }
                    int intValue = arrayList.get(0).intValue() | (-16777216);
                    int intValue2 = arrayList.size() >= 2 ? arrayList.get(1).intValue() | (-16777216) : intValue;
                    int intValue3 = arrayList.size() >= 3 ? arrayList.get(2).intValue() | (-16777216) : intValue;
                    k68Var.r.m(i4);
                    paint.setColor(eve.q1(0.1f, i4));
                    w68 w68Var3 = new w68(intValue, intValue2, intValue3, dmcVar.gift_emoji_id);
                    w68Var3.a = pm.M(11.0f);
                    w68Var3.d();
                    k68Var.y = w68Var3;
                    w68Var3.e(k68Var);
                    return;
                }
                int F = lc2.F(jlbVar);
                if (F < 7) {
                    int i5 = eve.l8[F];
                    k68Var.s = i5;
                    u0 = eve.u0(i5, aveVar);
                } else {
                    vz0 vz0Var = rd7.w1(yhf.w0).K3;
                    hd7 g = vz0Var != null ? vz0Var.g(F) : null;
                    if (g != null) {
                        k68Var.s = -1;
                        u0 = g.f();
                    } else {
                        int i6 = eve.l8[0];
                        k68Var.s = i6;
                        u0 = eve.u0(i6, aveVar);
                    }
                }
                k68Var.r.m(u0);
                paint.setColor(eve.q1(0.1f, u0));
                w68 a2 = w68.a(i, F);
                a2.a = pm.M(11.0f);
                a2.d();
                k68Var.y = a2;
                a2.e(k68Var);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void C0(boolean z, boolean z2) {
        boolean z3;
        int i;
        int i2;
        int i3;
        int i4;
        String str;
        int i5;
        nlb nlbVar;
        String str2;
        int i6;
        String M0;
        wre wreVar;
        wre wreVar2;
        wre wreVar3;
        wre wreVar4;
        String str3;
        int i7;
        wre wreVar5;
        wre wreVar6;
        wre wreVar7;
        wre wreVar8;
        wre wreVar9;
        jlb O0;
        if (z && (O0 = getMessagesController().O0(Long.valueOf(this.A0))) != null) {
            this.B0 = O0;
        }
        boolean t0 = lc2.t0(this.B0);
        mse mseVar = this.U;
        if (mseVar != null) {
            mseVar.setVisibility((this.M == null && this.N == null && ((wreVar7 = this.O) == null || wreVar7.getVisibility() != 0) && (((wreVar8 = this.S) == null || wreVar8.getVisibility() != 0) && ((wreVar9 = this.L) == null || wreVar9.getVisibility() != 0))) ? 8 : 0);
        }
        wre wreVar10 = this.d0;
        if (wreVar10 != null) {
            wreVar10.setVisibility(lc2.T(this.B0) ? 0 : 8);
        }
        wre wreVar11 = this.O;
        if (wreVar11 != null) {
            nlb nlbVar2 = this.C0;
            if (nlbVar2 == null || (!this.N0 && nlbVar2.linked_chat_id == 0)) {
                wreVar11.setVisibility(8);
            } else {
                wreVar11.setVisibility(0);
                if (this.C0.linked_chat_id == 0) {
                    this.O.u(md6.M0(2131751312, "Discussion"), md6.M0(2131751304, "DiscussionInfoShort"), false, R.drawable.msg_discuss, true);
                } else {
                    jlb O02 = getMessagesController().O0(Long.valueOf(this.C0.linked_chat_id));
                    if (O02 == null) {
                        this.O.setVisibility(8);
                    } else if (this.N0) {
                        String K = lc2.K(false, O02);
                        boolean isEmpty = TextUtils.isEmpty(K);
                        wre wreVar12 = this.O;
                        if (isEmpty) {
                            wreVar12.u(md6.M0(2131751312, "Discussion"), O02.title, false, R.drawable.msg_discuss, true);
                        } else {
                            wreVar12.u(md6.M0(2131751312, "Discussion"), b50.i("@", K), false, R.drawable.msg_discuss, true);
                        }
                    } else {
                        String K2 = lc2.K(false, O02);
                        boolean isEmpty2 = TextUtils.isEmpty(K2);
                        wre wreVar13 = this.O;
                        if (isEmpty2) {
                            String M02 = md6.M0(2131748519, "LinkedChannel");
                            String str4 = O02.title;
                            wre wreVar14 = this.V;
                            wreVar13.u(M02, str4, false, R.drawable.msg_channel, wreVar14 != null && wreVar14.getVisibility() == 0);
                        } else {
                            String M03 = md6.M0(2131748519, "LinkedChannel");
                            String i8 = b50.i("@", K2);
                            wre wreVar15 = this.V;
                            wreVar13.u(M03, i8, false, R.drawable.msg_channel, wreVar15 != null && wreVar15.getVisibility() == 0);
                        }
                    }
                }
            }
        }
        wre wreVar16 = this.L;
        if (wreVar16 != null) {
            nlb nlbVar3 = this.C0;
            if (nlbVar3 == null || !nlbVar3.can_set_location) {
                wreVar16.setVisibility(8);
            } else {
                wreVar16.setVisibility(0);
                ykb ykbVar = this.C0.location;
                boolean z4 = ykbVar instanceof zkb;
                wre wreVar17 = this.L;
                if (z4) {
                    wreVar17.q(md6.M0(2131753914, "AttachLocation"), ((zkb) ykbVar).address, z2, true);
                } else {
                    wreVar17.q(md6.M0(2131753914, "AttachLocation"), "Unknown address", z2, true);
                }
            }
        }
        if (this.M != null) {
            nlb nlbVar4 = this.C0;
            if (nlbVar4 == null || !(nlbVar4.location instanceof zkb)) {
                boolean z5 = this.B0.noforwards;
                if (this.N0) {
                    if (t0) {
                        str3 = "TypePublic";
                        i7 = 2131743271;
                    } else if (z5) {
                        str3 = "TypePrivateRestrictedForwards";
                        i7 = 2131743272;
                    } else {
                        str3 = "TypePrivate";
                        i7 = 2131743275;
                    }
                    M0 = md6.M0(i7, str3);
                } else {
                    if (t0) {
                        str2 = "TypePublicGroup";
                        i6 = 2131743270;
                    } else if (z5) {
                        str2 = "TypePrivateGroupRestrictedForwards";
                        i6 = 2131743273;
                    } else {
                        str2 = "TypePrivateGroup";
                        i6 = 2131743274;
                    }
                    M0 = md6.M0(i6, str2);
                }
                String str5 = M0;
                boolean z6 = this.N0;
                wre wreVar18 = this.M;
                if (z6) {
                    String M04 = md6.M0(2131752201, "ChannelType");
                    wre wreVar19 = this.S;
                    wreVar18.u(M04, str5, false, R.drawable.msg_channel, (wreVar19 != null && wreVar19.getVisibility() == 0) || ((wreVar3 = this.O) != null && wreVar3.getVisibility() == 0) || ((wreVar4 = this.V) != null && wreVar4.getVisibility() == 0));
                } else {
                    String M05 = md6.M0(2131749034, "GroupType");
                    wre wreVar20 = this.S;
                    wreVar18.u(M05, str5, false, R.drawable.msg_groups, (wreVar20 != null && wreVar20.getVisibility() == 0) || ((wreVar = this.O) != null && wreVar.getVisibility() == 0) || ((wreVar2 = this.V) != null && wreVar2.getVisibility() == 0));
                }
            } else {
                String M06 = !t0 ? md6.M0(2131743280, "TypeLocationGroupEdit") : String.format(b50.k(new StringBuilder("https://"), getMessagesController().S2, "/%s"), lc2.K(false, this.B0));
                wre wreVar21 = this.M;
                String M07 = md6.M0(2131743281, "TypeLocationGroup");
                wre wreVar22 = this.S;
                wreVar21.u(M07, M06, false, R.drawable.msg_channel, (wreVar22 != null && wreVar22.getVisibility() == 0) || ((wreVar5 = this.O) != null && wreVar5.getVisibility() == 0) || ((wreVar6 = this.V) != null && wreVar6.getVisibility() == 0));
            }
        }
        byte b = 2;
        if (this.S != null) {
            if (!this.O0 || this.J0) {
                str = "ChatHistoryVisible";
                i5 = 2131752152;
            } else {
                str = "ChatHistoryHidden";
                i5 = 2131752156;
            }
            this.S.u(md6.M0(2131752153, "ChatHistoryShort"), md6.M0(i5, str), z2, R.drawable.msg_discuss, this.V != null);
            this.S.setEnabled(!this.J0);
            boolean z7 = (this.J0 || t0 || ((nlbVar = this.C0) != null && (nlbVar.linked_chat_id != 0 || (nlbVar.location instanceof zkb)))) ? false : true;
            ValueAnimator valueAnimator = this.X0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            if (this.S.getAlpha() <= 0.0f && !z7) {
                this.S.setVisibility(8);
                B0();
            } else if (this.S.getVisibility() != 0 || this.S.getAlpha() < 1.0f || !z7) {
                ArrayList arrayList = new ArrayList();
                int i9 = 0;
                boolean z8 = false;
                while (i9 < this.J.getChildCount()) {
                    LinearLayout linearLayout = this.J;
                    if (z8) {
                        arrayList.add(linearLayout.getChildAt(i9));
                    } else if (linearLayout.getChildAt(i9) == this.S) {
                        z8 = true;
                    }
                    i9++;
                    z8 = z8;
                }
                int i10 = 0;
                boolean z9 = false;
                while (i10 < this.x.getChildCount()) {
                    t1 t1Var = this.x;
                    if (z9) {
                        arrayList.add(t1Var.getChildAt(i10));
                    } else if (t1Var.getChildAt(i10) == this.J) {
                        z9 = true;
                    }
                    i10++;
                    z9 = z9;
                }
                if (this.S.getVisibility() != 0) {
                    this.S.setAlpha(0.0f);
                    this.S.setTranslationY((-r5.getHeight()) / 2.0f);
                }
                this.S.setVisibility(0);
                for (int i11 = 0; i11 < arrayList.size(); i11++) {
                    ((View) arrayList.get(i11)).setTranslationY((1.0f - this.S.getAlpha()) * (-this.S.getHeight()));
                }
                wre wreVar23 = this.S;
                if (z2) {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(wreVar23.getAlpha(), z7 ? 1.0f : 0.0f);
                    this.X0 = ofFloat;
                    ofFloat.addUpdateListener(new tl(this, arrayList, (byte) 9));
                    this.X0.addListener(new ux(this, z7, arrayList, b));
                    this.X0.setDuration(320L);
                    this.X0.setInterpolator(q33.h);
                    this.X0.start();
                } else {
                    wreVar23.setAlpha(z7 ? 1.0f : 0.0f);
                    this.S.setTranslationY(((-r5.getHeight()) / 2.0f) * (z7 ? 0.0f : 1.0f));
                    this.S.setScaleY(((z7 ? 1.0f : 0.0f) * 0.8f) + 0.2f);
                    this.S.setVisibility(z7 ? 0 : 8);
                    for (int i12 = 0; i12 < arrayList.size(); i12++) {
                        ((View) arrayList.get(i12)).setTranslationY(0.0f);
                    }
                    this.X0 = null;
                }
            }
        }
        if (this.Y != null) {
            if (this.C0 != null) {
                wre wreVar24 = this.Z;
                if (wreVar24 != null) {
                    if (wreVar24.getParent() == null) {
                        i = 0;
                        this.W.addView(this.Z, this.W.indexOfChild(this.Y) + 1, f2i.o(-1, -2));
                    } else {
                        i = 0;
                    }
                    this.Z.setVisibility(this.C0.requests_pending > 0 ? i : 8);
                } else {
                    i = 0;
                }
                if (!this.N0 || lc2.Y(this.B0)) {
                    boolean T = lc2.T(this.B0);
                    wre wreVar25 = this.Y;
                    if (T) {
                        CharSequence M08 = md6.M0(2131752308, "ChannelMembers");
                        Object[] objArr = new Object[1];
                        objArr[i] = Integer.valueOf(this.C0.participants_count);
                        wreVar25.u(M08, String.format("%d", objArr), false, R.drawable.msg_groups, true);
                    } else {
                        CharSequence M09 = md6.M0(2131752308, "ChannelMembers");
                        Object[] objArr2 = new Object[1];
                        objArr2[i] = Integer.valueOf(this.C0.participants.participants.size());
                        wreVar25.u(M09, String.format("%d", objArr2), false, R.drawable.msg_groups, this.Z.getVisibility() == 0 ? 1 : i);
                    }
                    jlb jlbVar = this.B0;
                    if (!jlbVar.gigagroup || lc2.Y(jlbVar)) {
                        int i13 = this.J0 ? 16 : 15;
                        mlb mlbVar = this.B0.default_banned_rights;
                        if (mlbVar != null) {
                            int i14 = !mlbVar.send_plain ? 1 : 0;
                            if (!mlbVar.edit_rank) {
                                i14++;
                            }
                            i2 = nf2.w0(mlbVar) + i14;
                            mlb mlbVar2 = this.B0.default_banned_rights;
                            if (!mlbVar2.pin_messages) {
                                i2++;
                            }
                            if (!mlbVar2.invite_users) {
                                i2++;
                            }
                            if (this.J0 && !mlbVar2.manage_topics) {
                                i2++;
                            }
                            if (!mlbVar2.change_info) {
                                i2++;
                            }
                            i3 = i13;
                        } else {
                            i2 = i13;
                            i3 = i2;
                        }
                        wre wreVar26 = this.c0;
                        String M010 = md6.M0(2131752262, null);
                        Integer valueOf = Integer.valueOf(i2);
                        Integer valueOf2 = Integer.valueOf(i3);
                        Object[] objArr3 = new Object[2];
                        objArr3[i] = valueOf;
                        objArr3[1] = valueOf2;
                        wreVar26.u(M010, String.format("%d/%d", objArr3), z2, R.drawable.msg_permissions, true);
                        z3 = z2;
                    } else {
                        wre wreVar27 = this.c0;
                        CharSequence M011 = md6.M0(2131752389, null);
                        nlb nlbVar5 = this.C0;
                        Object[] objArr4 = new Object[1];
                        objArr4[i] = Integer.valueOf(Math.max(nlbVar5.banned_count, nlbVar5.kicked_count));
                        CharSequence format = String.format("%d", objArr4);
                        wre wreVar28 = this.d0;
                        wreVar27.u(M011, format, false, R.drawable.msg_user_remove, (wreVar28 == null || wreVar28.getVisibility() != 0) ? i : 1);
                        z3 = z2;
                    }
                    wre wreVar29 = this.Z;
                    if (wreVar29 != null) {
                        CharSequence M012 = md6.M0(2131748241, "MemberRequests");
                        Object[] objArr5 = new Object[1];
                        objArr5[i] = Integer.valueOf(this.C0.requests_pending);
                        CharSequence format2 = String.format("%d", objArr5);
                        wre wreVar30 = this.d0;
                        wreVar29.u(M012, format2, false, R.drawable.msg_requests, (wreVar30 == null || wreVar30.getVisibility() != 0) ? i : 1);
                    }
                } else {
                    wre wreVar31 = this.Y;
                    String M013 = md6.M0(2131752214, "ChannelSubscribers");
                    Object[] objArr6 = new Object[1];
                    objArr6[i] = Integer.valueOf(this.C0.participants_count);
                    wreVar31.u(M013, String.format("%d", objArr6), false, R.drawable.msg_groups, true);
                    wre wreVar32 = this.c0;
                    CharSequence M014 = md6.M0(2131752389, null);
                    nlb nlbVar6 = this.C0;
                    Object[] objArr7 = new Object[1];
                    objArr7[i] = Integer.valueOf(Math.max(nlbVar6.banned_count, nlbVar6.kicked_count));
                    CharSequence format3 = String.format("%d", objArr7);
                    wre wreVar33 = this.d0;
                    wreVar32.u(M014, format3, false, R.drawable.msg_user_remove, (wreVar33 == null || wreVar33.getVisibility() != 0) ? i : 1);
                    z3 = z2;
                }
                wre wreVar34 = this.b0;
                String M015 = md6.M0(2131752454, "ChannelAdministrators");
                boolean T2 = lc2.T(this.B0);
                nlb nlbVar7 = this.C0;
                if (T2) {
                    i4 = nlbVar7.admins_count;
                } else if (nlbVar7 == null) {
                    i4 = 1;
                } else {
                    int size = nlbVar7.participants.participants.size();
                    int i15 = i;
                    int i16 = i15;
                    while (i15 < size) {
                        qnb qnbVar = this.C0.participants.participants.get(i15);
                        if ((qnbVar instanceof snb) || (qnbVar instanceof unb)) {
                            i16++;
                        }
                        i15++;
                    }
                    i4 = i16;
                }
                Object[] objArr8 = new Object[1];
                objArr8[i] = Integer.valueOf(i4);
                wreVar34.u(M015, String.format("%d", objArr8), false, R.drawable.msg_admins, true);
            } else {
                z3 = z2;
                i = 0;
                if (!this.N0 || lc2.Y(this.B0)) {
                    wre wreVar35 = this.Y;
                    String M016 = md6.M0(2131752308, "ChannelMembers");
                    wre wreVar36 = this.d0;
                    wreVar35.o(R.drawable.msg_groups, M016, wreVar36 != null && wreVar36.getVisibility() == 0);
                    boolean z10 = this.B0.gigagroup;
                    wre wreVar37 = this.c0;
                    if (z10) {
                        String M017 = md6.M0(2131752389, null);
                        wre wreVar38 = this.d0;
                        wreVar37.o(R.drawable.msg_chats_remove, M017, wreVar38 != null && wreVar38.getVisibility() == 0);
                    } else {
                        wreVar37.o(R.drawable.msg_permissions, md6.M0(2131752262, null), true);
                    }
                } else {
                    this.Y.o(R.drawable.msg_groups, md6.M0(2131752214, "ChannelSubscribers"), true);
                    wre wreVar39 = this.c0;
                    String M018 = md6.M0(2131752389, null);
                    wre wreVar40 = this.d0;
                    wreVar39.o(R.drawable.msg_chats_remove, M018, wreVar40 != null && wreVar40.getVisibility() == 0);
                }
                this.b0.o(R.drawable.msg_admins, md6.M0(2131752454, "ChannelAdministrators"), true);
            }
            this.T.setVisibility(lc2.w(1, this.B0) ? i : 8);
            F0(z3);
            if (this.C0 == null || !lc2.y(3, this.B0) || (t0 && this.B0.creator)) {
                this.a0.setVisibility(8);
            } else {
                int i17 = this.C0.invitesCount;
                wre wreVar41 = this.a0;
                if (i17 > 0) {
                    wreVar41.u(md6.M0(2131748782, "InviteLinks"), Integer.toString(this.C0.invitesCount), false, R.drawable.msg_link2, true);
                } else {
                    wreVar41.u(md6.M0(2131748782, "InviteLinks"), "1", false, R.drawable.msg_link2, true);
                }
            }
        }
        if (this.P != null) {
            G0(null);
        }
    }

    public final void D0(boolean z) {
        dk3 dk3Var;
        aj3 aj3Var;
        if (getParentLayout() != null) {
            List fragmentStack = getParentLayout().getFragmentStack();
            int i = 0;
            while (i < fragmentStack.size()) {
                if (fragmentStack.get(i) instanceof ku1) {
                    ku1 ku1Var = (ku1) fragmentStack.get(i);
                    if (ku1Var.getArguments().getLong("chat_id") == this.A0) {
                        ((ActionBarLayout) getParentLayout()).c0(ku1Var, false);
                        ku1Var.clearViews();
                        if (((ActionBarLayout) getParentLayout()).b(i, ku1Var)) {
                            jq7.e().j(ku1Var.pa);
                        }
                        if (z && !this.L0) {
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", this.A0);
                            ((ActionBarLayout) getParentLayout()).b(i, new n6f(bundle));
                            i++;
                        }
                    }
                } else if (z && this.L0 && (fragmentStack.get(i) instanceof n6f)) {
                    n6f n6fVar = (n6f) fragmentStack.get(i);
                    if (n6fVar.k() != null && n6fVar.k().id == this.A0) {
                        ((ActionBarLayout) getParentLayout()).c0(n6fVar, false);
                        i--;
                    }
                } else if (z && this.L0 && (fragmentStack.get(i) instanceof dk3) && (dk3Var = (dk3) fragmentStack.get(i)) != null && (aj3Var = dk3Var.K3) != null && aj3Var.c()) {
                    dk3Var.K3.a();
                }
                i++;
            }
        }
    }

    public final void E0() {
        if (this.p0 == null) {
            return;
        }
        if (this.H0.usernames.size() <= 1) {
            this.p0.u(md6.M0(2131752948, null), "t.me/" + this.H0.username, false, R.drawable.msg_link2, true);
            return;
        }
        ArrayList<wad> arrayList = this.H0.usernames;
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            wad wadVar = arrayList.get(i2);
            i2++;
            if (wadVar.active) {
                i++;
            }
        }
        this.p0.u(md6.M0(2131752947, null), md6.a0(null, null, 2131752946, Integer.valueOf(i), Integer.valueOf(this.H0.usernames.size())), false, R.drawable.msg_link2, true);
    }

    public final void F0(boolean z) {
        String str;
        String str2;
        int i;
        nlb P0 = getMessagesController().P0(this.A0);
        boolean V = lc2.V(this.B0);
        fob fobVar = this.P0;
        if (fobVar == null || (fobVar instanceof hob)) {
            String M0 = md6.M0(2131745910, null);
            if (P0 == null || !P0.paid_reactions_available) {
                str = M0;
                this.T.u(md6.M0(2131745918, null), str, z, R.drawable.msg_reactions2, true);
            }
            str2 = "1";
        } else if (fobVar instanceof iob) {
            iob iobVar = (iob) fobVar;
            int i2 = 0;
            for (0; i < iobVar.reactions.size(); i + 1) {
                zpc zpcVar = iobVar.reactions.get(i);
                if (zpcVar instanceof eqc) {
                    tfb tfbVar = (tfb) getMediaDataController().r.get(((eqc) zpcVar).emoticon);
                    if (tfbVar != null) {
                        if (tfbVar.inactive) {
                        }
                        i2++;
                    }
                } else {
                    i = zpcVar instanceof dqc ? 0 : i + 1;
                    i2++;
                }
            }
            if (V) {
                if (P0 != null && P0.paid_reactions_available) {
                    i2++;
                }
                str2 = i2 == 0 ? md6.M0(2131745910, null) : String.valueOf(i2);
            } else {
                int min = Math.min(getMediaDataController().n.size(), i2);
                str2 = min == 0 ? md6.M0(2131745910, null) : md6.a0(null, null, 2131745915, Integer.valueOf(min), Integer.valueOf(getMediaDataController().n.size()));
            }
        } else {
            str2 = md6.M0(2131745917, null);
        }
        str = str2;
        this.T.u(md6.M0(2131745918, null), str, z, R.drawable.msg_reactions2, true);
    }

    public final void G0(Long l) {
        jlb jlbVar = this.B0;
        if (jlbVar == null || this.P == null) {
            return;
        }
        long j = 0;
        if (!(l != null ? l.longValue() >= 0 : jlbVar.broadcast_messages_allowed)) {
            this.P.u(md6.M0(2131746627, null), md6.M0(2131746617, null), false, R.drawable.msg_markunread, true);
            return;
        }
        jlb O0 = getMessagesController().O0(Long.valueOf(this.B0.linked_monoforum_id));
        if (l != null) {
            j = l.longValue();
        } else if (O0 != null) {
            j = O0.send_paid_messages_stars;
        }
        this.P.u(md6.M0(2131746627, null), oxa.j1(false, md6.a0(null, null, 2131746601, Long.valueOf(j)), 0.66f, null), false, R.drawable.msg_markunread, true);
    }

    @Override // ip5
    public final void M(float f) {
        RadialProgressView radialProgressView = this.n;
        if (radialProgressView == null) {
            return;
        }
        radialProgressView.setProgress(f);
    }

    @Override // ip5
    public final void N(qzb qzbVar, qzb qzbVar2, double d, String str, qnc qncVar, qnc qncVar2, boolean z, hbd hbdVar) {
        pm.h3(new ni1(this, qncVar2, qzbVar, qzbVar2, hbdVar, qncVar, d, str));
    }

    @Override // ip5
    public final void V(boolean z, boolean z2) {
        RadialProgressView radialProgressView = this.n;
        if (radialProgressView == null) {
            return;
        }
        radialProgressView.setProgress(0.0f);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(eve.g6));
        hashSet.add(Integer.valueOf(eve.qj));
        hashSet.add(Integer.valueOf(eve.pj));
        hashSet.add(Integer.valueOf(eve.oj));
        hashSet.add(Integer.valueOf(eve.O7));
        hashSet.add(Integer.valueOf(eve.N7));
        hashSet.add(Integer.valueOf(eve.M7));
        hashSet.add(Integer.valueOf(eve.L7));
        hashSet.add(Integer.valueOf(eve.K7));
        hashSet.add(Integer.valueOf(eve.J7));
        hashSet.add(Integer.valueOf(eve.I7));
        hashSet.add(Integer.valueOf(eve.D7));
        hashSet.add(Integer.valueOf(eve.v6));
        hashSet.add(Integer.valueOf(eve.V6));
        hashSet.add(Integer.valueOf(eve.t6));
        hashSet.add(Integer.valueOf(eve.n8));
        hashSet.add(Integer.valueOf(eve.u8));
        hashSet.add(Integer.valueOf(eve.p8));
    }

    /* JADX WARN: Removed duplicated region for block: B:149:0x0852  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x08b6  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x094d  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x098c  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x09ae  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x09e8  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0a0f  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0a1c  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0a29  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x0a56  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x0873  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x1080  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x108d  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x10ef  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x111b  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x1123  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x10f4  */
    /* JADX WARN: Type inference failed for: r23v10 */
    /* JADX WARN: Type inference failed for: r23v12 */
    /* JADX WARN: Type inference failed for: r23v13 */
    /* JADX WARN: Type inference failed for: r23v4, types: [boolean] */
    @Override // org.telegram.ui.ActionBar.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View createView(Context context) {
        ?? r23;
        int i;
        int i2;
        Context context2;
        Integer num;
        final b92 b92Var;
        bwe bweVar;
        int i3;
        int i4;
        Integer num2;
        boolean z;
        CharSequence j1;
        igb igbVar;
        igb igbVar2;
        jlb jlbVar;
        w8d w8dVar;
        final b92 b92Var2;
        jlb jlbVar2;
        nlb nlbVar;
        long j;
        long j2;
        boolean z2;
        String format;
        int i5;
        boolean z3;
        wre wreVar;
        wre wreVar2;
        int i6;
        wre wreVar3;
        wre wreVar4;
        wre wreVar5;
        wre wreVar6;
        nlb nlbVar2;
        int i7;
        Context context3;
        FrameLayout frameLayout;
        nlb nlbVar3;
        final byte b = 1;
        setHasOwnBackground(true);
        zu3 zu3Var = this.w;
        if (zu3Var != null) {
            zu3Var.q();
        }
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setActionBarMenuOnItemClick(new u8(this, (byte) 25));
        jz0 jz0Var = new jz0(this, context, (byte) 2);
        jz0Var.setOnTouchListener(new a42((byte) 1));
        this.fragmentView = jz0Var;
        t1 t1Var = new t1(context, (byte) 13);
        this.x = t1Var;
        by9 by9Var = new by9(context, this.x, this.resourceProvider, false);
        this.y = by9Var;
        by9Var.setFillViewport(true);
        this.y.setDrawBackground(true);
        jz0Var.addView(this.y, f2i.c(-1.0f, -1));
        this.y.addView(t1Var, new FrameLayout.LayoutParams(-1, -2));
        t1Var.setOrientation(1);
        this.simpleActionBar.setTitle(md6.L0(2131752346));
        LinearLayout linearLayout = new LinearLayout(context);
        this.d = linearLayout;
        linearLayout.setOrientation(1);
        LinearLayout linearLayout2 = this.d;
        int i8 = eve.X5;
        fwe.h(i8, null, linearLayout2);
        t1Var.addView(this.d, f2i.o(-1, -2));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.d.addView(frameLayout2, f2i.o(-1, -2));
        byte b2 = 3;
        id0 id0Var = new id0(b2, context, this);
        this.e = id0Var;
        id0Var.setRoundRadius(this.J0 ? pm.M(16.0f) : pm.M(32.0f));
        if (this.H0 != null || lc2.d(this.B0)) {
            id0 id0Var2 = this.e;
            boolean z4 = md6.a0;
            frameLayout2.addView(id0Var2, f2i.d(64, 64.0f, (z4 ? 5 : 3) | 48, z4 ? 0.0f : 16.0f, 12.0f, z4 ? 16.0f : 0.0f, 8.0f));
            Paint paint = new Paint(1);
            paint.setColor(1426063360);
            c91 c91Var = new c91(this, context, paint, b2);
            this.f = c91Var;
            boolean z5 = md6.a0;
            frameLayout2.addView(c91Var, f2i.d(64, 64.0f, (z5 ? 5 : 3) | 48, z5 ? 0.0f : 16.0f, 12.0f, z5 ? 16.0f : 0.0f, 8.0f));
            RadialProgressView radialProgressView = new RadialProgressView(context);
            this.n = radialProgressView;
            radialProgressView.setSize(pm.M(30.0f));
            this.n.setProgressColor(-1);
            this.n.setNoProgress(false);
            RadialProgressView radialProgressView2 = this.n;
            boolean z6 = md6.a0;
            frameLayout2.addView(radialProgressView2, f2i.d(64, 64.0f, (z6 ? 5 : 3) | 48, z6 ? 0.0f : 16.0f, 12.0f, z6 ? 16.0f : 0.0f, 8.0f));
            A0(false, false);
            this.d.setOnClickListener(new View.OnClickListener(this) { // from class: n82
                public final /* synthetic */ b92 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b3 = b;
                    vo5 vo5Var = null;
                    byte b4 = 4;
                    b92 b92Var3 = this.b;
                    switch (b3) {
                        case 0:
                            Bundle h = s98.h(9, "chatMode");
                            h.putLong("chat_id", b92Var3.A0);
                            h.putLong("welcome_messages_chat_id", b92Var3.A0);
                            b92Var3.presentFragment(new ku1(h));
                            break;
                        case 1:
                            x82 x82Var = b92Var3.V0;
                            long j3 = b92Var3.G0;
                            if (!b92Var3.s.g()) {
                                w8d b22 = j3 == 0 ? null : b92Var3.getMessagesController().b2(Long.valueOf(j3));
                                if (b22 == null) {
                                    jlb O0 = b92Var3.getMessagesController().O0(Long.valueOf(b92Var3.A0));
                                    cob cobVar = O0.photo;
                                    if (cobVar != null && cobVar.photo_big != null) {
                                        PhotoViewer.s0().U1(null, b92Var3, null);
                                        cob cobVar2 = O0.photo;
                                        int i9 = cobVar2.dc_id;
                                        if (i9 != 0) {
                                            cobVar2.photo_big.dc_id = i9;
                                        }
                                        nlb nlbVar4 = b92Var3.C0;
                                        if (nlbVar4 != null) {
                                            TLRPC.Photo photo = nlbVar4.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                vo5Var = vo5.i(b92Var3.C0.chat_photo.video_sizes.get(0), b92Var3.C0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.s0().n1(null, O0.photo.photo_big, null, vo5Var, null, null, null, 0, x82Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    u9d u9dVar = b22.photo;
                                    if (u9dVar != null && u9dVar.photo_big != null) {
                                        PhotoViewer.s0().U1(null, b92Var3, null);
                                        u9d u9dVar2 = b22.photo;
                                        int i10 = u9dVar2.dc_id;
                                        if (i10 != 0) {
                                            u9dVar2.photo_big.dc_id = i10;
                                        }
                                        PhotoViewer.s0().n1(null, b22.photo.photo_big, null, null, null, null, null, 0, x82Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", b92Var3.A0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            nf2 nf2Var = new nf2(bundle);
                            nf2Var.J0(b92Var3.C0);
                            b92Var3.presentFragment(nf2Var);
                            break;
                        case 3:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", b92Var3.A0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            nf2 nf2Var2 = new nf2(bundle2);
                            nf2Var2.J0(b92Var3.C0);
                            b92Var3.presentFragment(nf2Var2);
                            break;
                        case 4:
                            b92Var3.presentFragment(new sv0(b92Var3.A0));
                            break;
                        case 5:
                            b92Var3.presentFragment(new gh1(-b92Var3.A0));
                            break;
                        case 6:
                            b92Var3.presentFragment(new pg1(b92Var3.B0));
                            break;
                        case 7:
                            b92Var3.presentFragment(tza.k0(false, b92Var3.B0));
                            break;
                        case 8:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", b92Var3.G0);
                            b92Var3.presentFragment(new sf1(bundle3));
                            break;
                        case 9:
                            b92Var3.presentFragment(new fc(b92Var3.G0));
                            break;
                        case 10:
                            i4h.u(view.getContext(), "https://t.me/BotFather?start=" + b92.k0(b92Var3.H0) + "-intro");
                            break;
                        case 11:
                            i4h.u(view.getContext(), "https://t.me/BotFather?start=" + b92.k0(b92Var3.H0) + "-commands");
                            break;
                        case 12:
                            b92Var3.v0();
                            break;
                        case 13:
                            i4h.u(view.getContext(), "https://t.me/BotFather?start=" + b92.k0(b92Var3.H0));
                            break;
                        case 14:
                            b92Var3.p0();
                            break;
                        case 15:
                            b92 b92Var4 = this.b;
                            sk.r(b92Var4, false, b92Var4.B0, null, false, true, true, false, new t82(b92Var4, (byte) 5));
                            break;
                        case 16:
                            if (pm.L1(b92Var3)) {
                                qe6 qe6Var = new qe6(4);
                                qe6Var.p0 = -b92Var3.A0;
                                nlb nlbVar5 = b92Var3.C0;
                                if (nlbVar5 != null) {
                                    ykb ykbVar = nlbVar5.location;
                                    if (ykbVar instanceof zkb) {
                                        qe6Var.L0 = (zkb) ykbVar;
                                    }
                                }
                                qe6Var.P0 = new t82(b92Var3, (byte) 7);
                                b92Var3.presentFragment(qe6Var);
                                break;
                            }
                            break;
                        case 17:
                            long j4 = b92Var3.A0;
                            wre wreVar7 = b92Var3.L;
                            m92 m92Var = new m92(j4, wreVar7 != null && wreVar7.getVisibility() == 0);
                            nlb nlbVar6 = b92Var3.C0;
                            m92Var.c0 = nlbVar6;
                            if (nlbVar6 != null) {
                                cvb cvbVar = nlbVar6.exported_invite;
                                if (cvbVar != null) {
                                    m92Var.p0 = cvbVar;
                                } else {
                                    m92Var.j0(false);
                                }
                            }
                            b92Var3.presentFragment(m92Var);
                            break;
                        case 18:
                            m92 m92Var2 = new m92(b92Var3.A0, false);
                            m92Var2.u0 = true;
                            b92Var3.presentFragment(m92Var2);
                            break;
                        case 19:
                            long j5 = b92Var3.A0;
                            ba2 ba2Var = new ba2(null);
                            ba2Var.w = new ArrayList();
                            ba2Var.S = false;
                            ba2Var.T = false;
                            ba2Var.I = j5;
                            jlb O02 = ba2Var.getMessagesController().O0(Long.valueOf(j5));
                            ba2Var.f = O02;
                            ba2Var.s = lc2.T(O02) && !ba2Var.f.megagroup;
                            ba2Var.h = b92Var3.C0;
                            b92Var3.presentFragment(ba2Var);
                            break;
                        case 20:
                            ql8 ql8Var = new ql8(b92Var3.A0);
                            ql8Var.s = new t82(b92Var3, b4);
                            b92Var3.presentFragment(ql8Var);
                            break;
                        case 21:
                            b92Var3.l0();
                            break;
                        case 22:
                            de5 de5Var = new de5(-b92Var3.B0.id);
                            de5Var.c = b92Var3.Q0;
                            de5Var.p0 = b92Var3;
                            b92Var3.presentFragment(de5Var);
                            break;
                        case 23:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", b92Var3.A0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(b92Var3.N0 || b92Var3.B0.gigagroup) || lc2.Y(b92Var3.B0)) ? 3 : 0);
                            nf2 nf2Var3 = new nf2(bundle4);
                            nf2Var3.J0(b92Var3.C0);
                            b92Var3.presentFragment(nf2Var3);
                            break;
                        case 24:
                            ul6 ul6Var = new ul6(b92Var3.A0, 0, 0L);
                            nlb nlbVar7 = b92Var3.C0;
                            ul6Var.u0(nlbVar7, nlbVar7.exported_invite);
                            b92Var3.presentFragment(ul6Var);
                            break;
                        default:
                            if (!lc2.V(b92Var3.B0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", b92Var3.A0);
                                vc2 vc2Var = new vc2(bundle5);
                                nlb nlbVar8 = b92Var3.C0;
                                vc2Var.b = nlbVar8;
                                if (nlbVar8 != null) {
                                    if (vc2Var.a == null) {
                                        vc2Var.a = vc2Var.getMessagesController().O0(Long.valueOf(vc2Var.c));
                                    }
                                    vc2Var.d = new ArrayList();
                                    fob fobVar = nlbVar8.available_reactions;
                                    if (fobVar instanceof gob) {
                                        vc2Var.w = (byte) 0;
                                    } else if (fobVar instanceof hob) {
                                        vc2Var.w = (byte) 2;
                                    } else if (fobVar instanceof iob) {
                                        iob iobVar = (iob) fobVar;
                                        while (r9 < iobVar.reactions.size()) {
                                            if (iobVar.reactions.get(r9) instanceof eqc) {
                                                vc2Var.d.add(((eqc) iobVar.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        vc2Var.w = (byte) 1;
                                    }
                                }
                                b92Var3.presentFragment(vc2Var);
                                break;
                            } else {
                                b92Var3.presentFragment(new m82(b92Var3.A0, b92Var3.C0));
                                break;
                            }
                    }
                }
            });
        } else {
            id0 id0Var3 = this.e;
            boolean z7 = md6.a0;
            frameLayout2.addView(id0Var3, f2i.d(64, 64.0f, (z7 ? 5 : 3) | 48, z7 ? 0.0f : 16.0f, 12.0f, z7 ? 16.0f : 0.0f, 12.0f));
        }
        zu3 zu3Var2 = new zu3(context, jz0Var, this);
        this.w = zu3Var2;
        long j3 = this.G0;
        if (j3 != 0) {
            r23 = 0;
            zu3Var2.setHint(md6.L0(2131752967));
        } else if (this.N0) {
            zu3Var2.setHint(md6.M0(2131751047, "EnterChannelName"));
            r23 = false;
        } else {
            zu3Var2.setHint(md6.M0(2131749064, "GroupName"));
            r23 = false;
        }
        zu3 zu3Var3 = this.w;
        jlb jlbVar3 = this.B0;
        zu3Var3.setEnabled((jlbVar3 != null || lc2.d(jlbVar3)) ? true : r23);
        zu3 zu3Var4 = this.w;
        zu3Var4.setFocusable(zu3Var4.isEnabled());
        this.w.getEditText().addTextChangedListener(new u(this, (byte) 14));
        InputFilter[] inputFilterArr = new InputFilter[1];
        inputFilterArr[r23] = new InputFilter.LengthFilter(128);
        this.w.setFilters(inputFilterArr);
        zu3 zu3Var5 = this.w;
        boolean z8 = md6.a0;
        frameLayout2.addView(zu3Var5, f2i.d(-1, -2.0f, 16, z8 ? 5.0f : 96.0f, 0.0f, z8 ? 96.0f : 5.0f, 0.0f));
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.H = linearLayout3;
        linearLayout3.setOrientation(1);
        t1Var.addView(this.H, f2i.o(-1, -2));
        final byte b3 = 12;
        if (this.H0 != null || lc2.d(this.B0)) {
            y82 y82Var = new y82(context);
            this.g0 = y82Var;
            fwe.Q(y82Var, eve.L0(r23), null, fwe.M(eve.c6));
            this.g0.g(eve.p6, eve.o6);
            this.g0.setOnClickListener(new View.OnClickListener(this) { // from class: n82
                public final /* synthetic */ b92 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b32 = b3;
                    vo5 vo5Var = null;
                    byte b4 = 4;
                    b92 b92Var3 = this.b;
                    switch (b32) {
                        case 0:
                            Bundle h = s98.h(9, "chatMode");
                            h.putLong("chat_id", b92Var3.A0);
                            h.putLong("welcome_messages_chat_id", b92Var3.A0);
                            b92Var3.presentFragment(new ku1(h));
                            break;
                        case 1:
                            x82 x82Var = b92Var3.V0;
                            long j32 = b92Var3.G0;
                            if (!b92Var3.s.g()) {
                                w8d b22 = j32 == 0 ? null : b92Var3.getMessagesController().b2(Long.valueOf(j32));
                                if (b22 == null) {
                                    jlb O0 = b92Var3.getMessagesController().O0(Long.valueOf(b92Var3.A0));
                                    cob cobVar = O0.photo;
                                    if (cobVar != null && cobVar.photo_big != null) {
                                        PhotoViewer.s0().U1(null, b92Var3, null);
                                        cob cobVar2 = O0.photo;
                                        int i9 = cobVar2.dc_id;
                                        if (i9 != 0) {
                                            cobVar2.photo_big.dc_id = i9;
                                        }
                                        nlb nlbVar4 = b92Var3.C0;
                                        if (nlbVar4 != null) {
                                            TLRPC.Photo photo = nlbVar4.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                vo5Var = vo5.i(b92Var3.C0.chat_photo.video_sizes.get(0), b92Var3.C0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.s0().n1(null, O0.photo.photo_big, null, vo5Var, null, null, null, 0, x82Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    u9d u9dVar = b22.photo;
                                    if (u9dVar != null && u9dVar.photo_big != null) {
                                        PhotoViewer.s0().U1(null, b92Var3, null);
                                        u9d u9dVar2 = b22.photo;
                                        int i10 = u9dVar2.dc_id;
                                        if (i10 != 0) {
                                            u9dVar2.photo_big.dc_id = i10;
                                        }
                                        PhotoViewer.s0().n1(null, b22.photo.photo_big, null, null, null, null, null, 0, x82Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", b92Var3.A0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            nf2 nf2Var = new nf2(bundle);
                            nf2Var.J0(b92Var3.C0);
                            b92Var3.presentFragment(nf2Var);
                            break;
                        case 3:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", b92Var3.A0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            nf2 nf2Var2 = new nf2(bundle2);
                            nf2Var2.J0(b92Var3.C0);
                            b92Var3.presentFragment(nf2Var2);
                            break;
                        case 4:
                            b92Var3.presentFragment(new sv0(b92Var3.A0));
                            break;
                        case 5:
                            b92Var3.presentFragment(new gh1(-b92Var3.A0));
                            break;
                        case 6:
                            b92Var3.presentFragment(new pg1(b92Var3.B0));
                            break;
                        case 7:
                            b92Var3.presentFragment(tza.k0(false, b92Var3.B0));
                            break;
                        case 8:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", b92Var3.G0);
                            b92Var3.presentFragment(new sf1(bundle3));
                            break;
                        case 9:
                            b92Var3.presentFragment(new fc(b92Var3.G0));
                            break;
                        case 10:
                            i4h.u(view.getContext(), "https://t.me/BotFather?start=" + b92.k0(b92Var3.H0) + "-intro");
                            break;
                        case 11:
                            i4h.u(view.getContext(), "https://t.me/BotFather?start=" + b92.k0(b92Var3.H0) + "-commands");
                            break;
                        case 12:
                            b92Var3.v0();
                            break;
                        case 13:
                            i4h.u(view.getContext(), "https://t.me/BotFather?start=" + b92.k0(b92Var3.H0));
                            break;
                        case 14:
                            b92Var3.p0();
                            break;
                        case 15:
                            b92 b92Var4 = this.b;
                            sk.r(b92Var4, false, b92Var4.B0, null, false, true, true, false, new t82(b92Var4, (byte) 5));
                            break;
                        case 16:
                            if (pm.L1(b92Var3)) {
                                qe6 qe6Var = new qe6(4);
                                qe6Var.p0 = -b92Var3.A0;
                                nlb nlbVar5 = b92Var3.C0;
                                if (nlbVar5 != null) {
                                    ykb ykbVar = nlbVar5.location;
                                    if (ykbVar instanceof zkb) {
                                        qe6Var.L0 = (zkb) ykbVar;
                                    }
                                }
                                qe6Var.P0 = new t82(b92Var3, (byte) 7);
                                b92Var3.presentFragment(qe6Var);
                                break;
                            }
                            break;
                        case 17:
                            long j4 = b92Var3.A0;
                            wre wreVar7 = b92Var3.L;
                            m92 m92Var = new m92(j4, wreVar7 != null && wreVar7.getVisibility() == 0);
                            nlb nlbVar6 = b92Var3.C0;
                            m92Var.c0 = nlbVar6;
                            if (nlbVar6 != null) {
                                cvb cvbVar = nlbVar6.exported_invite;
                                if (cvbVar != null) {
                                    m92Var.p0 = cvbVar;
                                } else {
                                    m92Var.j0(false);
                                }
                            }
                            b92Var3.presentFragment(m92Var);
                            break;
                        case 18:
                            m92 m92Var2 = new m92(b92Var3.A0, false);
                            m92Var2.u0 = true;
                            b92Var3.presentFragment(m92Var2);
                            break;
                        case 19:
                            long j5 = b92Var3.A0;
                            ba2 ba2Var = new ba2(null);
                            ba2Var.w = new ArrayList();
                            ba2Var.S = false;
                            ba2Var.T = false;
                            ba2Var.I = j5;
                            jlb O02 = ba2Var.getMessagesController().O0(Long.valueOf(j5));
                            ba2Var.f = O02;
                            ba2Var.s = lc2.T(O02) && !ba2Var.f.megagroup;
                            ba2Var.h = b92Var3.C0;
                            b92Var3.presentFragment(ba2Var);
                            break;
                        case 20:
                            ql8 ql8Var = new ql8(b92Var3.A0);
                            ql8Var.s = new t82(b92Var3, b4);
                            b92Var3.presentFragment(ql8Var);
                            break;
                        case 21:
                            b92Var3.l0();
                            break;
                        case 22:
                            de5 de5Var = new de5(-b92Var3.B0.id);
                            de5Var.c = b92Var3.Q0;
                            de5Var.p0 = b92Var3;
                            b92Var3.presentFragment(de5Var);
                            break;
                        case 23:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", b92Var3.A0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(b92Var3.N0 || b92Var3.B0.gigagroup) || lc2.Y(b92Var3.B0)) ? 3 : 0);
                            nf2 nf2Var3 = new nf2(bundle4);
                            nf2Var3.J0(b92Var3.C0);
                            b92Var3.presentFragment(nf2Var3);
                            break;
                        case 24:
                            ul6 ul6Var = new ul6(b92Var3.A0, 0, 0L);
                            nlb nlbVar7 = b92Var3.C0;
                            ul6Var.u0(nlbVar7, nlbVar7.exported_invite);
                            b92Var3.presentFragment(ul6Var);
                            break;
                        default:
                            if (!lc2.V(b92Var3.B0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", b92Var3.A0);
                                vc2 vc2Var = new vc2(bundle5);
                                nlb nlbVar8 = b92Var3.C0;
                                vc2Var.b = nlbVar8;
                                if (nlbVar8 != null) {
                                    if (vc2Var.a == null) {
                                        vc2Var.a = vc2Var.getMessagesController().O0(Long.valueOf(vc2Var.c));
                                    }
                                    vc2Var.d = new ArrayList();
                                    fob fobVar = nlbVar8.available_reactions;
                                    if (fobVar instanceof gob) {
                                        vc2Var.w = (byte) 0;
                                    } else if (fobVar instanceof hob) {
                                        vc2Var.w = (byte) 2;
                                    } else if (fobVar instanceof iob) {
                                        iob iobVar = (iob) fobVar;
                                        while (r9 < iobVar.reactions.size()) {
                                            if (iobVar.reactions.get(r9) instanceof eqc) {
                                                vc2Var.d.add(((eqc) iobVar.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        vc2Var.w = (byte) 1;
                                    }
                                }
                                b92Var3.presentFragment(vc2Var);
                                break;
                            } else {
                                b92Var3.presentFragment(new m82(b92Var3.A0, b92Var3.C0));
                                break;
                            }
                    }
                }
            });
            this.H.addView(this.g0, f2i.o(-1, -2));
        }
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.I = editTextBoldCursor;
        editTextBoldCursor.setTextSize(1, 16.0f);
        fwe.E(this.I, eve.B6);
        EditTextBoldCursor editTextBoldCursor2 = this.I;
        int i9 = eve.A6;
        fwe.X(editTextBoldCursor2, i9, null);
        int i10 = r23;
        this.I.setPadding(i10, i10, i10, pm.M(6.0f));
        this.I.setBackgroundDrawable(null);
        this.I.setGravity(md6.a0 ? 5 : 3);
        this.I.setInputType(180225);
        this.I.setImeOptions(6);
        this.I.setEnabled(this.H0 != null || lc2.d(this.B0));
        EditTextBoldCursor editTextBoldCursor3 = this.I;
        editTextBoldCursor3.setFocusable(editTextBoldCursor3.isEnabled());
        this.I.setFilters(new InputFilter[]{new InputFilter.LengthFilter(jq7.d4)});
        this.I.setHint(md6.M0(2131751383, "DescriptionOptionalPlaceholder"));
        fwe.u(this.I, i9);
        this.I.setCursorSize(pm.M(20.0f));
        this.I.setCursorWidth(1.5f);
        boolean isEnabled = this.I.isEnabled();
        LinearLayout linearLayout4 = this.H;
        EditTextBoldCursor editTextBoldCursor4 = this.I;
        if (isEnabled) {
            linearLayout4.addView(editTextBoldCursor4, f2i.k(23.0f, 15.0f, 23.0f, 9.0f, -1, -2));
        } else {
            linearLayout4.addView(editTextBoldCursor4, f2i.k(23.0f, 12.0f, 23.0f, 6.0f, -1, -2));
        }
        this.I.setOnEditorActionListener(new u6(this, (byte) 8));
        this.I.addTextChangedListener(new z82());
        uba ubaVar = new uba(context);
        this.K = ubaVar;
        t1Var.addView(ubaVar, f2i.o(-1, -2));
        LinearLayout linearLayout5 = new LinearLayout(context);
        this.J = linearLayout5;
        linearLayout5.setOrientation(1);
        t1Var.addView(this.J, f2i.o(-1, -2));
        jlb jlbVar4 = this.B0;
        if (jlbVar4 != null) {
            if (jlbVar4.megagroup && ((nlbVar3 = this.C0) == null || nlbVar3.can_set_location)) {
                wre wreVar7 = new wre(context);
                this.L = wreVar7;
                fwe.Q(wreVar7, eve.L0(true), fwe.M(i8), fwe.M(eve.c6));
                this.J.addView(this.L, f2i.o(-1, -2));
                final byte b4 = 16;
                this.L.setOnClickListener(new View.OnClickListener(this) { // from class: n82
                    public final /* synthetic */ b92 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b32 = b4;
                        vo5 vo5Var = null;
                        byte b42 = 4;
                        b92 b92Var3 = this.b;
                        switch (b32) {
                            case 0:
                                Bundle h = s98.h(9, "chatMode");
                                h.putLong("chat_id", b92Var3.A0);
                                h.putLong("welcome_messages_chat_id", b92Var3.A0);
                                b92Var3.presentFragment(new ku1(h));
                                break;
                            case 1:
                                x82 x82Var = b92Var3.V0;
                                long j32 = b92Var3.G0;
                                if (!b92Var3.s.g()) {
                                    w8d b22 = j32 == 0 ? null : b92Var3.getMessagesController().b2(Long.valueOf(j32));
                                    if (b22 == null) {
                                        jlb O0 = b92Var3.getMessagesController().O0(Long.valueOf(b92Var3.A0));
                                        cob cobVar = O0.photo;
                                        if (cobVar != null && cobVar.photo_big != null) {
                                            PhotoViewer.s0().U1(null, b92Var3, null);
                                            cob cobVar2 = O0.photo;
                                            int i92 = cobVar2.dc_id;
                                            if (i92 != 0) {
                                                cobVar2.photo_big.dc_id = i92;
                                            }
                                            nlb nlbVar4 = b92Var3.C0;
                                            if (nlbVar4 != null) {
                                                TLRPC.Photo photo = nlbVar4.chat_photo;
                                                if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                    vo5Var = vo5.i(b92Var3.C0.chat_photo.video_sizes.get(0), b92Var3.C0.chat_photo);
                                                }
                                            }
                                            PhotoViewer.s0().n1(null, O0.photo.photo_big, null, vo5Var, null, null, null, 0, x82Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    } else {
                                        u9d u9dVar = b22.photo;
                                        if (u9dVar != null && u9dVar.photo_big != null) {
                                            PhotoViewer.s0().U1(null, b92Var3, null);
                                            u9d u9dVar2 = b22.photo;
                                            int i102 = u9dVar2.dc_id;
                                            if (i102 != 0) {
                                                u9dVar2.photo_big.dc_id = i102;
                                            }
                                            PhotoViewer.s0().n1(null, b22.photo.photo_big, null, null, null, null, null, 0, x82Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    }
                                }
                                break;
                            case 2:
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", b92Var3.A0);
                                bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                nf2 nf2Var = new nf2(bundle);
                                nf2Var.J0(b92Var3.C0);
                                b92Var3.presentFragment(nf2Var);
                                break;
                            case 3:
                                Bundle bundle2 = new Bundle();
                                bundle2.putLong("chat_id", b92Var3.A0);
                                bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                nf2 nf2Var2 = new nf2(bundle2);
                                nf2Var2.J0(b92Var3.C0);
                                b92Var3.presentFragment(nf2Var2);
                                break;
                            case 4:
                                b92Var3.presentFragment(new sv0(b92Var3.A0));
                                break;
                            case 5:
                                b92Var3.presentFragment(new gh1(-b92Var3.A0));
                                break;
                            case 6:
                                b92Var3.presentFragment(new pg1(b92Var3.B0));
                                break;
                            case 7:
                                b92Var3.presentFragment(tza.k0(false, b92Var3.B0));
                                break;
                            case 8:
                                Bundle bundle3 = new Bundle();
                                bundle3.putLong("bot_id", b92Var3.G0);
                                b92Var3.presentFragment(new sf1(bundle3));
                                break;
                            case 9:
                                b92Var3.presentFragment(new fc(b92Var3.G0));
                                break;
                            case 10:
                                i4h.u(view.getContext(), "https://t.me/BotFather?start=" + b92.k0(b92Var3.H0) + "-intro");
                                break;
                            case 11:
                                i4h.u(view.getContext(), "https://t.me/BotFather?start=" + b92.k0(b92Var3.H0) + "-commands");
                                break;
                            case 12:
                                b92Var3.v0();
                                break;
                            case 13:
                                i4h.u(view.getContext(), "https://t.me/BotFather?start=" + b92.k0(b92Var3.H0));
                                break;
                            case 14:
                                b92Var3.p0();
                                break;
                            case 15:
                                b92 b92Var4 = this.b;
                                sk.r(b92Var4, false, b92Var4.B0, null, false, true, true, false, new t82(b92Var4, (byte) 5));
                                break;
                            case 16:
                                if (pm.L1(b92Var3)) {
                                    qe6 qe6Var = new qe6(4);
                                    qe6Var.p0 = -b92Var3.A0;
                                    nlb nlbVar5 = b92Var3.C0;
                                    if (nlbVar5 != null) {
                                        ykb ykbVar = nlbVar5.location;
                                        if (ykbVar instanceof zkb) {
                                            qe6Var.L0 = (zkb) ykbVar;
                                        }
                                    }
                                    qe6Var.P0 = new t82(b92Var3, (byte) 7);
                                    b92Var3.presentFragment(qe6Var);
                                    break;
                                }
                                break;
                            case 17:
                                long j4 = b92Var3.A0;
                                wre wreVar72 = b92Var3.L;
                                m92 m92Var = new m92(j4, wreVar72 != null && wreVar72.getVisibility() == 0);
                                nlb nlbVar6 = b92Var3.C0;
                                m92Var.c0 = nlbVar6;
                                if (nlbVar6 != null) {
                                    cvb cvbVar = nlbVar6.exported_invite;
                                    if (cvbVar != null) {
                                        m92Var.p0 = cvbVar;
                                    } else {
                                        m92Var.j0(false);
                                    }
                                }
                                b92Var3.presentFragment(m92Var);
                                break;
                            case 18:
                                m92 m92Var2 = new m92(b92Var3.A0, false);
                                m92Var2.u0 = true;
                                b92Var3.presentFragment(m92Var2);
                                break;
                            case 19:
                                long j5 = b92Var3.A0;
                                ba2 ba2Var = new ba2(null);
                                ba2Var.w = new ArrayList();
                                ba2Var.S = false;
                                ba2Var.T = false;
                                ba2Var.I = j5;
                                jlb O02 = ba2Var.getMessagesController().O0(Long.valueOf(j5));
                                ba2Var.f = O02;
                                ba2Var.s = lc2.T(O02) && !ba2Var.f.megagroup;
                                ba2Var.h = b92Var3.C0;
                                b92Var3.presentFragment(ba2Var);
                                break;
                            case 20:
                                ql8 ql8Var = new ql8(b92Var3.A0);
                                ql8Var.s = new t82(b92Var3, b42);
                                b92Var3.presentFragment(ql8Var);
                                break;
                            case 21:
                                b92Var3.l0();
                                break;
                            case 22:
                                de5 de5Var = new de5(-b92Var3.B0.id);
                                de5Var.c = b92Var3.Q0;
                                de5Var.p0 = b92Var3;
                                b92Var3.presentFragment(de5Var);
                                break;
                            case 23:
                                Bundle bundle4 = new Bundle();
                                bundle4.putLong("chat_id", b92Var3.A0);
                                bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(b92Var3.N0 || b92Var3.B0.gigagroup) || lc2.Y(b92Var3.B0)) ? 3 : 0);
                                nf2 nf2Var3 = new nf2(bundle4);
                                nf2Var3.J0(b92Var3.C0);
                                b92Var3.presentFragment(nf2Var3);
                                break;
                            case 24:
                                ul6 ul6Var = new ul6(b92Var3.A0, 0, 0L);
                                nlb nlbVar7 = b92Var3.C0;
                                ul6Var.u0(nlbVar7, nlbVar7.exported_invite);
                                b92Var3.presentFragment(ul6Var);
                                break;
                            default:
                                if (!lc2.V(b92Var3.B0)) {
                                    Bundle bundle5 = new Bundle();
                                    bundle5.putLong("chat_id", b92Var3.A0);
                                    vc2 vc2Var = new vc2(bundle5);
                                    nlb nlbVar8 = b92Var3.C0;
                                    vc2Var.b = nlbVar8;
                                    if (nlbVar8 != null) {
                                        if (vc2Var.a == null) {
                                            vc2Var.a = vc2Var.getMessagesController().O0(Long.valueOf(vc2Var.c));
                                        }
                                        vc2Var.d = new ArrayList();
                                        fob fobVar = nlbVar8.available_reactions;
                                        if (fobVar instanceof gob) {
                                            vc2Var.w = (byte) 0;
                                        } else if (fobVar instanceof hob) {
                                            vc2Var.w = (byte) 2;
                                        } else if (fobVar instanceof iob) {
                                            iob iobVar = (iob) fobVar;
                                            while (r9 < iobVar.reactions.size()) {
                                                if (iobVar.reactions.get(r9) instanceof eqc) {
                                                    vc2Var.d.add(((eqc) iobVar.reactions.get(r9)).emoticon);
                                                }
                                                r9++;
                                            }
                                            vc2Var.w = (byte) 1;
                                        }
                                    }
                                    b92Var3.presentFragment(vc2Var);
                                    break;
                                } else {
                                    b92Var3.presentFragment(new m82(b92Var3.A0, b92Var3.C0));
                                    break;
                                }
                        }
                    }
                });
            }
            jlb jlbVar5 = this.B0;
            if (jlbVar5.creator) {
                nlb nlbVar4 = this.C0;
                if (nlbVar4 == null || nlbVar4.can_set_username) {
                    wre wreVar8 = new wre(context);
                    this.M = wreVar8;
                    fwe.Q(wreVar8, eve.L0(true), fwe.M(i8), fwe.M(eve.c6));
                    this.J.addView(this.M, f2i.o(-1, -2));
                    final byte b5 = 17;
                    this.M.setOnClickListener(new View.OnClickListener(this) { // from class: n82
                        public final /* synthetic */ b92 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b32 = b5;
                            vo5 vo5Var = null;
                            byte b42 = 4;
                            b92 b92Var3 = this.b;
                            switch (b32) {
                                case 0:
                                    Bundle h = s98.h(9, "chatMode");
                                    h.putLong("chat_id", b92Var3.A0);
                                    h.putLong("welcome_messages_chat_id", b92Var3.A0);
                                    b92Var3.presentFragment(new ku1(h));
                                    break;
                                case 1:
                                    x82 x82Var = b92Var3.V0;
                                    long j32 = b92Var3.G0;
                                    if (!b92Var3.s.g()) {
                                        w8d b22 = j32 == 0 ? null : b92Var3.getMessagesController().b2(Long.valueOf(j32));
                                        if (b22 == null) {
                                            jlb O0 = b92Var3.getMessagesController().O0(Long.valueOf(b92Var3.A0));
                                            cob cobVar = O0.photo;
                                            if (cobVar != null && cobVar.photo_big != null) {
                                                PhotoViewer.s0().U1(null, b92Var3, null);
                                                cob cobVar2 = O0.photo;
                                                int i92 = cobVar2.dc_id;
                                                if (i92 != 0) {
                                                    cobVar2.photo_big.dc_id = i92;
                                                }
                                                nlb nlbVar42 = b92Var3.C0;
                                                if (nlbVar42 != null) {
                                                    TLRPC.Photo photo = nlbVar42.chat_photo;
                                                    if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                        vo5Var = vo5.i(b92Var3.C0.chat_photo.video_sizes.get(0), b92Var3.C0.chat_photo);
                                                    }
                                                }
                                                PhotoViewer.s0().n1(null, O0.photo.photo_big, null, vo5Var, null, null, null, 0, x82Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        } else {
                                            u9d u9dVar = b22.photo;
                                            if (u9dVar != null && u9dVar.photo_big != null) {
                                                PhotoViewer.s0().U1(null, b92Var3, null);
                                                u9d u9dVar2 = b22.photo;
                                                int i102 = u9dVar2.dc_id;
                                                if (i102 != 0) {
                                                    u9dVar2.photo_big.dc_id = i102;
                                                }
                                                PhotoViewer.s0().n1(null, b22.photo.photo_big, null, null, null, null, null, 0, x82Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        }
                                    }
                                    break;
                                case 2:
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("chat_id", b92Var3.A0);
                                    bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                    nf2 nf2Var = new nf2(bundle);
                                    nf2Var.J0(b92Var3.C0);
                                    b92Var3.presentFragment(nf2Var);
                                    break;
                                case 3:
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putLong("chat_id", b92Var3.A0);
                                    bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                    nf2 nf2Var2 = new nf2(bundle2);
                                    nf2Var2.J0(b92Var3.C0);
                                    b92Var3.presentFragment(nf2Var2);
                                    break;
                                case 4:
                                    b92Var3.presentFragment(new sv0(b92Var3.A0));
                                    break;
                                case 5:
                                    b92Var3.presentFragment(new gh1(-b92Var3.A0));
                                    break;
                                case 6:
                                    b92Var3.presentFragment(new pg1(b92Var3.B0));
                                    break;
                                case 7:
                                    b92Var3.presentFragment(tza.k0(false, b92Var3.B0));
                                    break;
                                case 8:
                                    Bundle bundle3 = new Bundle();
                                    bundle3.putLong("bot_id", b92Var3.G0);
                                    b92Var3.presentFragment(new sf1(bundle3));
                                    break;
                                case 9:
                                    b92Var3.presentFragment(new fc(b92Var3.G0));
                                    break;
                                case 10:
                                    i4h.u(view.getContext(), "https://t.me/BotFather?start=" + b92.k0(b92Var3.H0) + "-intro");
                                    break;
                                case 11:
                                    i4h.u(view.getContext(), "https://t.me/BotFather?start=" + b92.k0(b92Var3.H0) + "-commands");
                                    break;
                                case 12:
                                    b92Var3.v0();
                                    break;
                                case 13:
                                    i4h.u(view.getContext(), "https://t.me/BotFather?start=" + b92.k0(b92Var3.H0));
                                    break;
                                case 14:
                                    b92Var3.p0();
                                    break;
                                case 15:
                                    b92 b92Var4 = this.b;
                                    sk.r(b92Var4, false, b92Var4.B0, null, false, true, true, false, new t82(b92Var4, (byte) 5));
                                    break;
                                case 16:
                                    if (pm.L1(b92Var3)) {
                                        qe6 qe6Var = new qe6(4);
                                        qe6Var.p0 = -b92Var3.A0;
                                        nlb nlbVar5 = b92Var3.C0;
                                        if (nlbVar5 != null) {
                                            ykb ykbVar = nlbVar5.location;
                                            if (ykbVar instanceof zkb) {
                                                qe6Var.L0 = (zkb) ykbVar;
                                            }
                                        }
                                        qe6Var.P0 = new t82(b92Var3, (byte) 7);
                                        b92Var3.presentFragment(qe6Var);
                                        break;
                                    }
                                    break;
                                case 17:
                                    long j4 = b92Var3.A0;
                                    wre wreVar72 = b92Var3.L;
                                    m92 m92Var = new m92(j4, wreVar72 != null && wreVar72.getVisibility() == 0);
                                    nlb nlbVar6 = b92Var3.C0;
                                    m92Var.c0 = nlbVar6;
                                    if (nlbVar6 != null) {
                                        cvb cvbVar = nlbVar6.exported_invite;
                                        if (cvbVar != null) {
                                            m92Var.p0 = cvbVar;
                                        } else {
                                            m92Var.j0(false);
                                        }
                                    }
                                    b92Var3.presentFragment(m92Var);
                                    break;
                                case 18:
                                    m92 m92Var2 = new m92(b92Var3.A0, false);
                                    m92Var2.u0 = true;
                                    b92Var3.presentFragment(m92Var2);
                                    break;
                                case 19:
                                    long j5 = b92Var3.A0;
                                    ba2 ba2Var = new ba2(null);
                                    ba2Var.w = new ArrayList();
                                    ba2Var.S = false;
                                    ba2Var.T = false;
                                    ba2Var.I = j5;
                                    jlb O02 = ba2Var.getMessagesController().O0(Long.valueOf(j5));
                                    ba2Var.f = O02;
                                    ba2Var.s = lc2.T(O02) && !ba2Var.f.megagroup;
                                    ba2Var.h = b92Var3.C0;
                                    b92Var3.presentFragment(ba2Var);
                                    break;
                                case 20:
                                    ql8 ql8Var = new ql8(b92Var3.A0);
                                    ql8Var.s = new t82(b92Var3, b42);
                                    b92Var3.presentFragment(ql8Var);
                                    break;
                                case 21:
                                    b92Var3.l0();
                                    break;
                                case 22:
                                    de5 de5Var = new de5(-b92Var3.B0.id);
                                    de5Var.c = b92Var3.Q0;
                                    de5Var.p0 = b92Var3;
                                    b92Var3.presentFragment(de5Var);
                                    break;
                                case 23:
                                    Bundle bundle4 = new Bundle();
                                    bundle4.putLong("chat_id", b92Var3.A0);
                                    bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(b92Var3.N0 || b92Var3.B0.gigagroup) || lc2.Y(b92Var3.B0)) ? 3 : 0);
                                    nf2 nf2Var3 = new nf2(bundle4);
                                    nf2Var3.J0(b92Var3.C0);
                                    b92Var3.presentFragment(nf2Var3);
                                    break;
                                case 24:
                                    ul6 ul6Var = new ul6(b92Var3.A0, 0, 0L);
                                    nlb nlbVar7 = b92Var3.C0;
                                    ul6Var.u0(nlbVar7, nlbVar7.exported_invite);
                                    b92Var3.presentFragment(ul6Var);
                                    break;
                                default:
                                    if (!lc2.V(b92Var3.B0)) {
                                        Bundle bundle5 = new Bundle();
                                        bundle5.putLong("chat_id", b92Var3.A0);
                                        vc2 vc2Var = new vc2(bundle5);
                                        nlb nlbVar8 = b92Var3.C0;
                                        vc2Var.b = nlbVar8;
                                        if (nlbVar8 != null) {
                                            if (vc2Var.a == null) {
                                                vc2Var.a = vc2Var.getMessagesController().O0(Long.valueOf(vc2Var.c));
                                            }
                                            vc2Var.d = new ArrayList();
                                            fob fobVar = nlbVar8.available_reactions;
                                            if (fobVar instanceof gob) {
                                                vc2Var.w = (byte) 0;
                                            } else if (fobVar instanceof hob) {
                                                vc2Var.w = (byte) 2;
                                            } else if (fobVar instanceof iob) {
                                                iob iobVar = (iob) fobVar;
                                                while (r9 < iobVar.reactions.size()) {
                                                    if (iobVar.reactions.get(r9) instanceof eqc) {
                                                        vc2Var.d.add(((eqc) iobVar.reactions.get(r9)).emoticon);
                                                    }
                                                    r9++;
                                                }
                                                vc2Var.w = (byte) 1;
                                            }
                                        }
                                        b92Var3.presentFragment(vc2Var);
                                        break;
                                    } else {
                                        b92Var3.presentFragment(new m82(b92Var3.A0, b92Var3.C0));
                                        break;
                                    }
                            }
                        }
                    });
                }
            } else if (lc2.T(jlbVar5) && lc2.N(this.B0) && m92.k0(this.B0)) {
                wre wreVar9 = new wre(context);
                this.N = wreVar9;
                fwe.Q(wreVar9, eve.L0(true), fwe.M(i8), fwe.M(eve.c6));
                this.N.o(R.drawable.msg_link2, md6.L0(2131752372), true);
                this.J.addView(this.N, f2i.o(-1, -2));
                final byte b6 = 18;
                this.N.setOnClickListener(new View.OnClickListener(this) { // from class: n82
                    public final /* synthetic */ b92 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b32 = b6;
                        vo5 vo5Var = null;
                        byte b42 = 4;
                        b92 b92Var3 = this.b;
                        switch (b32) {
                            case 0:
                                Bundle h = s98.h(9, "chatMode");
                                h.putLong("chat_id", b92Var3.A0);
                                h.putLong("welcome_messages_chat_id", b92Var3.A0);
                                b92Var3.presentFragment(new ku1(h));
                                break;
                            case 1:
                                x82 x82Var = b92Var3.V0;
                                long j32 = b92Var3.G0;
                                if (!b92Var3.s.g()) {
                                    w8d b22 = j32 == 0 ? null : b92Var3.getMessagesController().b2(Long.valueOf(j32));
                                    if (b22 == null) {
                                        jlb O0 = b92Var3.getMessagesController().O0(Long.valueOf(b92Var3.A0));
                                        cob cobVar = O0.photo;
                                        if (cobVar != null && cobVar.photo_big != null) {
                                            PhotoViewer.s0().U1(null, b92Var3, null);
                                            cob cobVar2 = O0.photo;
                                            int i92 = cobVar2.dc_id;
                                            if (i92 != 0) {
                                                cobVar2.photo_big.dc_id = i92;
                                            }
                                            nlb nlbVar42 = b92Var3.C0;
                                            if (nlbVar42 != null) {
                                                TLRPC.Photo photo = nlbVar42.chat_photo;
                                                if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                    vo5Var = vo5.i(b92Var3.C0.chat_photo.video_sizes.get(0), b92Var3.C0.chat_photo);
                                                }
                                            }
                                            PhotoViewer.s0().n1(null, O0.photo.photo_big, null, vo5Var, null, null, null, 0, x82Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    } else {
                                        u9d u9dVar = b22.photo;
                                        if (u9dVar != null && u9dVar.photo_big != null) {
                                            PhotoViewer.s0().U1(null, b92Var3, null);
                                            u9d u9dVar2 = b22.photo;
                                            int i102 = u9dVar2.dc_id;
                                            if (i102 != 0) {
                                                u9dVar2.photo_big.dc_id = i102;
                                            }
                                            PhotoViewer.s0().n1(null, b22.photo.photo_big, null, null, null, null, null, 0, x82Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    }
                                }
                                break;
                            case 2:
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", b92Var3.A0);
                                bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                nf2 nf2Var = new nf2(bundle);
                                nf2Var.J0(b92Var3.C0);
                                b92Var3.presentFragment(nf2Var);
                                break;
                            case 3:
                                Bundle bundle2 = new Bundle();
                                bundle2.putLong("chat_id", b92Var3.A0);
                                bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                nf2 nf2Var2 = new nf2(bundle2);
                                nf2Var2.J0(b92Var3.C0);
                                b92Var3.presentFragment(nf2Var2);
                                break;
                            case 4:
                                b92Var3.presentFragment(new sv0(b92Var3.A0));
                                break;
                            case 5:
                                b92Var3.presentFragment(new gh1(-b92Var3.A0));
                                break;
                            case 6:
                                b92Var3.presentFragment(new pg1(b92Var3.B0));
                                break;
                            case 7:
                                b92Var3.presentFragment(tza.k0(false, b92Var3.B0));
                                break;
                            case 8:
                                Bundle bundle3 = new Bundle();
                                bundle3.putLong("bot_id", b92Var3.G0);
                                b92Var3.presentFragment(new sf1(bundle3));
                                break;
                            case 9:
                                b92Var3.presentFragment(new fc(b92Var3.G0));
                                break;
                            case 10:
                                i4h.u(view.getContext(), "https://t.me/BotFather?start=" + b92.k0(b92Var3.H0) + "-intro");
                                break;
                            case 11:
                                i4h.u(view.getContext(), "https://t.me/BotFather?start=" + b92.k0(b92Var3.H0) + "-commands");
                                break;
                            case 12:
                                b92Var3.v0();
                                break;
                            case 13:
                                i4h.u(view.getContext(), "https://t.me/BotFather?start=" + b92.k0(b92Var3.H0));
                                break;
                            case 14:
                                b92Var3.p0();
                                break;
                            case 15:
                                b92 b92Var4 = this.b;
                                sk.r(b92Var4, false, b92Var4.B0, null, false, true, true, false, new t82(b92Var4, (byte) 5));
                                break;
                            case 16:
                                if (pm.L1(b92Var3)) {
                                    qe6 qe6Var = new qe6(4);
                                    qe6Var.p0 = -b92Var3.A0;
                                    nlb nlbVar5 = b92Var3.C0;
                                    if (nlbVar5 != null) {
                                        ykb ykbVar = nlbVar5.location;
                                        if (ykbVar instanceof zkb) {
                                            qe6Var.L0 = (zkb) ykbVar;
                                        }
                                    }
                                    qe6Var.P0 = new t82(b92Var3, (byte) 7);
                                    b92Var3.presentFragment(qe6Var);
                                    break;
                                }
                                break;
                            case 17:
                                long j4 = b92Var3.A0;
                                wre wreVar72 = b92Var3.L;
                                m92 m92Var = new m92(j4, wreVar72 != null && wreVar72.getVisibility() == 0);
                                nlb nlbVar6 = b92Var3.C0;
                                m92Var.c0 = nlbVar6;
                                if (nlbVar6 != null) {
                                    cvb cvbVar = nlbVar6.exported_invite;
                                    if (cvbVar != null) {
                                        m92Var.p0 = cvbVar;
                                    } else {
                                        m92Var.j0(false);
                                    }
                                }
                                b92Var3.presentFragment(m92Var);
                                break;
                            case 18:
                                m92 m92Var2 = new m92(b92Var3.A0, false);
                                m92Var2.u0 = true;
                                b92Var3.presentFragment(m92Var2);
                                break;
                            case 19:
                                long j5 = b92Var3.A0;
                                ba2 ba2Var = new ba2(null);
                                ba2Var.w = new ArrayList();
                                ba2Var.S = false;
                                ba2Var.T = false;
                                ba2Var.I = j5;
                                jlb O02 = ba2Var.getMessagesController().O0(Long.valueOf(j5));
                                ba2Var.f = O02;
                                ba2Var.s = lc2.T(O02) && !ba2Var.f.megagroup;
                                ba2Var.h = b92Var3.C0;
                                b92Var3.presentFragment(ba2Var);
                                break;
                            case 20:
                                ql8 ql8Var = new ql8(b92Var3.A0);
                                ql8Var.s = new t82(b92Var3, b42);
                                b92Var3.presentFragment(ql8Var);
                                break;
                            case 21:
                                b92Var3.l0();
                                break;
                            case 22:
                                de5 de5Var = new de5(-b92Var3.B0.id);
                                de5Var.c = b92Var3.Q0;
                                de5Var.p0 = b92Var3;
                                b92Var3.presentFragment(de5Var);
                                break;
                            case 23:
                                Bundle bundle4 = new Bundle();
                                bundle4.putLong("chat_id", b92Var3.A0);
                                bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(b92Var3.N0 || b92Var3.B0.gigagroup) || lc2.Y(b92Var3.B0)) ? 3 : 0);
                                nf2 nf2Var3 = new nf2(bundle4);
                                nf2Var3.J0(b92Var3.C0);
                                b92Var3.presentFragment(nf2Var3);
                                break;
                            case 24:
                                ul6 ul6Var = new ul6(b92Var3.A0, 0, 0L);
                                nlb nlbVar7 = b92Var3.C0;
                                ul6Var.u0(nlbVar7, nlbVar7.exported_invite);
                                b92Var3.presentFragment(ul6Var);
                                break;
                            default:
                                if (!lc2.V(b92Var3.B0)) {
                                    Bundle bundle5 = new Bundle();
                                    bundle5.putLong("chat_id", b92Var3.A0);
                                    vc2 vc2Var = new vc2(bundle5);
                                    nlb nlbVar8 = b92Var3.C0;
                                    vc2Var.b = nlbVar8;
                                    if (nlbVar8 != null) {
                                        if (vc2Var.a == null) {
                                            vc2Var.a = vc2Var.getMessagesController().O0(Long.valueOf(vc2Var.c));
                                        }
                                        vc2Var.d = new ArrayList();
                                        fob fobVar = nlbVar8.available_reactions;
                                        if (fobVar instanceof gob) {
                                            vc2Var.w = (byte) 0;
                                        } else if (fobVar instanceof hob) {
                                            vc2Var.w = (byte) 2;
                                        } else if (fobVar instanceof iob) {
                                            iob iobVar = (iob) fobVar;
                                            while (r9 < iobVar.reactions.size()) {
                                                if (iobVar.reactions.get(r9) instanceof eqc) {
                                                    vc2Var.d.add(((eqc) iobVar.reactions.get(r9)).emoticon);
                                                }
                                                r9++;
                                            }
                                            vc2Var.w = (byte) 1;
                                        }
                                    }
                                    b92Var3.presentFragment(vc2Var);
                                    break;
                                } else {
                                    b92Var3.presentFragment(new m82(b92Var3.A0, b92Var3.C0));
                                    break;
                                }
                        }
                    }
                });
            }
            if (lc2.T(this.B0) && ((this.N0 && lc2.y(1, this.B0)) || (!this.N0 && lc2.y(0, this.B0)))) {
                wre wreVar10 = new wre(context);
                this.O = wreVar10;
                fwe.Q(wreVar10, eve.L0(true), fwe.M(i8), fwe.M(eve.c6));
                this.J.addView(this.O, f2i.o(-1, -2));
                final byte b7 = 19;
                this.O.setOnClickListener(new View.OnClickListener(this) { // from class: n82
                    public final /* synthetic */ b92 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b32 = b7;
                        vo5 vo5Var = null;
                        byte b42 = 4;
                        b92 b92Var3 = this.b;
                        switch (b32) {
                            case 0:
                                Bundle h = s98.h(9, "chatMode");
                                h.putLong("chat_id", b92Var3.A0);
                                h.putLong("welcome_messages_chat_id", b92Var3.A0);
                                b92Var3.presentFragment(new ku1(h));
                                break;
                            case 1:
                                x82 x82Var = b92Var3.V0;
                                long j32 = b92Var3.G0;
                                if (!b92Var3.s.g()) {
                                    w8d b22 = j32 == 0 ? null : b92Var3.getMessagesController().b2(Long.valueOf(j32));
                                    if (b22 == null) {
                                        jlb O0 = b92Var3.getMessagesController().O0(Long.valueOf(b92Var3.A0));
                                        cob cobVar = O0.photo;
                                        if (cobVar != null && cobVar.photo_big != null) {
                                            PhotoViewer.s0().U1(null, b92Var3, null);
                                            cob cobVar2 = O0.photo;
                                            int i92 = cobVar2.dc_id;
                                            if (i92 != 0) {
                                                cobVar2.photo_big.dc_id = i92;
                                            }
                                            nlb nlbVar42 = b92Var3.C0;
                                            if (nlbVar42 != null) {
                                                TLRPC.Photo photo = nlbVar42.chat_photo;
                                                if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                    vo5Var = vo5.i(b92Var3.C0.chat_photo.video_sizes.get(0), b92Var3.C0.chat_photo);
                                                }
                                            }
                                            PhotoViewer.s0().n1(null, O0.photo.photo_big, null, vo5Var, null, null, null, 0, x82Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    } else {
                                        u9d u9dVar = b22.photo;
                                        if (u9dVar != null && u9dVar.photo_big != null) {
                                            PhotoViewer.s0().U1(null, b92Var3, null);
                                            u9d u9dVar2 = b22.photo;
                                            int i102 = u9dVar2.dc_id;
                                            if (i102 != 0) {
                                                u9dVar2.photo_big.dc_id = i102;
                                            }
                                            PhotoViewer.s0().n1(null, b22.photo.photo_big, null, null, null, null, null, 0, x82Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    }
                                }
                                break;
                            case 2:
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", b92Var3.A0);
                                bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                nf2 nf2Var = new nf2(bundle);
                                nf2Var.J0(b92Var3.C0);
                                b92Var3.presentFragment(nf2Var);
                                break;
                            case 3:
                                Bundle bundle2 = new Bundle();
                                bundle2.putLong("chat_id", b92Var3.A0);
                                bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                nf2 nf2Var2 = new nf2(bundle2);
                                nf2Var2.J0(b92Var3.C0);
                                b92Var3.presentFragment(nf2Var2);
                                break;
                            case 4:
                                b92Var3.presentFragment(new sv0(b92Var3.A0));
                                break;
                            case 5:
                                b92Var3.presentFragment(new gh1(-b92Var3.A0));
                                break;
                            case 6:
                                b92Var3.presentFragment(new pg1(b92Var3.B0));
                                break;
                            case 7:
                                b92Var3.presentFragment(tza.k0(false, b92Var3.B0));
                                break;
                            case 8:
                                Bundle bundle3 = new Bundle();
                                bundle3.putLong("bot_id", b92Var3.G0);
                                b92Var3.presentFragment(new sf1(bundle3));
                                break;
                            case 9:
                                b92Var3.presentFragment(new fc(b92Var3.G0));
                                break;
                            case 10:
                                i4h.u(view.getContext(), "https://t.me/BotFather?start=" + b92.k0(b92Var3.H0) + "-intro");
                                break;
                            case 11:
                                i4h.u(view.getContext(), "https://t.me/BotFather?start=" + b92.k0(b92Var3.H0) + "-commands");
                                break;
                            case 12:
                                b92Var3.v0();
                                break;
                            case 13:
                                i4h.u(view.getContext(), "https://t.me/BotFather?start=" + b92.k0(b92Var3.H0));
                                break;
                            case 14:
                                b92Var3.p0();
                                break;
                            case 15:
                                b92 b92Var4 = this.b;
                                sk.r(b92Var4, false, b92Var4.B0, null, false, true, true, false, new t82(b92Var4, (byte) 5));
                                break;
                            case 16:
                                if (pm.L1(b92Var3)) {
                                    qe6 qe6Var = new qe6(4);
                                    qe6Var.p0 = -b92Var3.A0;
                                    nlb nlbVar5 = b92Var3.C0;
                                    if (nlbVar5 != null) {
                                        ykb ykbVar = nlbVar5.location;
                                        if (ykbVar instanceof zkb) {
                                            qe6Var.L0 = (zkb) ykbVar;
                                        }
                                    }
                                    qe6Var.P0 = new t82(b92Var3, (byte) 7);
                                    b92Var3.presentFragment(qe6Var);
                                    break;
                                }
                                break;
                            case 17:
                                long j4 = b92Var3.A0;
                                wre wreVar72 = b92Var3.L;
                                m92 m92Var = new m92(j4, wreVar72 != null && wreVar72.getVisibility() == 0);
                                nlb nlbVar6 = b92Var3.C0;
                                m92Var.c0 = nlbVar6;
                                if (nlbVar6 != null) {
                                    cvb cvbVar = nlbVar6.exported_invite;
                                    if (cvbVar != null) {
                                        m92Var.p0 = cvbVar;
                                    } else {
                                        m92Var.j0(false);
                                    }
                                }
                                b92Var3.presentFragment(m92Var);
                                break;
                            case 18:
                                m92 m92Var2 = new m92(b92Var3.A0, false);
                                m92Var2.u0 = true;
                                b92Var3.presentFragment(m92Var2);
                                break;
                            case 19:
                                long j5 = b92Var3.A0;
                                ba2 ba2Var = new ba2(null);
                                ba2Var.w = new ArrayList();
                                ba2Var.S = false;
                                ba2Var.T = false;
                                ba2Var.I = j5;
                                jlb O02 = ba2Var.getMessagesController().O0(Long.valueOf(j5));
                                ba2Var.f = O02;
                                ba2Var.s = lc2.T(O02) && !ba2Var.f.megagroup;
                                ba2Var.h = b92Var3.C0;
                                b92Var3.presentFragment(ba2Var);
                                break;
                            case 20:
                                ql8 ql8Var = new ql8(b92Var3.A0);
                                ql8Var.s = new t82(b92Var3, b42);
                                b92Var3.presentFragment(ql8Var);
                                break;
                            case 21:
                                b92Var3.l0();
                                break;
                            case 22:
                                de5 de5Var = new de5(-b92Var3.B0.id);
                                de5Var.c = b92Var3.Q0;
                                de5Var.p0 = b92Var3;
                                b92Var3.presentFragment(de5Var);
                                break;
                            case 23:
                                Bundle bundle4 = new Bundle();
                                bundle4.putLong("chat_id", b92Var3.A0);
                                bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(b92Var3.N0 || b92Var3.B0.gigagroup) || lc2.Y(b92Var3.B0)) ? 3 : 0);
                                nf2 nf2Var3 = new nf2(bundle4);
                                nf2Var3.J0(b92Var3.C0);
                                b92Var3.presentFragment(nf2Var3);
                                break;
                            case 24:
                                ul6 ul6Var = new ul6(b92Var3.A0, 0, 0L);
                                nlb nlbVar7 = b92Var3.C0;
                                ul6Var.u0(nlbVar7, nlbVar7.exported_invite);
                                b92Var3.presentFragment(ul6Var);
                                break;
                            default:
                                if (!lc2.V(b92Var3.B0)) {
                                    Bundle bundle5 = new Bundle();
                                    bundle5.putLong("chat_id", b92Var3.A0);
                                    vc2 vc2Var = new vc2(bundle5);
                                    nlb nlbVar8 = b92Var3.C0;
                                    vc2Var.b = nlbVar8;
                                    if (nlbVar8 != null) {
                                        if (vc2Var.a == null) {
                                            vc2Var.a = vc2Var.getMessagesController().O0(Long.valueOf(vc2Var.c));
                                        }
                                        vc2Var.d = new ArrayList();
                                        fob fobVar = nlbVar8.available_reactions;
                                        if (fobVar instanceof gob) {
                                            vc2Var.w = (byte) 0;
                                        } else if (fobVar instanceof hob) {
                                            vc2Var.w = (byte) 2;
                                        } else if (fobVar instanceof iob) {
                                            iob iobVar = (iob) fobVar;
                                            while (r9 < iobVar.reactions.size()) {
                                                if (iobVar.reactions.get(r9) instanceof eqc) {
                                                    vc2Var.d.add(((eqc) iobVar.reactions.get(r9)).emoticon);
                                                }
                                                r9++;
                                            }
                                            vc2Var.w = (byte) 1;
                                        }
                                    }
                                    b92Var3.presentFragment(vc2Var);
                                    break;
                                } else {
                                    b92Var3.presentFragment(new m82(b92Var3.A0, b92Var3.C0));
                                    break;
                                }
                        }
                    }
                });
            }
            if (lc2.V(this.B0) && this.N0 && lc2.y(1, this.B0)) {
                wre wreVar11 = new wre(context);
                this.P = wreVar11;
                fwe.Q(wreVar11, eve.L0(true), fwe.M(i8), fwe.M(eve.c6));
                this.P.s(md6.L0(2131746627), "", R.drawable.msg_markunread, true);
                i7 = -1;
                this.J.addView(this.P, f2i.o(-1, -2));
                final byte b8 = 20;
                this.P.setOnClickListener(new View.OnClickListener(this) { // from class: n82
                    public final /* synthetic */ b92 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b32 = b8;
                        vo5 vo5Var = null;
                        byte b42 = 4;
                        b92 b92Var3 = this.b;
                        switch (b32) {
                            case 0:
                                Bundle h = s98.h(9, "chatMode");
                                h.putLong("chat_id", b92Var3.A0);
                                h.putLong("welcome_messages_chat_id", b92Var3.A0);
                                b92Var3.presentFragment(new ku1(h));
                                break;
                            case 1:
                                x82 x82Var = b92Var3.V0;
                                long j32 = b92Var3.G0;
                                if (!b92Var3.s.g()) {
                                    w8d b22 = j32 == 0 ? null : b92Var3.getMessagesController().b2(Long.valueOf(j32));
                                    if (b22 == null) {
                                        jlb O0 = b92Var3.getMessagesController().O0(Long.valueOf(b92Var3.A0));
                                        cob cobVar = O0.photo;
                                        if (cobVar != null && cobVar.photo_big != null) {
                                            PhotoViewer.s0().U1(null, b92Var3, null);
                                            cob cobVar2 = O0.photo;
                                            int i92 = cobVar2.dc_id;
                                            if (i92 != 0) {
                                                cobVar2.photo_big.dc_id = i92;
                                            }
                                            nlb nlbVar42 = b92Var3.C0;
                                            if (nlbVar42 != null) {
                                                TLRPC.Photo photo = nlbVar42.chat_photo;
                                                if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                    vo5Var = vo5.i(b92Var3.C0.chat_photo.video_sizes.get(0), b92Var3.C0.chat_photo);
                                                }
                                            }
                                            PhotoViewer.s0().n1(null, O0.photo.photo_big, null, vo5Var, null, null, null, 0, x82Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    } else {
                                        u9d u9dVar = b22.photo;
                                        if (u9dVar != null && u9dVar.photo_big != null) {
                                            PhotoViewer.s0().U1(null, b92Var3, null);
                                            u9d u9dVar2 = b22.photo;
                                            int i102 = u9dVar2.dc_id;
                                            if (i102 != 0) {
                                                u9dVar2.photo_big.dc_id = i102;
                                            }
                                            PhotoViewer.s0().n1(null, b22.photo.photo_big, null, null, null, null, null, 0, x82Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    }
                                }
                                break;
                            case 2:
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", b92Var3.A0);
                                bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                nf2 nf2Var = new nf2(bundle);
                                nf2Var.J0(b92Var3.C0);
                                b92Var3.presentFragment(nf2Var);
                                break;
                            case 3:
                                Bundle bundle2 = new Bundle();
                                bundle2.putLong("chat_id", b92Var3.A0);
                                bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                nf2 nf2Var2 = new nf2(bundle2);
                                nf2Var2.J0(b92Var3.C0);
                                b92Var3.presentFragment(nf2Var2);
                                break;
                            case 4:
                                b92Var3.presentFragment(new sv0(b92Var3.A0));
                                break;
                            case 5:
                                b92Var3.presentFragment(new gh1(-b92Var3.A0));
                                break;
                            case 6:
                                b92Var3.presentFragment(new pg1(b92Var3.B0));
                                break;
                            case 7:
                                b92Var3.presentFragment(tza.k0(false, b92Var3.B0));
                                break;
                            case 8:
                                Bundle bundle3 = new Bundle();
                                bundle3.putLong("bot_id", b92Var3.G0);
                                b92Var3.presentFragment(new sf1(bundle3));
                                break;
                            case 9:
                                b92Var3.presentFragment(new fc(b92Var3.G0));
                                break;
                            case 10:
                                i4h.u(view.getContext(), "https://t.me/BotFather?start=" + b92.k0(b92Var3.H0) + "-intro");
                                break;
                            case 11:
                                i4h.u(view.getContext(), "https://t.me/BotFather?start=" + b92.k0(b92Var3.H0) + "-commands");
                                break;
                            case 12:
                                b92Var3.v0();
                                break;
                            case 13:
                                i4h.u(view.getContext(), "https://t.me/BotFather?start=" + b92.k0(b92Var3.H0));
                                break;
                            case 14:
                                b92Var3.p0();
                                break;
                            case 15:
                                b92 b92Var4 = this.b;
                                sk.r(b92Var4, false, b92Var4.B0, null, false, true, true, false, new t82(b92Var4, (byte) 5));
                                break;
                            case 16:
                                if (pm.L1(b92Var3)) {
                                    qe6 qe6Var = new qe6(4);
                                    qe6Var.p0 = -b92Var3.A0;
                                    nlb nlbVar5 = b92Var3.C0;
                                    if (nlbVar5 != null) {
                                        ykb ykbVar = nlbVar5.location;
                                        if (ykbVar instanceof zkb) {
                                            qe6Var.L0 = (zkb) ykbVar;
                                        }
                                    }
                                    qe6Var.P0 = new t82(b92Var3, (byte) 7);
                                    b92Var3.presentFragment(qe6Var);
                                    break;
                                }
                                break;
                            case 17:
                                long j4 = b92Var3.A0;
                                wre wreVar72 = b92Var3.L;
                                m92 m92Var = new m92(j4, wreVar72 != null && wreVar72.getVisibility() == 0);
                                nlb nlbVar6 = b92Var3.C0;
                                m92Var.c0 = nlbVar6;
                                if (nlbVar6 != null) {
                                    cvb cvbVar = nlbVar6.exported_invite;
                                    if (cvbVar != null) {
                                        m92Var.p0 = cvbVar;
                                    } else {
                                        m92Var.j0(false);
                                    }
                                }
                                b92Var3.presentFragment(m92Var);
                                break;
                            case 18:
                                m92 m92Var2 = new m92(b92Var3.A0, false);
                                m92Var2.u0 = true;
                                b92Var3.presentFragment(m92Var2);
                                break;
                            case 19:
                                long j5 = b92Var3.A0;
                                ba2 ba2Var = new ba2(null);
                                ba2Var.w = new ArrayList();
                                ba2Var.S = false;
                                ba2Var.T = false;
                                ba2Var.I = j5;
                                jlb O02 = ba2Var.getMessagesController().O0(Long.valueOf(j5));
                                ba2Var.f = O02;
                                ba2Var.s = lc2.T(O02) && !ba2Var.f.megagroup;
                                ba2Var.h = b92Var3.C0;
                                b92Var3.presentFragment(ba2Var);
                                break;
                            case 20:
                                ql8 ql8Var = new ql8(b92Var3.A0);
                                ql8Var.s = new t82(b92Var3, b42);
                                b92Var3.presentFragment(ql8Var);
                                break;
                            case 21:
                                b92Var3.l0();
                                break;
                            case 22:
                                de5 de5Var = new de5(-b92Var3.B0.id);
                                de5Var.c = b92Var3.Q0;
                                de5Var.p0 = b92Var3;
                                b92Var3.presentFragment(de5Var);
                                break;
                            case 23:
                                Bundle bundle4 = new Bundle();
                                bundle4.putLong("chat_id", b92Var3.A0);
                                bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(b92Var3.N0 || b92Var3.B0.gigagroup) || lc2.Y(b92Var3.B0)) ? 3 : 0);
                                nf2 nf2Var3 = new nf2(bundle4);
                                nf2Var3.J0(b92Var3.C0);
                                b92Var3.presentFragment(nf2Var3);
                                break;
                            case 24:
                                ul6 ul6Var = new ul6(b92Var3.A0, 0, 0L);
                                nlb nlbVar7 = b92Var3.C0;
                                ul6Var.u0(nlbVar7, nlbVar7.exported_invite);
                                b92Var3.presentFragment(ul6Var);
                                break;
                            default:
                                if (!lc2.V(b92Var3.B0)) {
                                    Bundle bundle5 = new Bundle();
                                    bundle5.putLong("chat_id", b92Var3.A0);
                                    vc2 vc2Var = new vc2(bundle5);
                                    nlb nlbVar8 = b92Var3.C0;
                                    vc2Var.b = nlbVar8;
                                    if (nlbVar8 != null) {
                                        if (vc2Var.a == null) {
                                            vc2Var.a = vc2Var.getMessagesController().O0(Long.valueOf(vc2Var.c));
                                        }
                                        vc2Var.d = new ArrayList();
                                        fob fobVar = nlbVar8.available_reactions;
                                        if (fobVar instanceof gob) {
                                            vc2Var.w = (byte) 0;
                                        } else if (fobVar instanceof hob) {
                                            vc2Var.w = (byte) 2;
                                        } else if (fobVar instanceof iob) {
                                            iob iobVar = (iob) fobVar;
                                            while (r9 < iobVar.reactions.size()) {
                                                if (iobVar.reactions.get(r9) instanceof eqc) {
                                                    vc2Var.d.add(((eqc) iobVar.reactions.get(r9)).emoticon);
                                                }
                                                r9++;
                                            }
                                            vc2Var.w = (byte) 1;
                                        }
                                    }
                                    b92Var3.presentFragment(vc2Var);
                                    break;
                                } else {
                                    b92Var3.presentFragment(new m82(b92Var3.A0, b92Var3.C0));
                                    break;
                                }
                        }
                    }
                });
            } else {
                i7 = -1;
            }
            if (lc2.V(this.B0) && lc2.d(this.B0)) {
                i = i8;
                i2 = -2;
                k68 k68Var = new k68(this.currentAccount, -this.B0.id, getResourceProvider(), context);
                this.Q = k68Var;
                fwe.Q(k68Var, eve.L0(true), fwe.M(i), fwe.M(eve.c6));
                this.J.addView(this.Q, f2i.o(i7, -2));
                final byte b9 = 21;
                this.Q.setOnClickListener(new View.OnClickListener(this) { // from class: n82
                    public final /* synthetic */ b92 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b32 = b9;
                        vo5 vo5Var = null;
                        byte b42 = 4;
                        b92 b92Var3 = this.b;
                        switch (b32) {
                            case 0:
                                Bundle h = s98.h(9, "chatMode");
                                h.putLong("chat_id", b92Var3.A0);
                                h.putLong("welcome_messages_chat_id", b92Var3.A0);
                                b92Var3.presentFragment(new ku1(h));
                                break;
                            case 1:
                                x82 x82Var = b92Var3.V0;
                                long j32 = b92Var3.G0;
                                if (!b92Var3.s.g()) {
                                    w8d b22 = j32 == 0 ? null : b92Var3.getMessagesController().b2(Long.valueOf(j32));
                                    if (b22 == null) {
                                        jlb O0 = b92Var3.getMessagesController().O0(Long.valueOf(b92Var3.A0));
                                        cob cobVar = O0.photo;
                                        if (cobVar != null && cobVar.photo_big != null) {
                                            PhotoViewer.s0().U1(null, b92Var3, null);
                                            cob cobVar2 = O0.photo;
                                            int i92 = cobVar2.dc_id;
                                            if (i92 != 0) {
                                                cobVar2.photo_big.dc_id = i92;
                                            }
                                            nlb nlbVar42 = b92Var3.C0;
                                            if (nlbVar42 != null) {
                                                TLRPC.Photo photo = nlbVar42.chat_photo;
                                                if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                    vo5Var = vo5.i(b92Var3.C0.chat_photo.video_sizes.get(0), b92Var3.C0.chat_photo);
                                                }
                                            }
                                            PhotoViewer.s0().n1(null, O0.photo.photo_big, null, vo5Var, null, null, null, 0, x82Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    } else {
                                        u9d u9dVar = b22.photo;
                                        if (u9dVar != null && u9dVar.photo_big != null) {
                                            PhotoViewer.s0().U1(null, b92Var3, null);
                                            u9d u9dVar2 = b22.photo;
                                            int i102 = u9dVar2.dc_id;
                                            if (i102 != 0) {
                                                u9dVar2.photo_big.dc_id = i102;
                                            }
                                            PhotoViewer.s0().n1(null, b22.photo.photo_big, null, null, null, null, null, 0, x82Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    }
                                }
                                break;
                            case 2:
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", b92Var3.A0);
                                bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                nf2 nf2Var = new nf2(bundle);
                                nf2Var.J0(b92Var3.C0);
                                b92Var3.presentFragment(nf2Var);
                                break;
                            case 3:
                                Bundle bundle2 = new Bundle();
                                bundle2.putLong("chat_id", b92Var3.A0);
                                bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                nf2 nf2Var2 = new nf2(bundle2);
                                nf2Var2.J0(b92Var3.C0);
                                b92Var3.presentFragment(nf2Var2);
                                break;
                            case 4:
                                b92Var3.presentFragment(new sv0(b92Var3.A0));
                                break;
                            case 5:
                                b92Var3.presentFragment(new gh1(-b92Var3.A0));
                                break;
                            case 6:
                                b92Var3.presentFragment(new pg1(b92Var3.B0));
                                break;
                            case 7:
                                b92Var3.presentFragment(tza.k0(false, b92Var3.B0));
                                break;
                            case 8:
                                Bundle bundle3 = new Bundle();
                                bundle3.putLong("bot_id", b92Var3.G0);
                                b92Var3.presentFragment(new sf1(bundle3));
                                break;
                            case 9:
                                b92Var3.presentFragment(new fc(b92Var3.G0));
                                break;
                            case 10:
                                i4h.u(view.getContext(), "https://t.me/BotFather?start=" + b92.k0(b92Var3.H0) + "-intro");
                                break;
                            case 11:
                                i4h.u(view.getContext(), "https://t.me/BotFather?start=" + b92.k0(b92Var3.H0) + "-commands");
                                break;
                            case 12:
                                b92Var3.v0();
                                break;
                            case 13:
                                i4h.u(view.getContext(), "https://t.me/BotFather?start=" + b92.k0(b92Var3.H0));
                                break;
                            case 14:
                                b92Var3.p0();
                                break;
                            case 15:
                                b92 b92Var4 = this.b;
                                sk.r(b92Var4, false, b92Var4.B0, null, false, true, true, false, new t82(b92Var4, (byte) 5));
                                break;
                            case 16:
                                if (pm.L1(b92Var3)) {
                                    qe6 qe6Var = new qe6(4);
                                    qe6Var.p0 = -b92Var3.A0;
                                    nlb nlbVar5 = b92Var3.C0;
                                    if (nlbVar5 != null) {
                                        ykb ykbVar = nlbVar5.location;
                                        if (ykbVar instanceof zkb) {
                                            qe6Var.L0 = (zkb) ykbVar;
                                        }
                                    }
                                    qe6Var.P0 = new t82(b92Var3, (byte) 7);
                                    b92Var3.presentFragment(qe6Var);
                                    break;
                                }
                                break;
                            case 17:
                                long j4 = b92Var3.A0;
                                wre wreVar72 = b92Var3.L;
                                m92 m92Var = new m92(j4, wreVar72 != null && wreVar72.getVisibility() == 0);
                                nlb nlbVar6 = b92Var3.C0;
                                m92Var.c0 = nlbVar6;
                                if (nlbVar6 != null) {
                                    cvb cvbVar = nlbVar6.exported_invite;
                                    if (cvbVar != null) {
                                        m92Var.p0 = cvbVar;
                                    } else {
                                        m92Var.j0(false);
                                    }
                                }
                                b92Var3.presentFragment(m92Var);
                                break;
                            case 18:
                                m92 m92Var2 = new m92(b92Var3.A0, false);
                                m92Var2.u0 = true;
                                b92Var3.presentFragment(m92Var2);
                                break;
                            case 19:
                                long j5 = b92Var3.A0;
                                ba2 ba2Var = new ba2(null);
                                ba2Var.w = new ArrayList();
                                ba2Var.S = false;
                                ba2Var.T = false;
                                ba2Var.I = j5;
                                jlb O02 = ba2Var.getMessagesController().O0(Long.valueOf(j5));
                                ba2Var.f = O02;
                                ba2Var.s = lc2.T(O02) && !ba2Var.f.megagroup;
                                ba2Var.h = b92Var3.C0;
                                b92Var3.presentFragment(ba2Var);
                                break;
                            case 20:
                                ql8 ql8Var = new ql8(b92Var3.A0);
                                ql8Var.s = new t82(b92Var3, b42);
                                b92Var3.presentFragment(ql8Var);
                                break;
                            case 21:
                                b92Var3.l0();
                                break;
                            case 22:
                                de5 de5Var = new de5(-b92Var3.B0.id);
                                de5Var.c = b92Var3.Q0;
                                de5Var.p0 = b92Var3;
                                b92Var3.presentFragment(de5Var);
                                break;
                            case 23:
                                Bundle bundle4 = new Bundle();
                                bundle4.putLong("chat_id", b92Var3.A0);
                                bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(b92Var3.N0 || b92Var3.B0.gigagroup) || lc2.Y(b92Var3.B0)) ? 3 : 0);
                                nf2 nf2Var3 = new nf2(bundle4);
                                nf2Var3.J0(b92Var3.C0);
                                b92Var3.presentFragment(nf2Var3);
                                break;
                            case 24:
                                ul6 ul6Var = new ul6(b92Var3.A0, 0, 0L);
                                nlb nlbVar7 = b92Var3.C0;
                                ul6Var.u0(nlbVar7, nlbVar7.exported_invite);
                                b92Var3.presentFragment(ul6Var);
                                break;
                            default:
                                if (!lc2.V(b92Var3.B0)) {
                                    Bundle bundle5 = new Bundle();
                                    bundle5.putLong("chat_id", b92Var3.A0);
                                    vc2 vc2Var = new vc2(bundle5);
                                    nlb nlbVar8 = b92Var3.C0;
                                    vc2Var.b = nlbVar8;
                                    if (nlbVar8 != null) {
                                        if (vc2Var.a == null) {
                                            vc2Var.a = vc2Var.getMessagesController().O0(Long.valueOf(vc2Var.c));
                                        }
                                        vc2Var.d = new ArrayList();
                                        fob fobVar = nlbVar8.available_reactions;
                                        if (fobVar instanceof gob) {
                                            vc2Var.w = (byte) 0;
                                        } else if (fobVar instanceof hob) {
                                            vc2Var.w = (byte) 2;
                                        } else if (fobVar instanceof iob) {
                                            iob iobVar = (iob) fobVar;
                                            while (r9 < iobVar.reactions.size()) {
                                                if (iobVar.reactions.get(r9) instanceof eqc) {
                                                    vc2Var.d.add(((eqc) iobVar.reactions.get(r9)).emoticon);
                                                }
                                                r9++;
                                            }
                                            vc2Var.w = (byte) 1;
                                        }
                                    }
                                    b92Var3.presentFragment(vc2Var);
                                    break;
                                } else {
                                    b92Var3.presentFragment(new m82(b92Var3.A0, b92Var3.C0));
                                    break;
                                }
                        }
                    }
                });
            } else {
                i = i8;
                i2 = -2;
            }
            if (!lc2.V(this.B0) || lc2.Y(this.B0)) {
                context3 = context;
                frameLayout = frameLayout2;
                num = 1;
                b92Var = this;
            } else {
                long j4 = -this.B0.id;
                num = 1;
                wre wreVar12 = new wre(23, this.resourceProvider, context, false, true);
                context3 = context;
                this.R = wreVar12;
                fwe.Q(wreVar12, eve.L0(true), fwe.M(i), fwe.M(eve.c6));
                this.R.n(R.drawable.msg_translate, md6.L0(2131752394), this.B0.autotranslation);
                final byte b10 = 0;
                getMessagesController().I0().B(j4, new xjf(this) { // from class: o82
                    public final /* synthetic */ b92 b;

                    {
                        this.b = this;
                    }

                    @Override // xjf
                    public final void a(Object obj) {
                        byte b11 = b10;
                        b92 b92Var3 = this.b;
                        usd usdVar = (usd) obj;
                        switch (b11) {
                            case 0:
                                if (usdVar != null) {
                                    b92Var3.R.getCheckBox().setIcon(usdVar.level < b92Var3.getMessagesController().r4.m2.f() ? R.drawable.permission_locked : 0);
                                    break;
                                }
                                break;
                            default:
                                b92Var3.Q0 = usdVar;
                                break;
                        }
                    }
                });
                this.J.addView(this.R, f2i.o(-1, i2));
                frameLayout = frameLayout2;
                b92Var = this;
                this.R.setOnClickListener(new yh(this, new boolean[]{false}, j4, (byte) 2));
            }
            if (!b92Var.N0 && lc2.w(2, b92Var.B0) && (lc2.T(b92Var.B0) || b92Var.B0.creator)) {
                wre wreVar13 = new wre(context3);
                b92Var.S = wreVar13;
                fwe.Q(wreVar13, eve.L0(true), fwe.M(i), fwe.M(eve.c6));
                b92Var.J.addView(b92Var.S, f2i.o(-1, i2));
                b92Var.S.setOnClickListener(new mc1((Object) b92Var, (Object) context3, (byte) 14));
            }
            if (lc2.n0(b92Var.B0) && lc2.N(b92Var.B0) && !lc2.Y(b92Var.B0)) {
                final byte b11 = 1;
                rd7.w1(b92Var.currentAccount).I0().B(-b92Var.B0.id, new xjf(b92Var) { // from class: o82
                    public final /* synthetic */ b92 b;

                    {
                        this.b = b92Var;
                    }

                    @Override // xjf
                    public final void a(Object obj) {
                        byte b112 = b11;
                        b92 b92Var3 = this.b;
                        usd usdVar = (usd) obj;
                        switch (b112) {
                            case 0:
                                if (usdVar != null) {
                                    b92Var3.R.getCheckBox().setIcon(usdVar.level < b92Var3.getMessagesController().r4.m2.f() ? R.drawable.permission_locked : 0);
                                    break;
                                }
                                break;
                            default:
                                b92Var3.Q0 = usdVar;
                                break;
                        }
                    }
                });
                k68 k68Var2 = new k68(b92Var.currentAccount, -b92Var.B0.id, b92Var.getResourceProvider(), context3);
                b92Var.Q = k68Var2;
                fwe.Q(k68Var2, eve.L0(true), fwe.M(i), fwe.M(eve.c6));
                b92Var.J.addView(b92Var.Q, f2i.o(-1, i2));
                final byte b12 = 22;
                b92Var.Q.setOnClickListener(new View.OnClickListener(b92Var) { // from class: n82
                    public final /* synthetic */ b92 b;

                    {
                        this.b = b92Var;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b32 = b12;
                        vo5 vo5Var = null;
                        byte b42 = 4;
                        b92 b92Var3 = this.b;
                        switch (b32) {
                            case 0:
                                Bundle h = s98.h(9, "chatMode");
                                h.putLong("chat_id", b92Var3.A0);
                                h.putLong("welcome_messages_chat_id", b92Var3.A0);
                                b92Var3.presentFragment(new ku1(h));
                                break;
                            case 1:
                                x82 x82Var = b92Var3.V0;
                                long j32 = b92Var3.G0;
                                if (!b92Var3.s.g()) {
                                    w8d b22 = j32 == 0 ? null : b92Var3.getMessagesController().b2(Long.valueOf(j32));
                                    if (b22 == null) {
                                        jlb O0 = b92Var3.getMessagesController().O0(Long.valueOf(b92Var3.A0));
                                        cob cobVar = O0.photo;
                                        if (cobVar != null && cobVar.photo_big != null) {
                                            PhotoViewer.s0().U1(null, b92Var3, null);
                                            cob cobVar2 = O0.photo;
                                            int i92 = cobVar2.dc_id;
                                            if (i92 != 0) {
                                                cobVar2.photo_big.dc_id = i92;
                                            }
                                            nlb nlbVar42 = b92Var3.C0;
                                            if (nlbVar42 != null) {
                                                TLRPC.Photo photo = nlbVar42.chat_photo;
                                                if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                    vo5Var = vo5.i(b92Var3.C0.chat_photo.video_sizes.get(0), b92Var3.C0.chat_photo);
                                                }
                                            }
                                            PhotoViewer.s0().n1(null, O0.photo.photo_big, null, vo5Var, null, null, null, 0, x82Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    } else {
                                        u9d u9dVar = b22.photo;
                                        if (u9dVar != null && u9dVar.photo_big != null) {
                                            PhotoViewer.s0().U1(null, b92Var3, null);
                                            u9d u9dVar2 = b22.photo;
                                            int i102 = u9dVar2.dc_id;
                                            if (i102 != 0) {
                                                u9dVar2.photo_big.dc_id = i102;
                                            }
                                            PhotoViewer.s0().n1(null, b22.photo.photo_big, null, null, null, null, null, 0, x82Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    }
                                }
                                break;
                            case 2:
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", b92Var3.A0);
                                bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                nf2 nf2Var = new nf2(bundle);
                                nf2Var.J0(b92Var3.C0);
                                b92Var3.presentFragment(nf2Var);
                                break;
                            case 3:
                                Bundle bundle2 = new Bundle();
                                bundle2.putLong("chat_id", b92Var3.A0);
                                bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                nf2 nf2Var2 = new nf2(bundle2);
                                nf2Var2.J0(b92Var3.C0);
                                b92Var3.presentFragment(nf2Var2);
                                break;
                            case 4:
                                b92Var3.presentFragment(new sv0(b92Var3.A0));
                                break;
                            case 5:
                                b92Var3.presentFragment(new gh1(-b92Var3.A0));
                                break;
                            case 6:
                                b92Var3.presentFragment(new pg1(b92Var3.B0));
                                break;
                            case 7:
                                b92Var3.presentFragment(tza.k0(false, b92Var3.B0));
                                break;
                            case 8:
                                Bundle bundle3 = new Bundle();
                                bundle3.putLong("bot_id", b92Var3.G0);
                                b92Var3.presentFragment(new sf1(bundle3));
                                break;
                            case 9:
                                b92Var3.presentFragment(new fc(b92Var3.G0));
                                break;
                            case 10:
                                i4h.u(view.getContext(), "https://t.me/BotFather?start=" + b92.k0(b92Var3.H0) + "-intro");
                                break;
                            case 11:
                                i4h.u(view.getContext(), "https://t.me/BotFather?start=" + b92.k0(b92Var3.H0) + "-commands");
                                break;
                            case 12:
                                b92Var3.v0();
                                break;
                            case 13:
                                i4h.u(view.getContext(), "https://t.me/BotFather?start=" + b92.k0(b92Var3.H0));
                                break;
                            case 14:
                                b92Var3.p0();
                                break;
                            case 15:
                                b92 b92Var4 = this.b;
                                sk.r(b92Var4, false, b92Var4.B0, null, false, true, true, false, new t82(b92Var4, (byte) 5));
                                break;
                            case 16:
                                if (pm.L1(b92Var3)) {
                                    qe6 qe6Var = new qe6(4);
                                    qe6Var.p0 = -b92Var3.A0;
                                    nlb nlbVar5 = b92Var3.C0;
                                    if (nlbVar5 != null) {
                                        ykb ykbVar = nlbVar5.location;
                                        if (ykbVar instanceof zkb) {
                                            qe6Var.L0 = (zkb) ykbVar;
                                        }
                                    }
                                    qe6Var.P0 = new t82(b92Var3, (byte) 7);
                                    b92Var3.presentFragment(qe6Var);
                                    break;
                                }
                                break;
                            case 17:
                                long j42 = b92Var3.A0;
                                wre wreVar72 = b92Var3.L;
                                m92 m92Var = new m92(j42, wreVar72 != null && wreVar72.getVisibility() == 0);
                                nlb nlbVar6 = b92Var3.C0;
                                m92Var.c0 = nlbVar6;
                                if (nlbVar6 != null) {
                                    cvb cvbVar = nlbVar6.exported_invite;
                                    if (cvbVar != null) {
                                        m92Var.p0 = cvbVar;
                                    } else {
                                        m92Var.j0(false);
                                    }
                                }
                                b92Var3.presentFragment(m92Var);
                                break;
                            case 18:
                                m92 m92Var2 = new m92(b92Var3.A0, false);
                                m92Var2.u0 = true;
                                b92Var3.presentFragment(m92Var2);
                                break;
                            case 19:
                                long j5 = b92Var3.A0;
                                ba2 ba2Var = new ba2(null);
                                ba2Var.w = new ArrayList();
                                ba2Var.S = false;
                                ba2Var.T = false;
                                ba2Var.I = j5;
                                jlb O02 = ba2Var.getMessagesController().O0(Long.valueOf(j5));
                                ba2Var.f = O02;
                                ba2Var.s = lc2.T(O02) && !ba2Var.f.megagroup;
                                ba2Var.h = b92Var3.C0;
                                b92Var3.presentFragment(ba2Var);
                                break;
                            case 20:
                                ql8 ql8Var = new ql8(b92Var3.A0);
                                ql8Var.s = new t82(b92Var3, b42);
                                b92Var3.presentFragment(ql8Var);
                                break;
                            case 21:
                                b92Var3.l0();
                                break;
                            case 22:
                                de5 de5Var = new de5(-b92Var3.B0.id);
                                de5Var.c = b92Var3.Q0;
                                de5Var.p0 = b92Var3;
                                b92Var3.presentFragment(de5Var);
                                break;
                            case 23:
                                Bundle bundle4 = new Bundle();
                                bundle4.putLong("chat_id", b92Var3.A0);
                                bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(b92Var3.N0 || b92Var3.B0.gigagroup) || lc2.Y(b92Var3.B0)) ? 3 : 0);
                                nf2 nf2Var3 = new nf2(bundle4);
                                nf2Var3.J0(b92Var3.C0);
                                b92Var3.presentFragment(nf2Var3);
                                break;
                            case 24:
                                ul6 ul6Var = new ul6(b92Var3.A0, 0, 0L);
                                nlb nlbVar7 = b92Var3.C0;
                                ul6Var.u0(nlbVar7, nlbVar7.exported_invite);
                                b92Var3.presentFragment(ul6Var);
                                break;
                            default:
                                if (!lc2.V(b92Var3.B0)) {
                                    Bundle bundle5 = new Bundle();
                                    bundle5.putLong("chat_id", b92Var3.A0);
                                    vc2 vc2Var = new vc2(bundle5);
                                    nlb nlbVar8 = b92Var3.C0;
                                    vc2Var.b = nlbVar8;
                                    if (nlbVar8 != null) {
                                        if (vc2Var.a == null) {
                                            vc2Var.a = vc2Var.getMessagesController().O0(Long.valueOf(vc2Var.c));
                                        }
                                        vc2Var.d = new ArrayList();
                                        fob fobVar = nlbVar8.available_reactions;
                                        if (fobVar instanceof gob) {
                                            vc2Var.w = (byte) 0;
                                        } else if (fobVar instanceof hob) {
                                            vc2Var.w = (byte) 2;
                                        } else if (fobVar instanceof iob) {
                                            iob iobVar = (iob) fobVar;
                                            while (r9 < iobVar.reactions.size()) {
                                                if (iobVar.reactions.get(r9) instanceof eqc) {
                                                    vc2Var.d.add(((eqc) iobVar.reactions.get(r9)).emoticon);
                                                }
                                                r9++;
                                            }
                                            vc2Var.w = (byte) 1;
                                        }
                                    }
                                    b92Var3.presentFragment(vc2Var);
                                    break;
                                } else {
                                    b92Var3.presentFragment(new m82(b92Var3.A0, b92Var3.C0));
                                    break;
                                }
                        }
                    }
                });
            }
            if (b92Var.N0 || !b92Var.B0.creator) {
                context2 = context;
            } else {
                wre wreVar14 = new wre(23, null, context, false, true);
                context2 = context;
                b92Var.V = wreVar14;
                fwe.Q(wreVar14, eve.L0(true), fwe.M(i), fwe.M(eve.c6));
                b92Var.V.n(R.drawable.msg_topics, md6.L0(2131752206), b92Var.J0);
                b92Var.V.getCheckBox().setIcon(b92Var.K0 ? 0 : R.drawable.permission_locked);
                b92Var.J.addView(b92Var.V, f2i.c(-2.0f, -1));
                b92Var.V.setOnClickListener(new mc1((Object) b92Var, (Object) frameLayout, (byte) 15));
            }
            b92Var.B0();
        } else {
            i = i8;
            i2 = -2;
            context2 = context;
            num = 1;
            b92Var = this;
        }
        b92Var.simpleActionBar.E();
        if (b92Var.H0 == null && !lc2.d(b92Var.B0) && b92Var.S == null) {
            bweVar = null;
        } else {
            bweVar = null;
            b92Var.a = b92Var.simpleActionBar.D(1, md6.L0(2131745475), null, null);
        }
        if (b92Var.L == null && b92Var.S == null && b92Var.M == null && b92Var.N == null && b92Var.O == null && b92Var.V == null) {
            i3 = -1;
        } else {
            mse mseVar = new mse(12, b92Var.resourceProvider, context2);
            b92Var.U = mseVar;
            if (b92Var.V != null) {
                mseVar.setText(md6.L0(2131750506));
            } else {
                mseVar.setFixedSize(12);
            }
            i3 = -1;
            t1Var.addView(b92Var.U, f2i.o(-1, i2));
        }
        LinearLayout linearLayout6 = new LinearLayout(context2);
        b92Var.W = linearLayout6;
        linearLayout6.setOrientation(1);
        t1Var.addView(b92Var.W, f2i.o(i3, i2));
        if (b92Var.B0 != null) {
            wre wreVar15 = new wre(context2);
            b92Var.c0 = wreVar15;
            km9 L0 = eve.L0(false);
            int i11 = eve.c6;
            fwe.Q(wreVar15, L0, bweVar, fwe.M(i11));
            wre wreVar16 = b92Var.c0;
            if (!lc2.T(b92Var.B0)) {
                jlb jlbVar6 = b92Var.B0;
                if (!jlbVar6.creator && (!lc2.N(jlbVar6) || !lc2.d(b92Var.B0))) {
                    i5 = 8;
                    wreVar16.setVisibility(i5);
                    final byte b13 = 23;
                    b92Var.c0.setOnClickListener(new View.OnClickListener(b92Var) { // from class: n82
                        public final /* synthetic */ b92 b;

                        {
                            this.b = b92Var;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b32 = b13;
                            vo5 vo5Var = null;
                            byte b42 = 4;
                            b92 b92Var3 = this.b;
                            switch (b32) {
                                case 0:
                                    Bundle h = s98.h(9, "chatMode");
                                    h.putLong("chat_id", b92Var3.A0);
                                    h.putLong("welcome_messages_chat_id", b92Var3.A0);
                                    b92Var3.presentFragment(new ku1(h));
                                    break;
                                case 1:
                                    x82 x82Var = b92Var3.V0;
                                    long j32 = b92Var3.G0;
                                    if (!b92Var3.s.g()) {
                                        w8d b22 = j32 == 0 ? null : b92Var3.getMessagesController().b2(Long.valueOf(j32));
                                        if (b22 == null) {
                                            jlb O0 = b92Var3.getMessagesController().O0(Long.valueOf(b92Var3.A0));
                                            cob cobVar = O0.photo;
                                            if (cobVar != null && cobVar.photo_big != null) {
                                                PhotoViewer.s0().U1(null, b92Var3, null);
                                                cob cobVar2 = O0.photo;
                                                int i92 = cobVar2.dc_id;
                                                if (i92 != 0) {
                                                    cobVar2.photo_big.dc_id = i92;
                                                }
                                                nlb nlbVar42 = b92Var3.C0;
                                                if (nlbVar42 != null) {
                                                    TLRPC.Photo photo = nlbVar42.chat_photo;
                                                    if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                        vo5Var = vo5.i(b92Var3.C0.chat_photo.video_sizes.get(0), b92Var3.C0.chat_photo);
                                                    }
                                                }
                                                PhotoViewer.s0().n1(null, O0.photo.photo_big, null, vo5Var, null, null, null, 0, x82Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        } else {
                                            u9d u9dVar = b22.photo;
                                            if (u9dVar != null && u9dVar.photo_big != null) {
                                                PhotoViewer.s0().U1(null, b92Var3, null);
                                                u9d u9dVar2 = b22.photo;
                                                int i102 = u9dVar2.dc_id;
                                                if (i102 != 0) {
                                                    u9dVar2.photo_big.dc_id = i102;
                                                }
                                                PhotoViewer.s0().n1(null, b22.photo.photo_big, null, null, null, null, null, 0, x82Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        }
                                    }
                                    break;
                                case 2:
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("chat_id", b92Var3.A0);
                                    bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                    nf2 nf2Var = new nf2(bundle);
                                    nf2Var.J0(b92Var3.C0);
                                    b92Var3.presentFragment(nf2Var);
                                    break;
                                case 3:
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putLong("chat_id", b92Var3.A0);
                                    bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                    nf2 nf2Var2 = new nf2(bundle2);
                                    nf2Var2.J0(b92Var3.C0);
                                    b92Var3.presentFragment(nf2Var2);
                                    break;
                                case 4:
                                    b92Var3.presentFragment(new sv0(b92Var3.A0));
                                    break;
                                case 5:
                                    b92Var3.presentFragment(new gh1(-b92Var3.A0));
                                    break;
                                case 6:
                                    b92Var3.presentFragment(new pg1(b92Var3.B0));
                                    break;
                                case 7:
                                    b92Var3.presentFragment(tza.k0(false, b92Var3.B0));
                                    break;
                                case 8:
                                    Bundle bundle3 = new Bundle();
                                    bundle3.putLong("bot_id", b92Var3.G0);
                                    b92Var3.presentFragment(new sf1(bundle3));
                                    break;
                                case 9:
                                    b92Var3.presentFragment(new fc(b92Var3.G0));
                                    break;
                                case 10:
                                    i4h.u(view.getContext(), "https://t.me/BotFather?start=" + b92.k0(b92Var3.H0) + "-intro");
                                    break;
                                case 11:
                                    i4h.u(view.getContext(), "https://t.me/BotFather?start=" + b92.k0(b92Var3.H0) + "-commands");
                                    break;
                                case 12:
                                    b92Var3.v0();
                                    break;
                                case 13:
                                    i4h.u(view.getContext(), "https://t.me/BotFather?start=" + b92.k0(b92Var3.H0));
                                    break;
                                case 14:
                                    b92Var3.p0();
                                    break;
                                case 15:
                                    b92 b92Var4 = this.b;
                                    sk.r(b92Var4, false, b92Var4.B0, null, false, true, true, false, new t82(b92Var4, (byte) 5));
                                    break;
                                case 16:
                                    if (pm.L1(b92Var3)) {
                                        qe6 qe6Var = new qe6(4);
                                        qe6Var.p0 = -b92Var3.A0;
                                        nlb nlbVar5 = b92Var3.C0;
                                        if (nlbVar5 != null) {
                                            ykb ykbVar = nlbVar5.location;
                                            if (ykbVar instanceof zkb) {
                                                qe6Var.L0 = (zkb) ykbVar;
                                            }
                                        }
                                        qe6Var.P0 = new t82(b92Var3, (byte) 7);
                                        b92Var3.presentFragment(qe6Var);
                                        break;
                                    }
                                    break;
                                case 17:
                                    long j42 = b92Var3.A0;
                                    wre wreVar72 = b92Var3.L;
                                    m92 m92Var = new m92(j42, wreVar72 != null && wreVar72.getVisibility() == 0);
                                    nlb nlbVar6 = b92Var3.C0;
                                    m92Var.c0 = nlbVar6;
                                    if (nlbVar6 != null) {
                                        cvb cvbVar = nlbVar6.exported_invite;
                                        if (cvbVar != null) {
                                            m92Var.p0 = cvbVar;
                                        } else {
                                            m92Var.j0(false);
                                        }
                                    }
                                    b92Var3.presentFragment(m92Var);
                                    break;
                                case 18:
                                    m92 m92Var2 = new m92(b92Var3.A0, false);
                                    m92Var2.u0 = true;
                                    b92Var3.presentFragment(m92Var2);
                                    break;
                                case 19:
                                    long j5 = b92Var3.A0;
                                    ba2 ba2Var = new ba2(null);
                                    ba2Var.w = new ArrayList();
                                    ba2Var.S = false;
                                    ba2Var.T = false;
                                    ba2Var.I = j5;
                                    jlb O02 = ba2Var.getMessagesController().O0(Long.valueOf(j5));
                                    ba2Var.f = O02;
                                    ba2Var.s = lc2.T(O02) && !ba2Var.f.megagroup;
                                    ba2Var.h = b92Var3.C0;
                                    b92Var3.presentFragment(ba2Var);
                                    break;
                                case 20:
                                    ql8 ql8Var = new ql8(b92Var3.A0);
                                    ql8Var.s = new t82(b92Var3, b42);
                                    b92Var3.presentFragment(ql8Var);
                                    break;
                                case 21:
                                    b92Var3.l0();
                                    break;
                                case 22:
                                    de5 de5Var = new de5(-b92Var3.B0.id);
                                    de5Var.c = b92Var3.Q0;
                                    de5Var.p0 = b92Var3;
                                    b92Var3.presentFragment(de5Var);
                                    break;
                                case 23:
                                    Bundle bundle4 = new Bundle();
                                    bundle4.putLong("chat_id", b92Var3.A0);
                                    bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(b92Var3.N0 || b92Var3.B0.gigagroup) || lc2.Y(b92Var3.B0)) ? 3 : 0);
                                    nf2 nf2Var3 = new nf2(bundle4);
                                    nf2Var3.J0(b92Var3.C0);
                                    b92Var3.presentFragment(nf2Var3);
                                    break;
                                case 24:
                                    ul6 ul6Var = new ul6(b92Var3.A0, 0, 0L);
                                    nlb nlbVar7 = b92Var3.C0;
                                    ul6Var.u0(nlbVar7, nlbVar7.exported_invite);
                                    b92Var3.presentFragment(ul6Var);
                                    break;
                                default:
                                    if (!lc2.V(b92Var3.B0)) {
                                        Bundle bundle5 = new Bundle();
                                        bundle5.putLong("chat_id", b92Var3.A0);
                                        vc2 vc2Var = new vc2(bundle5);
                                        nlb nlbVar8 = b92Var3.C0;
                                        vc2Var.b = nlbVar8;
                                        if (nlbVar8 != null) {
                                            if (vc2Var.a == null) {
                                                vc2Var.a = vc2Var.getMessagesController().O0(Long.valueOf(vc2Var.c));
                                            }
                                            vc2Var.d = new ArrayList();
                                            fob fobVar = nlbVar8.available_reactions;
                                            if (fobVar instanceof gob) {
                                                vc2Var.w = (byte) 0;
                                            } else if (fobVar instanceof hob) {
                                                vc2Var.w = (byte) 2;
                                            } else if (fobVar instanceof iob) {
                                                iob iobVar = (iob) fobVar;
                                                while (r9 < iobVar.reactions.size()) {
                                                    if (iobVar.reactions.get(r9) instanceof eqc) {
                                                        vc2Var.d.add(((eqc) iobVar.reactions.get(r9)).emoticon);
                                                    }
                                                    r9++;
                                                }
                                                vc2Var.w = (byte) 1;
                                            }
                                        }
                                        b92Var3.presentFragment(vc2Var);
                                        break;
                                    } else {
                                        b92Var3.presentFragment(new m82(b92Var3.A0, b92Var3.C0));
                                        break;
                                    }
                            }
                        }
                    });
                    wre wreVar17 = new wre(context2);
                    b92Var.a0 = wreVar17;
                    fwe.Q(wreVar17, eve.L0(false), bweVar, fwe.M(i11));
                    final byte b14 = 24;
                    b92Var.a0.setOnClickListener(new View.OnClickListener(b92Var) { // from class: n82
                        public final /* synthetic */ b92 b;

                        {
                            this.b = b92Var;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b32 = b14;
                            vo5 vo5Var = null;
                            byte b42 = 4;
                            b92 b92Var3 = this.b;
                            switch (b32) {
                                case 0:
                                    Bundle h = s98.h(9, "chatMode");
                                    h.putLong("chat_id", b92Var3.A0);
                                    h.putLong("welcome_messages_chat_id", b92Var3.A0);
                                    b92Var3.presentFragment(new ku1(h));
                                    break;
                                case 1:
                                    x82 x82Var = b92Var3.V0;
                                    long j32 = b92Var3.G0;
                                    if (!b92Var3.s.g()) {
                                        w8d b22 = j32 == 0 ? null : b92Var3.getMessagesController().b2(Long.valueOf(j32));
                                        if (b22 == null) {
                                            jlb O0 = b92Var3.getMessagesController().O0(Long.valueOf(b92Var3.A0));
                                            cob cobVar = O0.photo;
                                            if (cobVar != null && cobVar.photo_big != null) {
                                                PhotoViewer.s0().U1(null, b92Var3, null);
                                                cob cobVar2 = O0.photo;
                                                int i92 = cobVar2.dc_id;
                                                if (i92 != 0) {
                                                    cobVar2.photo_big.dc_id = i92;
                                                }
                                                nlb nlbVar42 = b92Var3.C0;
                                                if (nlbVar42 != null) {
                                                    TLRPC.Photo photo = nlbVar42.chat_photo;
                                                    if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                        vo5Var = vo5.i(b92Var3.C0.chat_photo.video_sizes.get(0), b92Var3.C0.chat_photo);
                                                    }
                                                }
                                                PhotoViewer.s0().n1(null, O0.photo.photo_big, null, vo5Var, null, null, null, 0, x82Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        } else {
                                            u9d u9dVar = b22.photo;
                                            if (u9dVar != null && u9dVar.photo_big != null) {
                                                PhotoViewer.s0().U1(null, b92Var3, null);
                                                u9d u9dVar2 = b22.photo;
                                                int i102 = u9dVar2.dc_id;
                                                if (i102 != 0) {
                                                    u9dVar2.photo_big.dc_id = i102;
                                                }
                                                PhotoViewer.s0().n1(null, b22.photo.photo_big, null, null, null, null, null, 0, x82Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        }
                                    }
                                    break;
                                case 2:
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("chat_id", b92Var3.A0);
                                    bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                    nf2 nf2Var = new nf2(bundle);
                                    nf2Var.J0(b92Var3.C0);
                                    b92Var3.presentFragment(nf2Var);
                                    break;
                                case 3:
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putLong("chat_id", b92Var3.A0);
                                    bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                    nf2 nf2Var2 = new nf2(bundle2);
                                    nf2Var2.J0(b92Var3.C0);
                                    b92Var3.presentFragment(nf2Var2);
                                    break;
                                case 4:
                                    b92Var3.presentFragment(new sv0(b92Var3.A0));
                                    break;
                                case 5:
                                    b92Var3.presentFragment(new gh1(-b92Var3.A0));
                                    break;
                                case 6:
                                    b92Var3.presentFragment(new pg1(b92Var3.B0));
                                    break;
                                case 7:
                                    b92Var3.presentFragment(tza.k0(false, b92Var3.B0));
                                    break;
                                case 8:
                                    Bundle bundle3 = new Bundle();
                                    bundle3.putLong("bot_id", b92Var3.G0);
                                    b92Var3.presentFragment(new sf1(bundle3));
                                    break;
                                case 9:
                                    b92Var3.presentFragment(new fc(b92Var3.G0));
                                    break;
                                case 10:
                                    i4h.u(view.getContext(), "https://t.me/BotFather?start=" + b92.k0(b92Var3.H0) + "-intro");
                                    break;
                                case 11:
                                    i4h.u(view.getContext(), "https://t.me/BotFather?start=" + b92.k0(b92Var3.H0) + "-commands");
                                    break;
                                case 12:
                                    b92Var3.v0();
                                    break;
                                case 13:
                                    i4h.u(view.getContext(), "https://t.me/BotFather?start=" + b92.k0(b92Var3.H0));
                                    break;
                                case 14:
                                    b92Var3.p0();
                                    break;
                                case 15:
                                    b92 b92Var4 = this.b;
                                    sk.r(b92Var4, false, b92Var4.B0, null, false, true, true, false, new t82(b92Var4, (byte) 5));
                                    break;
                                case 16:
                                    if (pm.L1(b92Var3)) {
                                        qe6 qe6Var = new qe6(4);
                                        qe6Var.p0 = -b92Var3.A0;
                                        nlb nlbVar5 = b92Var3.C0;
                                        if (nlbVar5 != null) {
                                            ykb ykbVar = nlbVar5.location;
                                            if (ykbVar instanceof zkb) {
                                                qe6Var.L0 = (zkb) ykbVar;
                                            }
                                        }
                                        qe6Var.P0 = new t82(b92Var3, (byte) 7);
                                        b92Var3.presentFragment(qe6Var);
                                        break;
                                    }
                                    break;
                                case 17:
                                    long j42 = b92Var3.A0;
                                    wre wreVar72 = b92Var3.L;
                                    m92 m92Var = new m92(j42, wreVar72 != null && wreVar72.getVisibility() == 0);
                                    nlb nlbVar6 = b92Var3.C0;
                                    m92Var.c0 = nlbVar6;
                                    if (nlbVar6 != null) {
                                        cvb cvbVar = nlbVar6.exported_invite;
                                        if (cvbVar != null) {
                                            m92Var.p0 = cvbVar;
                                        } else {
                                            m92Var.j0(false);
                                        }
                                    }
                                    b92Var3.presentFragment(m92Var);
                                    break;
                                case 18:
                                    m92 m92Var2 = new m92(b92Var3.A0, false);
                                    m92Var2.u0 = true;
                                    b92Var3.presentFragment(m92Var2);
                                    break;
                                case 19:
                                    long j5 = b92Var3.A0;
                                    ba2 ba2Var = new ba2(null);
                                    ba2Var.w = new ArrayList();
                                    ba2Var.S = false;
                                    ba2Var.T = false;
                                    ba2Var.I = j5;
                                    jlb O02 = ba2Var.getMessagesController().O0(Long.valueOf(j5));
                                    ba2Var.f = O02;
                                    ba2Var.s = lc2.T(O02) && !ba2Var.f.megagroup;
                                    ba2Var.h = b92Var3.C0;
                                    b92Var3.presentFragment(ba2Var);
                                    break;
                                case 20:
                                    ql8 ql8Var = new ql8(b92Var3.A0);
                                    ql8Var.s = new t82(b92Var3, b42);
                                    b92Var3.presentFragment(ql8Var);
                                    break;
                                case 21:
                                    b92Var3.l0();
                                    break;
                                case 22:
                                    de5 de5Var = new de5(-b92Var3.B0.id);
                                    de5Var.c = b92Var3.Q0;
                                    de5Var.p0 = b92Var3;
                                    b92Var3.presentFragment(de5Var);
                                    break;
                                case 23:
                                    Bundle bundle4 = new Bundle();
                                    bundle4.putLong("chat_id", b92Var3.A0);
                                    bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(b92Var3.N0 || b92Var3.B0.gigagroup) || lc2.Y(b92Var3.B0)) ? 3 : 0);
                                    nf2 nf2Var3 = new nf2(bundle4);
                                    nf2Var3.J0(b92Var3.C0);
                                    b92Var3.presentFragment(nf2Var3);
                                    break;
                                case 24:
                                    ul6 ul6Var = new ul6(b92Var3.A0, 0, 0L);
                                    nlb nlbVar7 = b92Var3.C0;
                                    ul6Var.u0(nlbVar7, nlbVar7.exported_invite);
                                    b92Var3.presentFragment(ul6Var);
                                    break;
                                default:
                                    if (!lc2.V(b92Var3.B0)) {
                                        Bundle bundle5 = new Bundle();
                                        bundle5.putLong("chat_id", b92Var3.A0);
                                        vc2 vc2Var = new vc2(bundle5);
                                        nlb nlbVar8 = b92Var3.C0;
                                        vc2Var.b = nlbVar8;
                                        if (nlbVar8 != null) {
                                            if (vc2Var.a == null) {
                                                vc2Var.a = vc2Var.getMessagesController().O0(Long.valueOf(vc2Var.c));
                                            }
                                            vc2Var.d = new ArrayList();
                                            fob fobVar = nlbVar8.available_reactions;
                                            if (fobVar instanceof gob) {
                                                vc2Var.w = (byte) 0;
                                            } else if (fobVar instanceof hob) {
                                                vc2Var.w = (byte) 2;
                                            } else if (fobVar instanceof iob) {
                                                iob iobVar = (iob) fobVar;
                                                while (r9 < iobVar.reactions.size()) {
                                                    if (iobVar.reactions.get(r9) instanceof eqc) {
                                                        vc2Var.d.add(((eqc) iobVar.reactions.get(r9)).emoticon);
                                                    }
                                                    r9++;
                                                }
                                                vc2Var.w = (byte) 1;
                                            }
                                        }
                                        b92Var3.presentFragment(vc2Var);
                                        break;
                                    } else {
                                        b92Var3.presentFragment(new m82(b92Var3.A0, b92Var3.C0));
                                        break;
                                    }
                            }
                        }
                    });
                    wre wreVar18 = new wre(context2);
                    b92Var.T = wreVar18;
                    fwe.Q(wreVar18, eve.L0(false), bweVar, fwe.M(i11));
                    final byte b15 = 25;
                    b92Var.T.setOnClickListener(new View.OnClickListener(b92Var) { // from class: n82
                        public final /* synthetic */ b92 b;

                        {
                            this.b = b92Var;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b32 = b15;
                            vo5 vo5Var = null;
                            byte b42 = 4;
                            b92 b92Var3 = this.b;
                            switch (b32) {
                                case 0:
                                    Bundle h = s98.h(9, "chatMode");
                                    h.putLong("chat_id", b92Var3.A0);
                                    h.putLong("welcome_messages_chat_id", b92Var3.A0);
                                    b92Var3.presentFragment(new ku1(h));
                                    break;
                                case 1:
                                    x82 x82Var = b92Var3.V0;
                                    long j32 = b92Var3.G0;
                                    if (!b92Var3.s.g()) {
                                        w8d b22 = j32 == 0 ? null : b92Var3.getMessagesController().b2(Long.valueOf(j32));
                                        if (b22 == null) {
                                            jlb O0 = b92Var3.getMessagesController().O0(Long.valueOf(b92Var3.A0));
                                            cob cobVar = O0.photo;
                                            if (cobVar != null && cobVar.photo_big != null) {
                                                PhotoViewer.s0().U1(null, b92Var3, null);
                                                cob cobVar2 = O0.photo;
                                                int i92 = cobVar2.dc_id;
                                                if (i92 != 0) {
                                                    cobVar2.photo_big.dc_id = i92;
                                                }
                                                nlb nlbVar42 = b92Var3.C0;
                                                if (nlbVar42 != null) {
                                                    TLRPC.Photo photo = nlbVar42.chat_photo;
                                                    if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                        vo5Var = vo5.i(b92Var3.C0.chat_photo.video_sizes.get(0), b92Var3.C0.chat_photo);
                                                    }
                                                }
                                                PhotoViewer.s0().n1(null, O0.photo.photo_big, null, vo5Var, null, null, null, 0, x82Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        } else {
                                            u9d u9dVar = b22.photo;
                                            if (u9dVar != null && u9dVar.photo_big != null) {
                                                PhotoViewer.s0().U1(null, b92Var3, null);
                                                u9d u9dVar2 = b22.photo;
                                                int i102 = u9dVar2.dc_id;
                                                if (i102 != 0) {
                                                    u9dVar2.photo_big.dc_id = i102;
                                                }
                                                PhotoViewer.s0().n1(null, b22.photo.photo_big, null, null, null, null, null, 0, x82Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        }
                                    }
                                    break;
                                case 2:
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("chat_id", b92Var3.A0);
                                    bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                    nf2 nf2Var = new nf2(bundle);
                                    nf2Var.J0(b92Var3.C0);
                                    b92Var3.presentFragment(nf2Var);
                                    break;
                                case 3:
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putLong("chat_id", b92Var3.A0);
                                    bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                    nf2 nf2Var2 = new nf2(bundle2);
                                    nf2Var2.J0(b92Var3.C0);
                                    b92Var3.presentFragment(nf2Var2);
                                    break;
                                case 4:
                                    b92Var3.presentFragment(new sv0(b92Var3.A0));
                                    break;
                                case 5:
                                    b92Var3.presentFragment(new gh1(-b92Var3.A0));
                                    break;
                                case 6:
                                    b92Var3.presentFragment(new pg1(b92Var3.B0));
                                    break;
                                case 7:
                                    b92Var3.presentFragment(tza.k0(false, b92Var3.B0));
                                    break;
                                case 8:
                                    Bundle bundle3 = new Bundle();
                                    bundle3.putLong("bot_id", b92Var3.G0);
                                    b92Var3.presentFragment(new sf1(bundle3));
                                    break;
                                case 9:
                                    b92Var3.presentFragment(new fc(b92Var3.G0));
                                    break;
                                case 10:
                                    i4h.u(view.getContext(), "https://t.me/BotFather?start=" + b92.k0(b92Var3.H0) + "-intro");
                                    break;
                                case 11:
                                    i4h.u(view.getContext(), "https://t.me/BotFather?start=" + b92.k0(b92Var3.H0) + "-commands");
                                    break;
                                case 12:
                                    b92Var3.v0();
                                    break;
                                case 13:
                                    i4h.u(view.getContext(), "https://t.me/BotFather?start=" + b92.k0(b92Var3.H0));
                                    break;
                                case 14:
                                    b92Var3.p0();
                                    break;
                                case 15:
                                    b92 b92Var4 = this.b;
                                    sk.r(b92Var4, false, b92Var4.B0, null, false, true, true, false, new t82(b92Var4, (byte) 5));
                                    break;
                                case 16:
                                    if (pm.L1(b92Var3)) {
                                        qe6 qe6Var = new qe6(4);
                                        qe6Var.p0 = -b92Var3.A0;
                                        nlb nlbVar5 = b92Var3.C0;
                                        if (nlbVar5 != null) {
                                            ykb ykbVar = nlbVar5.location;
                                            if (ykbVar instanceof zkb) {
                                                qe6Var.L0 = (zkb) ykbVar;
                                            }
                                        }
                                        qe6Var.P0 = new t82(b92Var3, (byte) 7);
                                        b92Var3.presentFragment(qe6Var);
                                        break;
                                    }
                                    break;
                                case 17:
                                    long j42 = b92Var3.A0;
                                    wre wreVar72 = b92Var3.L;
                                    m92 m92Var = new m92(j42, wreVar72 != null && wreVar72.getVisibility() == 0);
                                    nlb nlbVar6 = b92Var3.C0;
                                    m92Var.c0 = nlbVar6;
                                    if (nlbVar6 != null) {
                                        cvb cvbVar = nlbVar6.exported_invite;
                                        if (cvbVar != null) {
                                            m92Var.p0 = cvbVar;
                                        } else {
                                            m92Var.j0(false);
                                        }
                                    }
                                    b92Var3.presentFragment(m92Var);
                                    break;
                                case 18:
                                    m92 m92Var2 = new m92(b92Var3.A0, false);
                                    m92Var2.u0 = true;
                                    b92Var3.presentFragment(m92Var2);
                                    break;
                                case 19:
                                    long j5 = b92Var3.A0;
                                    ba2 ba2Var = new ba2(null);
                                    ba2Var.w = new ArrayList();
                                    ba2Var.S = false;
                                    ba2Var.T = false;
                                    ba2Var.I = j5;
                                    jlb O02 = ba2Var.getMessagesController().O0(Long.valueOf(j5));
                                    ba2Var.f = O02;
                                    ba2Var.s = lc2.T(O02) && !ba2Var.f.megagroup;
                                    ba2Var.h = b92Var3.C0;
                                    b92Var3.presentFragment(ba2Var);
                                    break;
                                case 20:
                                    ql8 ql8Var = new ql8(b92Var3.A0);
                                    ql8Var.s = new t82(b92Var3, b42);
                                    b92Var3.presentFragment(ql8Var);
                                    break;
                                case 21:
                                    b92Var3.l0();
                                    break;
                                case 22:
                                    de5 de5Var = new de5(-b92Var3.B0.id);
                                    de5Var.c = b92Var3.Q0;
                                    de5Var.p0 = b92Var3;
                                    b92Var3.presentFragment(de5Var);
                                    break;
                                case 23:
                                    Bundle bundle4 = new Bundle();
                                    bundle4.putLong("chat_id", b92Var3.A0);
                                    bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(b92Var3.N0 || b92Var3.B0.gigagroup) || lc2.Y(b92Var3.B0)) ? 3 : 0);
                                    nf2 nf2Var3 = new nf2(bundle4);
                                    nf2Var3.J0(b92Var3.C0);
                                    b92Var3.presentFragment(nf2Var3);
                                    break;
                                case 24:
                                    ul6 ul6Var = new ul6(b92Var3.A0, 0, 0L);
                                    nlb nlbVar7 = b92Var3.C0;
                                    ul6Var.u0(nlbVar7, nlbVar7.exported_invite);
                                    b92Var3.presentFragment(ul6Var);
                                    break;
                                default:
                                    if (!lc2.V(b92Var3.B0)) {
                                        Bundle bundle5 = new Bundle();
                                        bundle5.putLong("chat_id", b92Var3.A0);
                                        vc2 vc2Var = new vc2(bundle5);
                                        nlb nlbVar8 = b92Var3.C0;
                                        vc2Var.b = nlbVar8;
                                        if (nlbVar8 != null) {
                                            if (vc2Var.a == null) {
                                                vc2Var.a = vc2Var.getMessagesController().O0(Long.valueOf(vc2Var.c));
                                            }
                                            vc2Var.d = new ArrayList();
                                            fob fobVar = nlbVar8.available_reactions;
                                            if (fobVar instanceof gob) {
                                                vc2Var.w = (byte) 0;
                                            } else if (fobVar instanceof hob) {
                                                vc2Var.w = (byte) 2;
                                            } else if (fobVar instanceof iob) {
                                                iob iobVar = (iob) fobVar;
                                                while (r9 < iobVar.reactions.size()) {
                                                    if (iobVar.reactions.get(r9) instanceof eqc) {
                                                        vc2Var.d.add(((eqc) iobVar.reactions.get(r9)).emoticon);
                                                    }
                                                    r9++;
                                                }
                                                vc2Var.w = (byte) 1;
                                            }
                                        }
                                        b92Var3.presentFragment(vc2Var);
                                        break;
                                    } else {
                                        b92Var3.presentFragment(new m82(b92Var3.A0, b92Var3.C0));
                                        break;
                                    }
                            }
                        }
                    });
                    if (lc2.y(28, b92Var.B0)) {
                        z3 = false;
                    } else {
                        wre wreVar19 = new wre(context2);
                        b92Var.j0 = wreVar19;
                        z3 = false;
                        fwe.Q(wreVar19, eve.L0(false), bweVar, fwe.M(i11));
                        wre wreVar20 = b92Var.j0;
                        final boolean z9 = false ? 1 : 0;
                        wreVar20.setOnClickListener(new View.OnClickListener(b92Var) { // from class: n82
                            public final /* synthetic */ b92 b;

                            {
                                this.b = b92Var;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                byte b32 = z9;
                                vo5 vo5Var = null;
                                byte b42 = 4;
                                b92 b92Var3 = this.b;
                                switch (b32) {
                                    case 0:
                                        Bundle h = s98.h(9, "chatMode");
                                        h.putLong("chat_id", b92Var3.A0);
                                        h.putLong("welcome_messages_chat_id", b92Var3.A0);
                                        b92Var3.presentFragment(new ku1(h));
                                        break;
                                    case 1:
                                        x82 x82Var = b92Var3.V0;
                                        long j32 = b92Var3.G0;
                                        if (!b92Var3.s.g()) {
                                            w8d b22 = j32 == 0 ? null : b92Var3.getMessagesController().b2(Long.valueOf(j32));
                                            if (b22 == null) {
                                                jlb O0 = b92Var3.getMessagesController().O0(Long.valueOf(b92Var3.A0));
                                                cob cobVar = O0.photo;
                                                if (cobVar != null && cobVar.photo_big != null) {
                                                    PhotoViewer.s0().U1(null, b92Var3, null);
                                                    cob cobVar2 = O0.photo;
                                                    int i92 = cobVar2.dc_id;
                                                    if (i92 != 0) {
                                                        cobVar2.photo_big.dc_id = i92;
                                                    }
                                                    nlb nlbVar42 = b92Var3.C0;
                                                    if (nlbVar42 != null) {
                                                        TLRPC.Photo photo = nlbVar42.chat_photo;
                                                        if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                            vo5Var = vo5.i(b92Var3.C0.chat_photo.video_sizes.get(0), b92Var3.C0.chat_photo);
                                                        }
                                                    }
                                                    PhotoViewer.s0().n1(null, O0.photo.photo_big, null, vo5Var, null, null, null, 0, x82Var, null, 0L, 0L, 0L, true, null, null);
                                                    break;
                                                }
                                            } else {
                                                u9d u9dVar = b22.photo;
                                                if (u9dVar != null && u9dVar.photo_big != null) {
                                                    PhotoViewer.s0().U1(null, b92Var3, null);
                                                    u9d u9dVar2 = b22.photo;
                                                    int i102 = u9dVar2.dc_id;
                                                    if (i102 != 0) {
                                                        u9dVar2.photo_big.dc_id = i102;
                                                    }
                                                    PhotoViewer.s0().n1(null, b22.photo.photo_big, null, null, null, null, null, 0, x82Var, null, 0L, 0L, 0L, true, null, null);
                                                    break;
                                                }
                                            }
                                        }
                                        break;
                                    case 2:
                                        Bundle bundle = new Bundle();
                                        bundle.putLong("chat_id", b92Var3.A0);
                                        bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                        nf2 nf2Var = new nf2(bundle);
                                        nf2Var.J0(b92Var3.C0);
                                        b92Var3.presentFragment(nf2Var);
                                        break;
                                    case 3:
                                        Bundle bundle2 = new Bundle();
                                        bundle2.putLong("chat_id", b92Var3.A0);
                                        bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                        nf2 nf2Var2 = new nf2(bundle2);
                                        nf2Var2.J0(b92Var3.C0);
                                        b92Var3.presentFragment(nf2Var2);
                                        break;
                                    case 4:
                                        b92Var3.presentFragment(new sv0(b92Var3.A0));
                                        break;
                                    case 5:
                                        b92Var3.presentFragment(new gh1(-b92Var3.A0));
                                        break;
                                    case 6:
                                        b92Var3.presentFragment(new pg1(b92Var3.B0));
                                        break;
                                    case 7:
                                        b92Var3.presentFragment(tza.k0(false, b92Var3.B0));
                                        break;
                                    case 8:
                                        Bundle bundle3 = new Bundle();
                                        bundle3.putLong("bot_id", b92Var3.G0);
                                        b92Var3.presentFragment(new sf1(bundle3));
                                        break;
                                    case 9:
                                        b92Var3.presentFragment(new fc(b92Var3.G0));
                                        break;
                                    case 10:
                                        i4h.u(view.getContext(), "https://t.me/BotFather?start=" + b92.k0(b92Var3.H0) + "-intro");
                                        break;
                                    case 11:
                                        i4h.u(view.getContext(), "https://t.me/BotFather?start=" + b92.k0(b92Var3.H0) + "-commands");
                                        break;
                                    case 12:
                                        b92Var3.v0();
                                        break;
                                    case 13:
                                        i4h.u(view.getContext(), "https://t.me/BotFather?start=" + b92.k0(b92Var3.H0));
                                        break;
                                    case 14:
                                        b92Var3.p0();
                                        break;
                                    case 15:
                                        b92 b92Var4 = this.b;
                                        sk.r(b92Var4, false, b92Var4.B0, null, false, true, true, false, new t82(b92Var4, (byte) 5));
                                        break;
                                    case 16:
                                        if (pm.L1(b92Var3)) {
                                            qe6 qe6Var = new qe6(4);
                                            qe6Var.p0 = -b92Var3.A0;
                                            nlb nlbVar5 = b92Var3.C0;
                                            if (nlbVar5 != null) {
                                                ykb ykbVar = nlbVar5.location;
                                                if (ykbVar instanceof zkb) {
                                                    qe6Var.L0 = (zkb) ykbVar;
                                                }
                                            }
                                            qe6Var.P0 = new t82(b92Var3, (byte) 7);
                                            b92Var3.presentFragment(qe6Var);
                                            break;
                                        }
                                        break;
                                    case 17:
                                        long j42 = b92Var3.A0;
                                        wre wreVar72 = b92Var3.L;
                                        m92 m92Var = new m92(j42, wreVar72 != null && wreVar72.getVisibility() == 0);
                                        nlb nlbVar6 = b92Var3.C0;
                                        m92Var.c0 = nlbVar6;
                                        if (nlbVar6 != null) {
                                            cvb cvbVar = nlbVar6.exported_invite;
                                            if (cvbVar != null) {
                                                m92Var.p0 = cvbVar;
                                            } else {
                                                m92Var.j0(false);
                                            }
                                        }
                                        b92Var3.presentFragment(m92Var);
                                        break;
                                    case 18:
                                        m92 m92Var2 = new m92(b92Var3.A0, false);
                                        m92Var2.u0 = true;
                                        b92Var3.presentFragment(m92Var2);
                                        break;
                                    case 19:
                                        long j5 = b92Var3.A0;
                                        ba2 ba2Var = new ba2(null);
                                        ba2Var.w = new ArrayList();
                                        ba2Var.S = false;
                                        ba2Var.T = false;
                                        ba2Var.I = j5;
                                        jlb O02 = ba2Var.getMessagesController().O0(Long.valueOf(j5));
                                        ba2Var.f = O02;
                                        ba2Var.s = lc2.T(O02) && !ba2Var.f.megagroup;
                                        ba2Var.h = b92Var3.C0;
                                        b92Var3.presentFragment(ba2Var);
                                        break;
                                    case 20:
                                        ql8 ql8Var = new ql8(b92Var3.A0);
                                        ql8Var.s = new t82(b92Var3, b42);
                                        b92Var3.presentFragment(ql8Var);
                                        break;
                                    case 21:
                                        b92Var3.l0();
                                        break;
                                    case 22:
                                        de5 de5Var = new de5(-b92Var3.B0.id);
                                        de5Var.c = b92Var3.Q0;
                                        de5Var.p0 = b92Var3;
                                        b92Var3.presentFragment(de5Var);
                                        break;
                                    case 23:
                                        Bundle bundle4 = new Bundle();
                                        bundle4.putLong("chat_id", b92Var3.A0);
                                        bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(b92Var3.N0 || b92Var3.B0.gigagroup) || lc2.Y(b92Var3.B0)) ? 3 : 0);
                                        nf2 nf2Var3 = new nf2(bundle4);
                                        nf2Var3.J0(b92Var3.C0);
                                        b92Var3.presentFragment(nf2Var3);
                                        break;
                                    case 24:
                                        ul6 ul6Var = new ul6(b92Var3.A0, 0, 0L);
                                        nlb nlbVar7 = b92Var3.C0;
                                        ul6Var.u0(nlbVar7, nlbVar7.exported_invite);
                                        b92Var3.presentFragment(ul6Var);
                                        break;
                                    default:
                                        if (!lc2.V(b92Var3.B0)) {
                                            Bundle bundle5 = new Bundle();
                                            bundle5.putLong("chat_id", b92Var3.A0);
                                            vc2 vc2Var = new vc2(bundle5);
                                            nlb nlbVar8 = b92Var3.C0;
                                            vc2Var.b = nlbVar8;
                                            if (nlbVar8 != null) {
                                                if (vc2Var.a == null) {
                                                    vc2Var.a = vc2Var.getMessagesController().O0(Long.valueOf(vc2Var.c));
                                                }
                                                vc2Var.d = new ArrayList();
                                                fob fobVar = nlbVar8.available_reactions;
                                                if (fobVar instanceof gob) {
                                                    vc2Var.w = (byte) 0;
                                                } else if (fobVar instanceof hob) {
                                                    vc2Var.w = (byte) 2;
                                                } else if (fobVar instanceof iob) {
                                                    iob iobVar = (iob) fobVar;
                                                    while (r9 < iobVar.reactions.size()) {
                                                        if (iobVar.reactions.get(r9) instanceof eqc) {
                                                            vc2Var.d.add(((eqc) iobVar.reactions.get(r9)).emoticon);
                                                        }
                                                        r9++;
                                                    }
                                                    vc2Var.w = (byte) 1;
                                                }
                                            }
                                            b92Var3.presentFragment(vc2Var);
                                            break;
                                        } else {
                                            b92Var3.presentFragment(new m82(b92Var3.A0, b92Var3.C0));
                                            break;
                                        }
                                }
                            }
                        });
                        b92Var.j0();
                    }
                    wre wreVar21 = new wre(context2);
                    b92Var.b0 = wreVar21;
                    fwe.Q(wreVar21, eve.L0(z3), bweVar, fwe.M(i11));
                    final byte b16 = 2;
                    b92Var.b0.setOnClickListener(new View.OnClickListener(b92Var) { // from class: n82
                        public final /* synthetic */ b92 b;

                        {
                            this.b = b92Var;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b32 = b16;
                            vo5 vo5Var = null;
                            byte b42 = 4;
                            b92 b92Var3 = this.b;
                            switch (b32) {
                                case 0:
                                    Bundle h = s98.h(9, "chatMode");
                                    h.putLong("chat_id", b92Var3.A0);
                                    h.putLong("welcome_messages_chat_id", b92Var3.A0);
                                    b92Var3.presentFragment(new ku1(h));
                                    break;
                                case 1:
                                    x82 x82Var = b92Var3.V0;
                                    long j32 = b92Var3.G0;
                                    if (!b92Var3.s.g()) {
                                        w8d b22 = j32 == 0 ? null : b92Var3.getMessagesController().b2(Long.valueOf(j32));
                                        if (b22 == null) {
                                            jlb O0 = b92Var3.getMessagesController().O0(Long.valueOf(b92Var3.A0));
                                            cob cobVar = O0.photo;
                                            if (cobVar != null && cobVar.photo_big != null) {
                                                PhotoViewer.s0().U1(null, b92Var3, null);
                                                cob cobVar2 = O0.photo;
                                                int i92 = cobVar2.dc_id;
                                                if (i92 != 0) {
                                                    cobVar2.photo_big.dc_id = i92;
                                                }
                                                nlb nlbVar42 = b92Var3.C0;
                                                if (nlbVar42 != null) {
                                                    TLRPC.Photo photo = nlbVar42.chat_photo;
                                                    if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                        vo5Var = vo5.i(b92Var3.C0.chat_photo.video_sizes.get(0), b92Var3.C0.chat_photo);
                                                    }
                                                }
                                                PhotoViewer.s0().n1(null, O0.photo.photo_big, null, vo5Var, null, null, null, 0, x82Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        } else {
                                            u9d u9dVar = b22.photo;
                                            if (u9dVar != null && u9dVar.photo_big != null) {
                                                PhotoViewer.s0().U1(null, b92Var3, null);
                                                u9d u9dVar2 = b22.photo;
                                                int i102 = u9dVar2.dc_id;
                                                if (i102 != 0) {
                                                    u9dVar2.photo_big.dc_id = i102;
                                                }
                                                PhotoViewer.s0().n1(null, b22.photo.photo_big, null, null, null, null, null, 0, x82Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        }
                                    }
                                    break;
                                case 2:
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("chat_id", b92Var3.A0);
                                    bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                    nf2 nf2Var = new nf2(bundle);
                                    nf2Var.J0(b92Var3.C0);
                                    b92Var3.presentFragment(nf2Var);
                                    break;
                                case 3:
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putLong("chat_id", b92Var3.A0);
                                    bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                    nf2 nf2Var2 = new nf2(bundle2);
                                    nf2Var2.J0(b92Var3.C0);
                                    b92Var3.presentFragment(nf2Var2);
                                    break;
                                case 4:
                                    b92Var3.presentFragment(new sv0(b92Var3.A0));
                                    break;
                                case 5:
                                    b92Var3.presentFragment(new gh1(-b92Var3.A0));
                                    break;
                                case 6:
                                    b92Var3.presentFragment(new pg1(b92Var3.B0));
                                    break;
                                case 7:
                                    b92Var3.presentFragment(tza.k0(false, b92Var3.B0));
                                    break;
                                case 8:
                                    Bundle bundle3 = new Bundle();
                                    bundle3.putLong("bot_id", b92Var3.G0);
                                    b92Var3.presentFragment(new sf1(bundle3));
                                    break;
                                case 9:
                                    b92Var3.presentFragment(new fc(b92Var3.G0));
                                    break;
                                case 10:
                                    i4h.u(view.getContext(), "https://t.me/BotFather?start=" + b92.k0(b92Var3.H0) + "-intro");
                                    break;
                                case 11:
                                    i4h.u(view.getContext(), "https://t.me/BotFather?start=" + b92.k0(b92Var3.H0) + "-commands");
                                    break;
                                case 12:
                                    b92Var3.v0();
                                    break;
                                case 13:
                                    i4h.u(view.getContext(), "https://t.me/BotFather?start=" + b92.k0(b92Var3.H0));
                                    break;
                                case 14:
                                    b92Var3.p0();
                                    break;
                                case 15:
                                    b92 b92Var4 = this.b;
                                    sk.r(b92Var4, false, b92Var4.B0, null, false, true, true, false, new t82(b92Var4, (byte) 5));
                                    break;
                                case 16:
                                    if (pm.L1(b92Var3)) {
                                        qe6 qe6Var = new qe6(4);
                                        qe6Var.p0 = -b92Var3.A0;
                                        nlb nlbVar5 = b92Var3.C0;
                                        if (nlbVar5 != null) {
                                            ykb ykbVar = nlbVar5.location;
                                            if (ykbVar instanceof zkb) {
                                                qe6Var.L0 = (zkb) ykbVar;
                                            }
                                        }
                                        qe6Var.P0 = new t82(b92Var3, (byte) 7);
                                        b92Var3.presentFragment(qe6Var);
                                        break;
                                    }
                                    break;
                                case 17:
                                    long j42 = b92Var3.A0;
                                    wre wreVar72 = b92Var3.L;
                                    m92 m92Var = new m92(j42, wreVar72 != null && wreVar72.getVisibility() == 0);
                                    nlb nlbVar6 = b92Var3.C0;
                                    m92Var.c0 = nlbVar6;
                                    if (nlbVar6 != null) {
                                        cvb cvbVar = nlbVar6.exported_invite;
                                        if (cvbVar != null) {
                                            m92Var.p0 = cvbVar;
                                        } else {
                                            m92Var.j0(false);
                                        }
                                    }
                                    b92Var3.presentFragment(m92Var);
                                    break;
                                case 18:
                                    m92 m92Var2 = new m92(b92Var3.A0, false);
                                    m92Var2.u0 = true;
                                    b92Var3.presentFragment(m92Var2);
                                    break;
                                case 19:
                                    long j5 = b92Var3.A0;
                                    ba2 ba2Var = new ba2(null);
                                    ba2Var.w = new ArrayList();
                                    ba2Var.S = false;
                                    ba2Var.T = false;
                                    ba2Var.I = j5;
                                    jlb O02 = ba2Var.getMessagesController().O0(Long.valueOf(j5));
                                    ba2Var.f = O02;
                                    ba2Var.s = lc2.T(O02) && !ba2Var.f.megagroup;
                                    ba2Var.h = b92Var3.C0;
                                    b92Var3.presentFragment(ba2Var);
                                    break;
                                case 20:
                                    ql8 ql8Var = new ql8(b92Var3.A0);
                                    ql8Var.s = new t82(b92Var3, b42);
                                    b92Var3.presentFragment(ql8Var);
                                    break;
                                case 21:
                                    b92Var3.l0();
                                    break;
                                case 22:
                                    de5 de5Var = new de5(-b92Var3.B0.id);
                                    de5Var.c = b92Var3.Q0;
                                    de5Var.p0 = b92Var3;
                                    b92Var3.presentFragment(de5Var);
                                    break;
                                case 23:
                                    Bundle bundle4 = new Bundle();
                                    bundle4.putLong("chat_id", b92Var3.A0);
                                    bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(b92Var3.N0 || b92Var3.B0.gigagroup) || lc2.Y(b92Var3.B0)) ? 3 : 0);
                                    nf2 nf2Var3 = new nf2(bundle4);
                                    nf2Var3.J0(b92Var3.C0);
                                    b92Var3.presentFragment(nf2Var3);
                                    break;
                                case 24:
                                    ul6 ul6Var = new ul6(b92Var3.A0, 0, 0L);
                                    nlb nlbVar7 = b92Var3.C0;
                                    ul6Var.u0(nlbVar7, nlbVar7.exported_invite);
                                    b92Var3.presentFragment(ul6Var);
                                    break;
                                default:
                                    if (!lc2.V(b92Var3.B0)) {
                                        Bundle bundle5 = new Bundle();
                                        bundle5.putLong("chat_id", b92Var3.A0);
                                        vc2 vc2Var = new vc2(bundle5);
                                        nlb nlbVar8 = b92Var3.C0;
                                        vc2Var.b = nlbVar8;
                                        if (nlbVar8 != null) {
                                            if (vc2Var.a == null) {
                                                vc2Var.a = vc2Var.getMessagesController().O0(Long.valueOf(vc2Var.c));
                                            }
                                            vc2Var.d = new ArrayList();
                                            fob fobVar = nlbVar8.available_reactions;
                                            if (fobVar instanceof gob) {
                                                vc2Var.w = (byte) 0;
                                            } else if (fobVar instanceof hob) {
                                                vc2Var.w = (byte) 2;
                                            } else if (fobVar instanceof iob) {
                                                iob iobVar = (iob) fobVar;
                                                while (r9 < iobVar.reactions.size()) {
                                                    if (iobVar.reactions.get(r9) instanceof eqc) {
                                                        vc2Var.d.add(((eqc) iobVar.reactions.get(r9)).emoticon);
                                                    }
                                                    r9++;
                                                }
                                                vc2Var.w = (byte) 1;
                                            }
                                        }
                                        b92Var3.presentFragment(vc2Var);
                                        break;
                                    } else {
                                        b92Var3.presentFragment(new m82(b92Var3.A0, b92Var3.C0));
                                        break;
                                    }
                            }
                        }
                    });
                    wre wreVar22 = new wre(context2);
                    b92Var.Y = wreVar22;
                    fwe.Q(wreVar22, eve.L0(z3), bweVar, fwe.M(i11));
                    final byte b17 = 3;
                    b92Var.Y.setOnClickListener(new View.OnClickListener(b92Var) { // from class: n82
                        public final /* synthetic */ b92 b;

                        {
                            this.b = b92Var;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b32 = b17;
                            vo5 vo5Var = null;
                            byte b42 = 4;
                            b92 b92Var3 = this.b;
                            switch (b32) {
                                case 0:
                                    Bundle h = s98.h(9, "chatMode");
                                    h.putLong("chat_id", b92Var3.A0);
                                    h.putLong("welcome_messages_chat_id", b92Var3.A0);
                                    b92Var3.presentFragment(new ku1(h));
                                    break;
                                case 1:
                                    x82 x82Var = b92Var3.V0;
                                    long j32 = b92Var3.G0;
                                    if (!b92Var3.s.g()) {
                                        w8d b22 = j32 == 0 ? null : b92Var3.getMessagesController().b2(Long.valueOf(j32));
                                        if (b22 == null) {
                                            jlb O0 = b92Var3.getMessagesController().O0(Long.valueOf(b92Var3.A0));
                                            cob cobVar = O0.photo;
                                            if (cobVar != null && cobVar.photo_big != null) {
                                                PhotoViewer.s0().U1(null, b92Var3, null);
                                                cob cobVar2 = O0.photo;
                                                int i92 = cobVar2.dc_id;
                                                if (i92 != 0) {
                                                    cobVar2.photo_big.dc_id = i92;
                                                }
                                                nlb nlbVar42 = b92Var3.C0;
                                                if (nlbVar42 != null) {
                                                    TLRPC.Photo photo = nlbVar42.chat_photo;
                                                    if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                        vo5Var = vo5.i(b92Var3.C0.chat_photo.video_sizes.get(0), b92Var3.C0.chat_photo);
                                                    }
                                                }
                                                PhotoViewer.s0().n1(null, O0.photo.photo_big, null, vo5Var, null, null, null, 0, x82Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        } else {
                                            u9d u9dVar = b22.photo;
                                            if (u9dVar != null && u9dVar.photo_big != null) {
                                                PhotoViewer.s0().U1(null, b92Var3, null);
                                                u9d u9dVar2 = b22.photo;
                                                int i102 = u9dVar2.dc_id;
                                                if (i102 != 0) {
                                                    u9dVar2.photo_big.dc_id = i102;
                                                }
                                                PhotoViewer.s0().n1(null, b22.photo.photo_big, null, null, null, null, null, 0, x82Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        }
                                    }
                                    break;
                                case 2:
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("chat_id", b92Var3.A0);
                                    bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                    nf2 nf2Var = new nf2(bundle);
                                    nf2Var.J0(b92Var3.C0);
                                    b92Var3.presentFragment(nf2Var);
                                    break;
                                case 3:
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putLong("chat_id", b92Var3.A0);
                                    bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                    nf2 nf2Var2 = new nf2(bundle2);
                                    nf2Var2.J0(b92Var3.C0);
                                    b92Var3.presentFragment(nf2Var2);
                                    break;
                                case 4:
                                    b92Var3.presentFragment(new sv0(b92Var3.A0));
                                    break;
                                case 5:
                                    b92Var3.presentFragment(new gh1(-b92Var3.A0));
                                    break;
                                case 6:
                                    b92Var3.presentFragment(new pg1(b92Var3.B0));
                                    break;
                                case 7:
                                    b92Var3.presentFragment(tza.k0(false, b92Var3.B0));
                                    break;
                                case 8:
                                    Bundle bundle3 = new Bundle();
                                    bundle3.putLong("bot_id", b92Var3.G0);
                                    b92Var3.presentFragment(new sf1(bundle3));
                                    break;
                                case 9:
                                    b92Var3.presentFragment(new fc(b92Var3.G0));
                                    break;
                                case 10:
                                    i4h.u(view.getContext(), "https://t.me/BotFather?start=" + b92.k0(b92Var3.H0) + "-intro");
                                    break;
                                case 11:
                                    i4h.u(view.getContext(), "https://t.me/BotFather?start=" + b92.k0(b92Var3.H0) + "-commands");
                                    break;
                                case 12:
                                    b92Var3.v0();
                                    break;
                                case 13:
                                    i4h.u(view.getContext(), "https://t.me/BotFather?start=" + b92.k0(b92Var3.H0));
                                    break;
                                case 14:
                                    b92Var3.p0();
                                    break;
                                case 15:
                                    b92 b92Var4 = this.b;
                                    sk.r(b92Var4, false, b92Var4.B0, null, false, true, true, false, new t82(b92Var4, (byte) 5));
                                    break;
                                case 16:
                                    if (pm.L1(b92Var3)) {
                                        qe6 qe6Var = new qe6(4);
                                        qe6Var.p0 = -b92Var3.A0;
                                        nlb nlbVar5 = b92Var3.C0;
                                        if (nlbVar5 != null) {
                                            ykb ykbVar = nlbVar5.location;
                                            if (ykbVar instanceof zkb) {
                                                qe6Var.L0 = (zkb) ykbVar;
                                            }
                                        }
                                        qe6Var.P0 = new t82(b92Var3, (byte) 7);
                                        b92Var3.presentFragment(qe6Var);
                                        break;
                                    }
                                    break;
                                case 17:
                                    long j42 = b92Var3.A0;
                                    wre wreVar72 = b92Var3.L;
                                    m92 m92Var = new m92(j42, wreVar72 != null && wreVar72.getVisibility() == 0);
                                    nlb nlbVar6 = b92Var3.C0;
                                    m92Var.c0 = nlbVar6;
                                    if (nlbVar6 != null) {
                                        cvb cvbVar = nlbVar6.exported_invite;
                                        if (cvbVar != null) {
                                            m92Var.p0 = cvbVar;
                                        } else {
                                            m92Var.j0(false);
                                        }
                                    }
                                    b92Var3.presentFragment(m92Var);
                                    break;
                                case 18:
                                    m92 m92Var2 = new m92(b92Var3.A0, false);
                                    m92Var2.u0 = true;
                                    b92Var3.presentFragment(m92Var2);
                                    break;
                                case 19:
                                    long j5 = b92Var3.A0;
                                    ba2 ba2Var = new ba2(null);
                                    ba2Var.w = new ArrayList();
                                    ba2Var.S = false;
                                    ba2Var.T = false;
                                    ba2Var.I = j5;
                                    jlb O02 = ba2Var.getMessagesController().O0(Long.valueOf(j5));
                                    ba2Var.f = O02;
                                    ba2Var.s = lc2.T(O02) && !ba2Var.f.megagroup;
                                    ba2Var.h = b92Var3.C0;
                                    b92Var3.presentFragment(ba2Var);
                                    break;
                                case 20:
                                    ql8 ql8Var = new ql8(b92Var3.A0);
                                    ql8Var.s = new t82(b92Var3, b42);
                                    b92Var3.presentFragment(ql8Var);
                                    break;
                                case 21:
                                    b92Var3.l0();
                                    break;
                                case 22:
                                    de5 de5Var = new de5(-b92Var3.B0.id);
                                    de5Var.c = b92Var3.Q0;
                                    de5Var.p0 = b92Var3;
                                    b92Var3.presentFragment(de5Var);
                                    break;
                                case 23:
                                    Bundle bundle4 = new Bundle();
                                    bundle4.putLong("chat_id", b92Var3.A0);
                                    bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(b92Var3.N0 || b92Var3.B0.gigagroup) || lc2.Y(b92Var3.B0)) ? 3 : 0);
                                    nf2 nf2Var3 = new nf2(bundle4);
                                    nf2Var3.J0(b92Var3.C0);
                                    b92Var3.presentFragment(nf2Var3);
                                    break;
                                case 24:
                                    ul6 ul6Var = new ul6(b92Var3.A0, 0, 0L);
                                    nlb nlbVar7 = b92Var3.C0;
                                    ul6Var.u0(nlbVar7, nlbVar7.exported_invite);
                                    b92Var3.presentFragment(ul6Var);
                                    break;
                                default:
                                    if (!lc2.V(b92Var3.B0)) {
                                        Bundle bundle5 = new Bundle();
                                        bundle5.putLong("chat_id", b92Var3.A0);
                                        vc2 vc2Var = new vc2(bundle5);
                                        nlb nlbVar8 = b92Var3.C0;
                                        vc2Var.b = nlbVar8;
                                        if (nlbVar8 != null) {
                                            if (vc2Var.a == null) {
                                                vc2Var.a = vc2Var.getMessagesController().O0(Long.valueOf(vc2Var.c));
                                            }
                                            vc2Var.d = new ArrayList();
                                            fob fobVar = nlbVar8.available_reactions;
                                            if (fobVar instanceof gob) {
                                                vc2Var.w = (byte) 0;
                                            } else if (fobVar instanceof hob) {
                                                vc2Var.w = (byte) 2;
                                            } else if (fobVar instanceof iob) {
                                                iob iobVar = (iob) fobVar;
                                                while (r9 < iobVar.reactions.size()) {
                                                    if (iobVar.reactions.get(r9) instanceof eqc) {
                                                        vc2Var.d.add(((eqc) iobVar.reactions.get(r9)).emoticon);
                                                    }
                                                    r9++;
                                                }
                                                vc2Var.w = (byte) 1;
                                            }
                                        }
                                        b92Var3.presentFragment(vc2Var);
                                        break;
                                    } else {
                                        b92Var3.presentFragment(new m82(b92Var3.A0, b92Var3.C0));
                                        break;
                                    }
                            }
                        }
                    });
                    if (!lc2.V(b92Var.B0)) {
                        wre wreVar23 = new wre(context2);
                        b92Var.Z = wreVar23;
                        fwe.Q(wreVar23, eve.L0(false), bweVar, fwe.M(i11));
                        final byte b18 = 4;
                        b92Var.Z.setOnClickListener(new View.OnClickListener(b92Var) { // from class: n82
                            public final /* synthetic */ b92 b;

                            {
                                this.b = b92Var;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                byte b32 = b18;
                                vo5 vo5Var = null;
                                byte b42 = 4;
                                b92 b92Var3 = this.b;
                                switch (b32) {
                                    case 0:
                                        Bundle h = s98.h(9, "chatMode");
                                        h.putLong("chat_id", b92Var3.A0);
                                        h.putLong("welcome_messages_chat_id", b92Var3.A0);
                                        b92Var3.presentFragment(new ku1(h));
                                        break;
                                    case 1:
                                        x82 x82Var = b92Var3.V0;
                                        long j32 = b92Var3.G0;
                                        if (!b92Var3.s.g()) {
                                            w8d b22 = j32 == 0 ? null : b92Var3.getMessagesController().b2(Long.valueOf(j32));
                                            if (b22 == null) {
                                                jlb O0 = b92Var3.getMessagesController().O0(Long.valueOf(b92Var3.A0));
                                                cob cobVar = O0.photo;
                                                if (cobVar != null && cobVar.photo_big != null) {
                                                    PhotoViewer.s0().U1(null, b92Var3, null);
                                                    cob cobVar2 = O0.photo;
                                                    int i92 = cobVar2.dc_id;
                                                    if (i92 != 0) {
                                                        cobVar2.photo_big.dc_id = i92;
                                                    }
                                                    nlb nlbVar42 = b92Var3.C0;
                                                    if (nlbVar42 != null) {
                                                        TLRPC.Photo photo = nlbVar42.chat_photo;
                                                        if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                            vo5Var = vo5.i(b92Var3.C0.chat_photo.video_sizes.get(0), b92Var3.C0.chat_photo);
                                                        }
                                                    }
                                                    PhotoViewer.s0().n1(null, O0.photo.photo_big, null, vo5Var, null, null, null, 0, x82Var, null, 0L, 0L, 0L, true, null, null);
                                                    break;
                                                }
                                            } else {
                                                u9d u9dVar = b22.photo;
                                                if (u9dVar != null && u9dVar.photo_big != null) {
                                                    PhotoViewer.s0().U1(null, b92Var3, null);
                                                    u9d u9dVar2 = b22.photo;
                                                    int i102 = u9dVar2.dc_id;
                                                    if (i102 != 0) {
                                                        u9dVar2.photo_big.dc_id = i102;
                                                    }
                                                    PhotoViewer.s0().n1(null, b22.photo.photo_big, null, null, null, null, null, 0, x82Var, null, 0L, 0L, 0L, true, null, null);
                                                    break;
                                                }
                                            }
                                        }
                                        break;
                                    case 2:
                                        Bundle bundle = new Bundle();
                                        bundle.putLong("chat_id", b92Var3.A0);
                                        bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                        nf2 nf2Var = new nf2(bundle);
                                        nf2Var.J0(b92Var3.C0);
                                        b92Var3.presentFragment(nf2Var);
                                        break;
                                    case 3:
                                        Bundle bundle2 = new Bundle();
                                        bundle2.putLong("chat_id", b92Var3.A0);
                                        bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                        nf2 nf2Var2 = new nf2(bundle2);
                                        nf2Var2.J0(b92Var3.C0);
                                        b92Var3.presentFragment(nf2Var2);
                                        break;
                                    case 4:
                                        b92Var3.presentFragment(new sv0(b92Var3.A0));
                                        break;
                                    case 5:
                                        b92Var3.presentFragment(new gh1(-b92Var3.A0));
                                        break;
                                    case 6:
                                        b92Var3.presentFragment(new pg1(b92Var3.B0));
                                        break;
                                    case 7:
                                        b92Var3.presentFragment(tza.k0(false, b92Var3.B0));
                                        break;
                                    case 8:
                                        Bundle bundle3 = new Bundle();
                                        bundle3.putLong("bot_id", b92Var3.G0);
                                        b92Var3.presentFragment(new sf1(bundle3));
                                        break;
                                    case 9:
                                        b92Var3.presentFragment(new fc(b92Var3.G0));
                                        break;
                                    case 10:
                                        i4h.u(view.getContext(), "https://t.me/BotFather?start=" + b92.k0(b92Var3.H0) + "-intro");
                                        break;
                                    case 11:
                                        i4h.u(view.getContext(), "https://t.me/BotFather?start=" + b92.k0(b92Var3.H0) + "-commands");
                                        break;
                                    case 12:
                                        b92Var3.v0();
                                        break;
                                    case 13:
                                        i4h.u(view.getContext(), "https://t.me/BotFather?start=" + b92.k0(b92Var3.H0));
                                        break;
                                    case 14:
                                        b92Var3.p0();
                                        break;
                                    case 15:
                                        b92 b92Var4 = this.b;
                                        sk.r(b92Var4, false, b92Var4.B0, null, false, true, true, false, new t82(b92Var4, (byte) 5));
                                        break;
                                    case 16:
                                        if (pm.L1(b92Var3)) {
                                            qe6 qe6Var = new qe6(4);
                                            qe6Var.p0 = -b92Var3.A0;
                                            nlb nlbVar5 = b92Var3.C0;
                                            if (nlbVar5 != null) {
                                                ykb ykbVar = nlbVar5.location;
                                                if (ykbVar instanceof zkb) {
                                                    qe6Var.L0 = (zkb) ykbVar;
                                                }
                                            }
                                            qe6Var.P0 = new t82(b92Var3, (byte) 7);
                                            b92Var3.presentFragment(qe6Var);
                                            break;
                                        }
                                        break;
                                    case 17:
                                        long j42 = b92Var3.A0;
                                        wre wreVar72 = b92Var3.L;
                                        m92 m92Var = new m92(j42, wreVar72 != null && wreVar72.getVisibility() == 0);
                                        nlb nlbVar6 = b92Var3.C0;
                                        m92Var.c0 = nlbVar6;
                                        if (nlbVar6 != null) {
                                            cvb cvbVar = nlbVar6.exported_invite;
                                            if (cvbVar != null) {
                                                m92Var.p0 = cvbVar;
                                            } else {
                                                m92Var.j0(false);
                                            }
                                        }
                                        b92Var3.presentFragment(m92Var);
                                        break;
                                    case 18:
                                        m92 m92Var2 = new m92(b92Var3.A0, false);
                                        m92Var2.u0 = true;
                                        b92Var3.presentFragment(m92Var2);
                                        break;
                                    case 19:
                                        long j5 = b92Var3.A0;
                                        ba2 ba2Var = new ba2(null);
                                        ba2Var.w = new ArrayList();
                                        ba2Var.S = false;
                                        ba2Var.T = false;
                                        ba2Var.I = j5;
                                        jlb O02 = ba2Var.getMessagesController().O0(Long.valueOf(j5));
                                        ba2Var.f = O02;
                                        ba2Var.s = lc2.T(O02) && !ba2Var.f.megagroup;
                                        ba2Var.h = b92Var3.C0;
                                        b92Var3.presentFragment(ba2Var);
                                        break;
                                    case 20:
                                        ql8 ql8Var = new ql8(b92Var3.A0);
                                        ql8Var.s = new t82(b92Var3, b42);
                                        b92Var3.presentFragment(ql8Var);
                                        break;
                                    case 21:
                                        b92Var3.l0();
                                        break;
                                    case 22:
                                        de5 de5Var = new de5(-b92Var3.B0.id);
                                        de5Var.c = b92Var3.Q0;
                                        de5Var.p0 = b92Var3;
                                        b92Var3.presentFragment(de5Var);
                                        break;
                                    case 23:
                                        Bundle bundle4 = new Bundle();
                                        bundle4.putLong("chat_id", b92Var3.A0);
                                        bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(b92Var3.N0 || b92Var3.B0.gigagroup) || lc2.Y(b92Var3.B0)) ? 3 : 0);
                                        nf2 nf2Var3 = new nf2(bundle4);
                                        nf2Var3.J0(b92Var3.C0);
                                        b92Var3.presentFragment(nf2Var3);
                                        break;
                                    case 24:
                                        ul6 ul6Var = new ul6(b92Var3.A0, 0, 0L);
                                        nlb nlbVar7 = b92Var3.C0;
                                        ul6Var.u0(nlbVar7, nlbVar7.exported_invite);
                                        b92Var3.presentFragment(ul6Var);
                                        break;
                                    default:
                                        if (!lc2.V(b92Var3.B0)) {
                                            Bundle bundle5 = new Bundle();
                                            bundle5.putLong("chat_id", b92Var3.A0);
                                            vc2 vc2Var = new vc2(bundle5);
                                            nlb nlbVar8 = b92Var3.C0;
                                            vc2Var.b = nlbVar8;
                                            if (nlbVar8 != null) {
                                                if (vc2Var.a == null) {
                                                    vc2Var.a = vc2Var.getMessagesController().O0(Long.valueOf(vc2Var.c));
                                                }
                                                vc2Var.d = new ArrayList();
                                                fob fobVar = nlbVar8.available_reactions;
                                                if (fobVar instanceof gob) {
                                                    vc2Var.w = (byte) 0;
                                                } else if (fobVar instanceof hob) {
                                                    vc2Var.w = (byte) 2;
                                                } else if (fobVar instanceof iob) {
                                                    iob iobVar = (iob) fobVar;
                                                    while (r9 < iobVar.reactions.size()) {
                                                        if (iobVar.reactions.get(r9) instanceof eqc) {
                                                            vc2Var.d.add(((eqc) iobVar.reactions.get(r9)).emoticon);
                                                        }
                                                        r9++;
                                                    }
                                                    vc2Var.w = (byte) 1;
                                                }
                                            }
                                            b92Var3.presentFragment(vc2Var);
                                            break;
                                        } else {
                                            b92Var3.presentFragment(new m82(b92Var3.A0, b92Var3.C0));
                                            break;
                                        }
                                }
                            }
                        });
                    }
                    wre wreVar24 = new wre(context2);
                    b92Var.e0 = wreVar24;
                    wreVar24.o(R.drawable.menu_feature_premium, h0(md6.L0(2131752408)), false);
                    fwe.Q(b92Var.e0, eve.L0(false), bweVar, fwe.M(i11));
                    final byte b19 = 5;
                    b92Var.e0.setOnClickListener(new View.OnClickListener(b92Var) { // from class: n82
                        public final /* synthetic */ b92 b;

                        {
                            this.b = b92Var;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b32 = b19;
                            vo5 vo5Var = null;
                            byte b42 = 4;
                            b92 b92Var3 = this.b;
                            switch (b32) {
                                case 0:
                                    Bundle h = s98.h(9, "chatMode");
                                    h.putLong("chat_id", b92Var3.A0);
                                    h.putLong("welcome_messages_chat_id", b92Var3.A0);
                                    b92Var3.presentFragment(new ku1(h));
                                    break;
                                case 1:
                                    x82 x82Var = b92Var3.V0;
                                    long j32 = b92Var3.G0;
                                    if (!b92Var3.s.g()) {
                                        w8d b22 = j32 == 0 ? null : b92Var3.getMessagesController().b2(Long.valueOf(j32));
                                        if (b22 == null) {
                                            jlb O0 = b92Var3.getMessagesController().O0(Long.valueOf(b92Var3.A0));
                                            cob cobVar = O0.photo;
                                            if (cobVar != null && cobVar.photo_big != null) {
                                                PhotoViewer.s0().U1(null, b92Var3, null);
                                                cob cobVar2 = O0.photo;
                                                int i92 = cobVar2.dc_id;
                                                if (i92 != 0) {
                                                    cobVar2.photo_big.dc_id = i92;
                                                }
                                                nlb nlbVar42 = b92Var3.C0;
                                                if (nlbVar42 != null) {
                                                    TLRPC.Photo photo = nlbVar42.chat_photo;
                                                    if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                        vo5Var = vo5.i(b92Var3.C0.chat_photo.video_sizes.get(0), b92Var3.C0.chat_photo);
                                                    }
                                                }
                                                PhotoViewer.s0().n1(null, O0.photo.photo_big, null, vo5Var, null, null, null, 0, x82Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        } else {
                                            u9d u9dVar = b22.photo;
                                            if (u9dVar != null && u9dVar.photo_big != null) {
                                                PhotoViewer.s0().U1(null, b92Var3, null);
                                                u9d u9dVar2 = b22.photo;
                                                int i102 = u9dVar2.dc_id;
                                                if (i102 != 0) {
                                                    u9dVar2.photo_big.dc_id = i102;
                                                }
                                                PhotoViewer.s0().n1(null, b22.photo.photo_big, null, null, null, null, null, 0, x82Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        }
                                    }
                                    break;
                                case 2:
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("chat_id", b92Var3.A0);
                                    bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                    nf2 nf2Var = new nf2(bundle);
                                    nf2Var.J0(b92Var3.C0);
                                    b92Var3.presentFragment(nf2Var);
                                    break;
                                case 3:
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putLong("chat_id", b92Var3.A0);
                                    bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                    nf2 nf2Var2 = new nf2(bundle2);
                                    nf2Var2.J0(b92Var3.C0);
                                    b92Var3.presentFragment(nf2Var2);
                                    break;
                                case 4:
                                    b92Var3.presentFragment(new sv0(b92Var3.A0));
                                    break;
                                case 5:
                                    b92Var3.presentFragment(new gh1(-b92Var3.A0));
                                    break;
                                case 6:
                                    b92Var3.presentFragment(new pg1(b92Var3.B0));
                                    break;
                                case 7:
                                    b92Var3.presentFragment(tza.k0(false, b92Var3.B0));
                                    break;
                                case 8:
                                    Bundle bundle3 = new Bundle();
                                    bundle3.putLong("bot_id", b92Var3.G0);
                                    b92Var3.presentFragment(new sf1(bundle3));
                                    break;
                                case 9:
                                    b92Var3.presentFragment(new fc(b92Var3.G0));
                                    break;
                                case 10:
                                    i4h.u(view.getContext(), "https://t.me/BotFather?start=" + b92.k0(b92Var3.H0) + "-intro");
                                    break;
                                case 11:
                                    i4h.u(view.getContext(), "https://t.me/BotFather?start=" + b92.k0(b92Var3.H0) + "-commands");
                                    break;
                                case 12:
                                    b92Var3.v0();
                                    break;
                                case 13:
                                    i4h.u(view.getContext(), "https://t.me/BotFather?start=" + b92.k0(b92Var3.H0));
                                    break;
                                case 14:
                                    b92Var3.p0();
                                    break;
                                case 15:
                                    b92 b92Var4 = this.b;
                                    sk.r(b92Var4, false, b92Var4.B0, null, false, true, true, false, new t82(b92Var4, (byte) 5));
                                    break;
                                case 16:
                                    if (pm.L1(b92Var3)) {
                                        qe6 qe6Var = new qe6(4);
                                        qe6Var.p0 = -b92Var3.A0;
                                        nlb nlbVar5 = b92Var3.C0;
                                        if (nlbVar5 != null) {
                                            ykb ykbVar = nlbVar5.location;
                                            if (ykbVar instanceof zkb) {
                                                qe6Var.L0 = (zkb) ykbVar;
                                            }
                                        }
                                        qe6Var.P0 = new t82(b92Var3, (byte) 7);
                                        b92Var3.presentFragment(qe6Var);
                                        break;
                                    }
                                    break;
                                case 17:
                                    long j42 = b92Var3.A0;
                                    wre wreVar72 = b92Var3.L;
                                    m92 m92Var = new m92(j42, wreVar72 != null && wreVar72.getVisibility() == 0);
                                    nlb nlbVar6 = b92Var3.C0;
                                    m92Var.c0 = nlbVar6;
                                    if (nlbVar6 != null) {
                                        cvb cvbVar = nlbVar6.exported_invite;
                                        if (cvbVar != null) {
                                            m92Var.p0 = cvbVar;
                                        } else {
                                            m92Var.j0(false);
                                        }
                                    }
                                    b92Var3.presentFragment(m92Var);
                                    break;
                                case 18:
                                    m92 m92Var2 = new m92(b92Var3.A0, false);
                                    m92Var2.u0 = true;
                                    b92Var3.presentFragment(m92Var2);
                                    break;
                                case 19:
                                    long j5 = b92Var3.A0;
                                    ba2 ba2Var = new ba2(null);
                                    ba2Var.w = new ArrayList();
                                    ba2Var.S = false;
                                    ba2Var.T = false;
                                    ba2Var.I = j5;
                                    jlb O02 = ba2Var.getMessagesController().O0(Long.valueOf(j5));
                                    ba2Var.f = O02;
                                    ba2Var.s = lc2.T(O02) && !ba2Var.f.megagroup;
                                    ba2Var.h = b92Var3.C0;
                                    b92Var3.presentFragment(ba2Var);
                                    break;
                                case 20:
                                    ql8 ql8Var = new ql8(b92Var3.A0);
                                    ql8Var.s = new t82(b92Var3, b42);
                                    b92Var3.presentFragment(ql8Var);
                                    break;
                                case 21:
                                    b92Var3.l0();
                                    break;
                                case 22:
                                    de5 de5Var = new de5(-b92Var3.B0.id);
                                    de5Var.c = b92Var3.Q0;
                                    de5Var.p0 = b92Var3;
                                    b92Var3.presentFragment(de5Var);
                                    break;
                                case 23:
                                    Bundle bundle4 = new Bundle();
                                    bundle4.putLong("chat_id", b92Var3.A0);
                                    bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(b92Var3.N0 || b92Var3.B0.gigagroup) || lc2.Y(b92Var3.B0)) ? 3 : 0);
                                    nf2 nf2Var3 = new nf2(bundle4);
                                    nf2Var3.J0(b92Var3.C0);
                                    b92Var3.presentFragment(nf2Var3);
                                    break;
                                case 24:
                                    ul6 ul6Var = new ul6(b92Var3.A0, 0, 0L);
                                    nlb nlbVar7 = b92Var3.C0;
                                    ul6Var.u0(nlbVar7, nlbVar7.exported_invite);
                                    b92Var3.presentFragment(ul6Var);
                                    break;
                                default:
                                    if (!lc2.V(b92Var3.B0)) {
                                        Bundle bundle5 = new Bundle();
                                        bundle5.putLong("chat_id", b92Var3.A0);
                                        vc2 vc2Var = new vc2(bundle5);
                                        nlb nlbVar8 = b92Var3.C0;
                                        vc2Var.b = nlbVar8;
                                        if (nlbVar8 != null) {
                                            if (vc2Var.a == null) {
                                                vc2Var.a = vc2Var.getMessagesController().O0(Long.valueOf(vc2Var.c));
                                            }
                                            vc2Var.d = new ArrayList();
                                            fob fobVar = nlbVar8.available_reactions;
                                            if (fobVar instanceof gob) {
                                                vc2Var.w = (byte) 0;
                                            } else if (fobVar instanceof hob) {
                                                vc2Var.w = (byte) 2;
                                            } else if (fobVar instanceof iob) {
                                                iob iobVar = (iob) fobVar;
                                                while (r9 < iobVar.reactions.size()) {
                                                    if (iobVar.reactions.get(r9) instanceof eqc) {
                                                        vc2Var.d.add(((eqc) iobVar.reactions.get(r9)).emoticon);
                                                    }
                                                    r9++;
                                                }
                                                vc2Var.w = (byte) 1;
                                            }
                                        }
                                        b92Var3.presentFragment(vc2Var);
                                        break;
                                    } else {
                                        b92Var3.presentFragment(new m82(b92Var3.A0, b92Var3.C0));
                                        break;
                                    }
                            }
                        }
                    });
                    b92Var.e0.setVisibility(8);
                    if (!lc2.T(b92Var.B0) || b92Var.B0.gigagroup) {
                        wre wreVar25 = new wre(context2);
                        b92Var.d0 = wreVar25;
                        wreVar25.o(R.drawable.msg_log, md6.L0(2131751002), false);
                        fwe.Q(b92Var.d0, eve.L0(false), bweVar, fwe.M(i11));
                        final byte b20 = 6;
                        b92Var.d0.setOnClickListener(new View.OnClickListener(b92Var) { // from class: n82
                            public final /* synthetic */ b92 b;

                            {
                                this.b = b92Var;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                byte b32 = b20;
                                vo5 vo5Var = null;
                                byte b42 = 4;
                                b92 b92Var3 = this.b;
                                switch (b32) {
                                    case 0:
                                        Bundle h = s98.h(9, "chatMode");
                                        h.putLong("chat_id", b92Var3.A0);
                                        h.putLong("welcome_messages_chat_id", b92Var3.A0);
                                        b92Var3.presentFragment(new ku1(h));
                                        break;
                                    case 1:
                                        x82 x82Var = b92Var3.V0;
                                        long j32 = b92Var3.G0;
                                        if (!b92Var3.s.g()) {
                                            w8d b22 = j32 == 0 ? null : b92Var3.getMessagesController().b2(Long.valueOf(j32));
                                            if (b22 == null) {
                                                jlb O0 = b92Var3.getMessagesController().O0(Long.valueOf(b92Var3.A0));
                                                cob cobVar = O0.photo;
                                                if (cobVar != null && cobVar.photo_big != null) {
                                                    PhotoViewer.s0().U1(null, b92Var3, null);
                                                    cob cobVar2 = O0.photo;
                                                    int i92 = cobVar2.dc_id;
                                                    if (i92 != 0) {
                                                        cobVar2.photo_big.dc_id = i92;
                                                    }
                                                    nlb nlbVar42 = b92Var3.C0;
                                                    if (nlbVar42 != null) {
                                                        TLRPC.Photo photo = nlbVar42.chat_photo;
                                                        if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                            vo5Var = vo5.i(b92Var3.C0.chat_photo.video_sizes.get(0), b92Var3.C0.chat_photo);
                                                        }
                                                    }
                                                    PhotoViewer.s0().n1(null, O0.photo.photo_big, null, vo5Var, null, null, null, 0, x82Var, null, 0L, 0L, 0L, true, null, null);
                                                    break;
                                                }
                                            } else {
                                                u9d u9dVar = b22.photo;
                                                if (u9dVar != null && u9dVar.photo_big != null) {
                                                    PhotoViewer.s0().U1(null, b92Var3, null);
                                                    u9d u9dVar2 = b22.photo;
                                                    int i102 = u9dVar2.dc_id;
                                                    if (i102 != 0) {
                                                        u9dVar2.photo_big.dc_id = i102;
                                                    }
                                                    PhotoViewer.s0().n1(null, b22.photo.photo_big, null, null, null, null, null, 0, x82Var, null, 0L, 0L, 0L, true, null, null);
                                                    break;
                                                }
                                            }
                                        }
                                        break;
                                    case 2:
                                        Bundle bundle = new Bundle();
                                        bundle.putLong("chat_id", b92Var3.A0);
                                        bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                        nf2 nf2Var = new nf2(bundle);
                                        nf2Var.J0(b92Var3.C0);
                                        b92Var3.presentFragment(nf2Var);
                                        break;
                                    case 3:
                                        Bundle bundle2 = new Bundle();
                                        bundle2.putLong("chat_id", b92Var3.A0);
                                        bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                        nf2 nf2Var2 = new nf2(bundle2);
                                        nf2Var2.J0(b92Var3.C0);
                                        b92Var3.presentFragment(nf2Var2);
                                        break;
                                    case 4:
                                        b92Var3.presentFragment(new sv0(b92Var3.A0));
                                        break;
                                    case 5:
                                        b92Var3.presentFragment(new gh1(-b92Var3.A0));
                                        break;
                                    case 6:
                                        b92Var3.presentFragment(new pg1(b92Var3.B0));
                                        break;
                                    case 7:
                                        b92Var3.presentFragment(tza.k0(false, b92Var3.B0));
                                        break;
                                    case 8:
                                        Bundle bundle3 = new Bundle();
                                        bundle3.putLong("bot_id", b92Var3.G0);
                                        b92Var3.presentFragment(new sf1(bundle3));
                                        break;
                                    case 9:
                                        b92Var3.presentFragment(new fc(b92Var3.G0));
                                        break;
                                    case 10:
                                        i4h.u(view.getContext(), "https://t.me/BotFather?start=" + b92.k0(b92Var3.H0) + "-intro");
                                        break;
                                    case 11:
                                        i4h.u(view.getContext(), "https://t.me/BotFather?start=" + b92.k0(b92Var3.H0) + "-commands");
                                        break;
                                    case 12:
                                        b92Var3.v0();
                                        break;
                                    case 13:
                                        i4h.u(view.getContext(), "https://t.me/BotFather?start=" + b92.k0(b92Var3.H0));
                                        break;
                                    case 14:
                                        b92Var3.p0();
                                        break;
                                    case 15:
                                        b92 b92Var4 = this.b;
                                        sk.r(b92Var4, false, b92Var4.B0, null, false, true, true, false, new t82(b92Var4, (byte) 5));
                                        break;
                                    case 16:
                                        if (pm.L1(b92Var3)) {
                                            qe6 qe6Var = new qe6(4);
                                            qe6Var.p0 = -b92Var3.A0;
                                            nlb nlbVar5 = b92Var3.C0;
                                            if (nlbVar5 != null) {
                                                ykb ykbVar = nlbVar5.location;
                                                if (ykbVar instanceof zkb) {
                                                    qe6Var.L0 = (zkb) ykbVar;
                                                }
                                            }
                                            qe6Var.P0 = new t82(b92Var3, (byte) 7);
                                            b92Var3.presentFragment(qe6Var);
                                            break;
                                        }
                                        break;
                                    case 17:
                                        long j42 = b92Var3.A0;
                                        wre wreVar72 = b92Var3.L;
                                        m92 m92Var = new m92(j42, wreVar72 != null && wreVar72.getVisibility() == 0);
                                        nlb nlbVar6 = b92Var3.C0;
                                        m92Var.c0 = nlbVar6;
                                        if (nlbVar6 != null) {
                                            cvb cvbVar = nlbVar6.exported_invite;
                                            if (cvbVar != null) {
                                                m92Var.p0 = cvbVar;
                                            } else {
                                                m92Var.j0(false);
                                            }
                                        }
                                        b92Var3.presentFragment(m92Var);
                                        break;
                                    case 18:
                                        m92 m92Var2 = new m92(b92Var3.A0, false);
                                        m92Var2.u0 = true;
                                        b92Var3.presentFragment(m92Var2);
                                        break;
                                    case 19:
                                        long j5 = b92Var3.A0;
                                        ba2 ba2Var = new ba2(null);
                                        ba2Var.w = new ArrayList();
                                        ba2Var.S = false;
                                        ba2Var.T = false;
                                        ba2Var.I = j5;
                                        jlb O02 = ba2Var.getMessagesController().O0(Long.valueOf(j5));
                                        ba2Var.f = O02;
                                        ba2Var.s = lc2.T(O02) && !ba2Var.f.megagroup;
                                        ba2Var.h = b92Var3.C0;
                                        b92Var3.presentFragment(ba2Var);
                                        break;
                                    case 20:
                                        ql8 ql8Var = new ql8(b92Var3.A0);
                                        ql8Var.s = new t82(b92Var3, b42);
                                        b92Var3.presentFragment(ql8Var);
                                        break;
                                    case 21:
                                        b92Var3.l0();
                                        break;
                                    case 22:
                                        de5 de5Var = new de5(-b92Var3.B0.id);
                                        de5Var.c = b92Var3.Q0;
                                        de5Var.p0 = b92Var3;
                                        b92Var3.presentFragment(de5Var);
                                        break;
                                    case 23:
                                        Bundle bundle4 = new Bundle();
                                        bundle4.putLong("chat_id", b92Var3.A0);
                                        bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(b92Var3.N0 || b92Var3.B0.gigagroup) || lc2.Y(b92Var3.B0)) ? 3 : 0);
                                        nf2 nf2Var3 = new nf2(bundle4);
                                        nf2Var3.J0(b92Var3.C0);
                                        b92Var3.presentFragment(nf2Var3);
                                        break;
                                    case 24:
                                        ul6 ul6Var = new ul6(b92Var3.A0, 0, 0L);
                                        nlb nlbVar7 = b92Var3.C0;
                                        ul6Var.u0(nlbVar7, nlbVar7.exported_invite);
                                        b92Var3.presentFragment(ul6Var);
                                        break;
                                    default:
                                        if (!lc2.V(b92Var3.B0)) {
                                            Bundle bundle5 = new Bundle();
                                            bundle5.putLong("chat_id", b92Var3.A0);
                                            vc2 vc2Var = new vc2(bundle5);
                                            nlb nlbVar8 = b92Var3.C0;
                                            vc2Var.b = nlbVar8;
                                            if (nlbVar8 != null) {
                                                if (vc2Var.a == null) {
                                                    vc2Var.a = vc2Var.getMessagesController().O0(Long.valueOf(vc2Var.c));
                                                }
                                                vc2Var.d = new ArrayList();
                                                fob fobVar = nlbVar8.available_reactions;
                                                if (fobVar instanceof gob) {
                                                    vc2Var.w = (byte) 0;
                                                } else if (fobVar instanceof hob) {
                                                    vc2Var.w = (byte) 2;
                                                } else if (fobVar instanceof iob) {
                                                    iob iobVar = (iob) fobVar;
                                                    while (r9 < iobVar.reactions.size()) {
                                                        if (iobVar.reactions.get(r9) instanceof eqc) {
                                                            vc2Var.d.add(((eqc) iobVar.reactions.get(r9)).emoticon);
                                                        }
                                                        r9++;
                                                    }
                                                    vc2Var.w = (byte) 1;
                                                }
                                            }
                                            b92Var3.presentFragment(vc2Var);
                                            break;
                                        } else {
                                            b92Var3.presentFragment(new m82(b92Var3.A0, b92Var3.C0));
                                            break;
                                        }
                                }
                            }
                        });
                    }
                    if (lc2.R(b92Var.B0)) {
                        wre wreVar26 = new wre(context2);
                        b92Var.f0 = wreVar26;
                        wreVar26.o(R.drawable.msg_stats, md6.L0(2131744299), true);
                        fwe.Q(b92Var.f0, eve.L0(false), bweVar, fwe.M(i11));
                        final byte b21 = 7;
                        b92Var.f0.setOnClickListener(new View.OnClickListener(b92Var) { // from class: n82
                            public final /* synthetic */ b92 b;

                            {
                                this.b = b92Var;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                byte b32 = b21;
                                vo5 vo5Var = null;
                                byte b42 = 4;
                                b92 b92Var3 = this.b;
                                switch (b32) {
                                    case 0:
                                        Bundle h = s98.h(9, "chatMode");
                                        h.putLong("chat_id", b92Var3.A0);
                                        h.putLong("welcome_messages_chat_id", b92Var3.A0);
                                        b92Var3.presentFragment(new ku1(h));
                                        break;
                                    case 1:
                                        x82 x82Var = b92Var3.V0;
                                        long j32 = b92Var3.G0;
                                        if (!b92Var3.s.g()) {
                                            w8d b22 = j32 == 0 ? null : b92Var3.getMessagesController().b2(Long.valueOf(j32));
                                            if (b22 == null) {
                                                jlb O0 = b92Var3.getMessagesController().O0(Long.valueOf(b92Var3.A0));
                                                cob cobVar = O0.photo;
                                                if (cobVar != null && cobVar.photo_big != null) {
                                                    PhotoViewer.s0().U1(null, b92Var3, null);
                                                    cob cobVar2 = O0.photo;
                                                    int i92 = cobVar2.dc_id;
                                                    if (i92 != 0) {
                                                        cobVar2.photo_big.dc_id = i92;
                                                    }
                                                    nlb nlbVar42 = b92Var3.C0;
                                                    if (nlbVar42 != null) {
                                                        TLRPC.Photo photo = nlbVar42.chat_photo;
                                                        if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                            vo5Var = vo5.i(b92Var3.C0.chat_photo.video_sizes.get(0), b92Var3.C0.chat_photo);
                                                        }
                                                    }
                                                    PhotoViewer.s0().n1(null, O0.photo.photo_big, null, vo5Var, null, null, null, 0, x82Var, null, 0L, 0L, 0L, true, null, null);
                                                    break;
                                                }
                                            } else {
                                                u9d u9dVar = b22.photo;
                                                if (u9dVar != null && u9dVar.photo_big != null) {
                                                    PhotoViewer.s0().U1(null, b92Var3, null);
                                                    u9d u9dVar2 = b22.photo;
                                                    int i102 = u9dVar2.dc_id;
                                                    if (i102 != 0) {
                                                        u9dVar2.photo_big.dc_id = i102;
                                                    }
                                                    PhotoViewer.s0().n1(null, b22.photo.photo_big, null, null, null, null, null, 0, x82Var, null, 0L, 0L, 0L, true, null, null);
                                                    break;
                                                }
                                            }
                                        }
                                        break;
                                    case 2:
                                        Bundle bundle = new Bundle();
                                        bundle.putLong("chat_id", b92Var3.A0);
                                        bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                        nf2 nf2Var = new nf2(bundle);
                                        nf2Var.J0(b92Var3.C0);
                                        b92Var3.presentFragment(nf2Var);
                                        break;
                                    case 3:
                                        Bundle bundle2 = new Bundle();
                                        bundle2.putLong("chat_id", b92Var3.A0);
                                        bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                        nf2 nf2Var2 = new nf2(bundle2);
                                        nf2Var2.J0(b92Var3.C0);
                                        b92Var3.presentFragment(nf2Var2);
                                        break;
                                    case 4:
                                        b92Var3.presentFragment(new sv0(b92Var3.A0));
                                        break;
                                    case 5:
                                        b92Var3.presentFragment(new gh1(-b92Var3.A0));
                                        break;
                                    case 6:
                                        b92Var3.presentFragment(new pg1(b92Var3.B0));
                                        break;
                                    case 7:
                                        b92Var3.presentFragment(tza.k0(false, b92Var3.B0));
                                        break;
                                    case 8:
                                        Bundle bundle3 = new Bundle();
                                        bundle3.putLong("bot_id", b92Var3.G0);
                                        b92Var3.presentFragment(new sf1(bundle3));
                                        break;
                                    case 9:
                                        b92Var3.presentFragment(new fc(b92Var3.G0));
                                        break;
                                    case 10:
                                        i4h.u(view.getContext(), "https://t.me/BotFather?start=" + b92.k0(b92Var3.H0) + "-intro");
                                        break;
                                    case 11:
                                        i4h.u(view.getContext(), "https://t.me/BotFather?start=" + b92.k0(b92Var3.H0) + "-commands");
                                        break;
                                    case 12:
                                        b92Var3.v0();
                                        break;
                                    case 13:
                                        i4h.u(view.getContext(), "https://t.me/BotFather?start=" + b92.k0(b92Var3.H0));
                                        break;
                                    case 14:
                                        b92Var3.p0();
                                        break;
                                    case 15:
                                        b92 b92Var4 = this.b;
                                        sk.r(b92Var4, false, b92Var4.B0, null, false, true, true, false, new t82(b92Var4, (byte) 5));
                                        break;
                                    case 16:
                                        if (pm.L1(b92Var3)) {
                                            qe6 qe6Var = new qe6(4);
                                            qe6Var.p0 = -b92Var3.A0;
                                            nlb nlbVar5 = b92Var3.C0;
                                            if (nlbVar5 != null) {
                                                ykb ykbVar = nlbVar5.location;
                                                if (ykbVar instanceof zkb) {
                                                    qe6Var.L0 = (zkb) ykbVar;
                                                }
                                            }
                                            qe6Var.P0 = new t82(b92Var3, (byte) 7);
                                            b92Var3.presentFragment(qe6Var);
                                            break;
                                        }
                                        break;
                                    case 17:
                                        long j42 = b92Var3.A0;
                                        wre wreVar72 = b92Var3.L;
                                        m92 m92Var = new m92(j42, wreVar72 != null && wreVar72.getVisibility() == 0);
                                        nlb nlbVar6 = b92Var3.C0;
                                        m92Var.c0 = nlbVar6;
                                        if (nlbVar6 != null) {
                                            cvb cvbVar = nlbVar6.exported_invite;
                                            if (cvbVar != null) {
                                                m92Var.p0 = cvbVar;
                                            } else {
                                                m92Var.j0(false);
                                            }
                                        }
                                        b92Var3.presentFragment(m92Var);
                                        break;
                                    case 18:
                                        m92 m92Var2 = new m92(b92Var3.A0, false);
                                        m92Var2.u0 = true;
                                        b92Var3.presentFragment(m92Var2);
                                        break;
                                    case 19:
                                        long j5 = b92Var3.A0;
                                        ba2 ba2Var = new ba2(null);
                                        ba2Var.w = new ArrayList();
                                        ba2Var.S = false;
                                        ba2Var.T = false;
                                        ba2Var.I = j5;
                                        jlb O02 = ba2Var.getMessagesController().O0(Long.valueOf(j5));
                                        ba2Var.f = O02;
                                        ba2Var.s = lc2.T(O02) && !ba2Var.f.megagroup;
                                        ba2Var.h = b92Var3.C0;
                                        b92Var3.presentFragment(ba2Var);
                                        break;
                                    case 20:
                                        ql8 ql8Var = new ql8(b92Var3.A0);
                                        ql8Var.s = new t82(b92Var3, b42);
                                        b92Var3.presentFragment(ql8Var);
                                        break;
                                    case 21:
                                        b92Var3.l0();
                                        break;
                                    case 22:
                                        de5 de5Var = new de5(-b92Var3.B0.id);
                                        de5Var.c = b92Var3.Q0;
                                        de5Var.p0 = b92Var3;
                                        b92Var3.presentFragment(de5Var);
                                        break;
                                    case 23:
                                        Bundle bundle4 = new Bundle();
                                        bundle4.putLong("chat_id", b92Var3.A0);
                                        bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(b92Var3.N0 || b92Var3.B0.gigagroup) || lc2.Y(b92Var3.B0)) ? 3 : 0);
                                        nf2 nf2Var3 = new nf2(bundle4);
                                        nf2Var3.J0(b92Var3.C0);
                                        b92Var3.presentFragment(nf2Var3);
                                        break;
                                    case 24:
                                        ul6 ul6Var = new ul6(b92Var3.A0, 0, 0L);
                                        nlb nlbVar7 = b92Var3.C0;
                                        ul6Var.u0(nlbVar7, nlbVar7.exported_invite);
                                        b92Var3.presentFragment(ul6Var);
                                        break;
                                    default:
                                        if (!lc2.V(b92Var3.B0)) {
                                            Bundle bundle5 = new Bundle();
                                            bundle5.putLong("chat_id", b92Var3.A0);
                                            vc2 vc2Var = new vc2(bundle5);
                                            nlb nlbVar8 = b92Var3.C0;
                                            vc2Var.b = nlbVar8;
                                            if (nlbVar8 != null) {
                                                if (vc2Var.a == null) {
                                                    vc2Var.a = vc2Var.getMessagesController().O0(Long.valueOf(vc2Var.c));
                                                }
                                                vc2Var.d = new ArrayList();
                                                fob fobVar = nlbVar8.available_reactions;
                                                if (fobVar instanceof gob) {
                                                    vc2Var.w = (byte) 0;
                                                } else if (fobVar instanceof hob) {
                                                    vc2Var.w = (byte) 2;
                                                } else if (fobVar instanceof iob) {
                                                    iob iobVar = (iob) fobVar;
                                                    while (r9 < iobVar.reactions.size()) {
                                                        if (iobVar.reactions.get(r9) instanceof eqc) {
                                                            vc2Var.d.add(((eqc) iobVar.reactions.get(r9)).emoticon);
                                                        }
                                                        r9++;
                                                    }
                                                    vc2Var.w = (byte) 1;
                                                }
                                            }
                                            b92Var3.presentFragment(vc2Var);
                                            break;
                                        } else {
                                            b92Var3.presentFragment(new m82(b92Var3.A0, b92Var3.C0));
                                            break;
                                        }
                                }
                            }
                        });
                    }
                    b92Var.W.addView(b92Var.T, f2i.o(-1, i2));
                    wreVar = b92Var.j0;
                    if (wreVar != null) {
                        b92Var.W.addView(wreVar, f2i.o(-1, i2));
                    }
                    if (!b92Var.N0 && !b92Var.B0.gigagroup) {
                        b92Var.W.addView(b92Var.c0, f2i.o(-1, i2));
                    }
                    if (!b92Var.N0) {
                        b92Var.W.addView(b92Var.a0, f2i.o(-1, i2));
                    }
                    b92Var.W.addView(b92Var.b0, f2i.o(-1, i2));
                    b92Var.W.addView(b92Var.Y, f2i.o(-1, i2));
                    wreVar2 = b92Var.Z;
                    if (wreVar2 != null && (nlbVar2 = b92Var.C0) != null && nlbVar2.requests_pending > 0) {
                        b92Var.W.addView(wreVar2, f2i.o(-1, i2));
                    }
                    if (b92Var.N0) {
                        b92Var.W.addView(b92Var.a0, f2i.o(-1, i2));
                    }
                    if (!b92Var.N0 || b92Var.B0.gigagroup) {
                        i6 = -1;
                        b92Var.W.addView(b92Var.c0, f2i.o(-1, i2));
                    } else {
                        i6 = -1;
                    }
                    wreVar3 = b92Var.f0;
                    if (wreVar3 != null) {
                        b92Var.W.addView(wreVar3, f2i.o(i6, i2));
                    }
                    wreVar4 = b92Var.d0;
                    if (wreVar4 != null) {
                        b92Var.W.addView(wreVar4, f2i.o(i6, i2));
                    }
                    wreVar5 = b92Var.e0;
                    if (wreVar5 != null) {
                        b92Var.W.addView(wreVar5, f2i.o(i6, i2));
                    }
                    if (b92Var.e0 != null && b92Var.getMessagesController().r4.U2.f() && lc2.V(b92Var.B0)) {
                        b92Var.e0.setVisibility(0);
                    }
                    wreVar6 = b92Var.d0;
                    if (wreVar6 != null) {
                        wre wreVar27 = b92Var.e0;
                        wreVar6.setNeedDivider(wreVar27 != null && wreVar27.getVisibility() == 0);
                    }
                }
            }
            i5 = 0;
            wreVar16.setVisibility(i5);
            final byte b132 = 23;
            b92Var.c0.setOnClickListener(new View.OnClickListener(b92Var) { // from class: n82
                public final /* synthetic */ b92 b;

                {
                    this.b = b92Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b32 = b132;
                    vo5 vo5Var = null;
                    byte b42 = 4;
                    b92 b92Var3 = this.b;
                    switch (b32) {
                        case 0:
                            Bundle h = s98.h(9, "chatMode");
                            h.putLong("chat_id", b92Var3.A0);
                            h.putLong("welcome_messages_chat_id", b92Var3.A0);
                            b92Var3.presentFragment(new ku1(h));
                            break;
                        case 1:
                            x82 x82Var = b92Var3.V0;
                            long j32 = b92Var3.G0;
                            if (!b92Var3.s.g()) {
                                w8d b22 = j32 == 0 ? null : b92Var3.getMessagesController().b2(Long.valueOf(j32));
                                if (b22 == null) {
                                    jlb O0 = b92Var3.getMessagesController().O0(Long.valueOf(b92Var3.A0));
                                    cob cobVar = O0.photo;
                                    if (cobVar != null && cobVar.photo_big != null) {
                                        PhotoViewer.s0().U1(null, b92Var3, null);
                                        cob cobVar2 = O0.photo;
                                        int i92 = cobVar2.dc_id;
                                        if (i92 != 0) {
                                            cobVar2.photo_big.dc_id = i92;
                                        }
                                        nlb nlbVar42 = b92Var3.C0;
                                        if (nlbVar42 != null) {
                                            TLRPC.Photo photo = nlbVar42.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                vo5Var = vo5.i(b92Var3.C0.chat_photo.video_sizes.get(0), b92Var3.C0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.s0().n1(null, O0.photo.photo_big, null, vo5Var, null, null, null, 0, x82Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    u9d u9dVar = b22.photo;
                                    if (u9dVar != null && u9dVar.photo_big != null) {
                                        PhotoViewer.s0().U1(null, b92Var3, null);
                                        u9d u9dVar2 = b22.photo;
                                        int i102 = u9dVar2.dc_id;
                                        if (i102 != 0) {
                                            u9dVar2.photo_big.dc_id = i102;
                                        }
                                        PhotoViewer.s0().n1(null, b22.photo.photo_big, null, null, null, null, null, 0, x82Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", b92Var3.A0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            nf2 nf2Var = new nf2(bundle);
                            nf2Var.J0(b92Var3.C0);
                            b92Var3.presentFragment(nf2Var);
                            break;
                        case 3:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", b92Var3.A0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            nf2 nf2Var2 = new nf2(bundle2);
                            nf2Var2.J0(b92Var3.C0);
                            b92Var3.presentFragment(nf2Var2);
                            break;
                        case 4:
                            b92Var3.presentFragment(new sv0(b92Var3.A0));
                            break;
                        case 5:
                            b92Var3.presentFragment(new gh1(-b92Var3.A0));
                            break;
                        case 6:
                            b92Var3.presentFragment(new pg1(b92Var3.B0));
                            break;
                        case 7:
                            b92Var3.presentFragment(tza.k0(false, b92Var3.B0));
                            break;
                        case 8:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", b92Var3.G0);
                            b92Var3.presentFragment(new sf1(bundle3));
                            break;
                        case 9:
                            b92Var3.presentFragment(new fc(b92Var3.G0));
                            break;
                        case 10:
                            i4h.u(view.getContext(), "https://t.me/BotFather?start=" + b92.k0(b92Var3.H0) + "-intro");
                            break;
                        case 11:
                            i4h.u(view.getContext(), "https://t.me/BotFather?start=" + b92.k0(b92Var3.H0) + "-commands");
                            break;
                        case 12:
                            b92Var3.v0();
                            break;
                        case 13:
                            i4h.u(view.getContext(), "https://t.me/BotFather?start=" + b92.k0(b92Var3.H0));
                            break;
                        case 14:
                            b92Var3.p0();
                            break;
                        case 15:
                            b92 b92Var4 = this.b;
                            sk.r(b92Var4, false, b92Var4.B0, null, false, true, true, false, new t82(b92Var4, (byte) 5));
                            break;
                        case 16:
                            if (pm.L1(b92Var3)) {
                                qe6 qe6Var = new qe6(4);
                                qe6Var.p0 = -b92Var3.A0;
                                nlb nlbVar5 = b92Var3.C0;
                                if (nlbVar5 != null) {
                                    ykb ykbVar = nlbVar5.location;
                                    if (ykbVar instanceof zkb) {
                                        qe6Var.L0 = (zkb) ykbVar;
                                    }
                                }
                                qe6Var.P0 = new t82(b92Var3, (byte) 7);
                                b92Var3.presentFragment(qe6Var);
                                break;
                            }
                            break;
                        case 17:
                            long j42 = b92Var3.A0;
                            wre wreVar72 = b92Var3.L;
                            m92 m92Var = new m92(j42, wreVar72 != null && wreVar72.getVisibility() == 0);
                            nlb nlbVar6 = b92Var3.C0;
                            m92Var.c0 = nlbVar6;
                            if (nlbVar6 != null) {
                                cvb cvbVar = nlbVar6.exported_invite;
                                if (cvbVar != null) {
                                    m92Var.p0 = cvbVar;
                                } else {
                                    m92Var.j0(false);
                                }
                            }
                            b92Var3.presentFragment(m92Var);
                            break;
                        case 18:
                            m92 m92Var2 = new m92(b92Var3.A0, false);
                            m92Var2.u0 = true;
                            b92Var3.presentFragment(m92Var2);
                            break;
                        case 19:
                            long j5 = b92Var3.A0;
                            ba2 ba2Var = new ba2(null);
                            ba2Var.w = new ArrayList();
                            ba2Var.S = false;
                            ba2Var.T = false;
                            ba2Var.I = j5;
                            jlb O02 = ba2Var.getMessagesController().O0(Long.valueOf(j5));
                            ba2Var.f = O02;
                            ba2Var.s = lc2.T(O02) && !ba2Var.f.megagroup;
                            ba2Var.h = b92Var3.C0;
                            b92Var3.presentFragment(ba2Var);
                            break;
                        case 20:
                            ql8 ql8Var = new ql8(b92Var3.A0);
                            ql8Var.s = new t82(b92Var3, b42);
                            b92Var3.presentFragment(ql8Var);
                            break;
                        case 21:
                            b92Var3.l0();
                            break;
                        case 22:
                            de5 de5Var = new de5(-b92Var3.B0.id);
                            de5Var.c = b92Var3.Q0;
                            de5Var.p0 = b92Var3;
                            b92Var3.presentFragment(de5Var);
                            break;
                        case 23:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", b92Var3.A0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(b92Var3.N0 || b92Var3.B0.gigagroup) || lc2.Y(b92Var3.B0)) ? 3 : 0);
                            nf2 nf2Var3 = new nf2(bundle4);
                            nf2Var3.J0(b92Var3.C0);
                            b92Var3.presentFragment(nf2Var3);
                            break;
                        case 24:
                            ul6 ul6Var = new ul6(b92Var3.A0, 0, 0L);
                            nlb nlbVar7 = b92Var3.C0;
                            ul6Var.u0(nlbVar7, nlbVar7.exported_invite);
                            b92Var3.presentFragment(ul6Var);
                            break;
                        default:
                            if (!lc2.V(b92Var3.B0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", b92Var3.A0);
                                vc2 vc2Var = new vc2(bundle5);
                                nlb nlbVar8 = b92Var3.C0;
                                vc2Var.b = nlbVar8;
                                if (nlbVar8 != null) {
                                    if (vc2Var.a == null) {
                                        vc2Var.a = vc2Var.getMessagesController().O0(Long.valueOf(vc2Var.c));
                                    }
                                    vc2Var.d = new ArrayList();
                                    fob fobVar = nlbVar8.available_reactions;
                                    if (fobVar instanceof gob) {
                                        vc2Var.w = (byte) 0;
                                    } else if (fobVar instanceof hob) {
                                        vc2Var.w = (byte) 2;
                                    } else if (fobVar instanceof iob) {
                                        iob iobVar = (iob) fobVar;
                                        while (r9 < iobVar.reactions.size()) {
                                            if (iobVar.reactions.get(r9) instanceof eqc) {
                                                vc2Var.d.add(((eqc) iobVar.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        vc2Var.w = (byte) 1;
                                    }
                                }
                                b92Var3.presentFragment(vc2Var);
                                break;
                            } else {
                                b92Var3.presentFragment(new m82(b92Var3.A0, b92Var3.C0));
                                break;
                            }
                    }
                }
            });
            wre wreVar172 = new wre(context2);
            b92Var.a0 = wreVar172;
            fwe.Q(wreVar172, eve.L0(false), bweVar, fwe.M(i11));
            final byte b142 = 24;
            b92Var.a0.setOnClickListener(new View.OnClickListener(b92Var) { // from class: n82
                public final /* synthetic */ b92 b;

                {
                    this.b = b92Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b32 = b142;
                    vo5 vo5Var = null;
                    byte b42 = 4;
                    b92 b92Var3 = this.b;
                    switch (b32) {
                        case 0:
                            Bundle h = s98.h(9, "chatMode");
                            h.putLong("chat_id", b92Var3.A0);
                            h.putLong("welcome_messages_chat_id", b92Var3.A0);
                            b92Var3.presentFragment(new ku1(h));
                            break;
                        case 1:
                            x82 x82Var = b92Var3.V0;
                            long j32 = b92Var3.G0;
                            if (!b92Var3.s.g()) {
                                w8d b22 = j32 == 0 ? null : b92Var3.getMessagesController().b2(Long.valueOf(j32));
                                if (b22 == null) {
                                    jlb O0 = b92Var3.getMessagesController().O0(Long.valueOf(b92Var3.A0));
                                    cob cobVar = O0.photo;
                                    if (cobVar != null && cobVar.photo_big != null) {
                                        PhotoViewer.s0().U1(null, b92Var3, null);
                                        cob cobVar2 = O0.photo;
                                        int i92 = cobVar2.dc_id;
                                        if (i92 != 0) {
                                            cobVar2.photo_big.dc_id = i92;
                                        }
                                        nlb nlbVar42 = b92Var3.C0;
                                        if (nlbVar42 != null) {
                                            TLRPC.Photo photo = nlbVar42.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                vo5Var = vo5.i(b92Var3.C0.chat_photo.video_sizes.get(0), b92Var3.C0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.s0().n1(null, O0.photo.photo_big, null, vo5Var, null, null, null, 0, x82Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    u9d u9dVar = b22.photo;
                                    if (u9dVar != null && u9dVar.photo_big != null) {
                                        PhotoViewer.s0().U1(null, b92Var3, null);
                                        u9d u9dVar2 = b22.photo;
                                        int i102 = u9dVar2.dc_id;
                                        if (i102 != 0) {
                                            u9dVar2.photo_big.dc_id = i102;
                                        }
                                        PhotoViewer.s0().n1(null, b22.photo.photo_big, null, null, null, null, null, 0, x82Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", b92Var3.A0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            nf2 nf2Var = new nf2(bundle);
                            nf2Var.J0(b92Var3.C0);
                            b92Var3.presentFragment(nf2Var);
                            break;
                        case 3:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", b92Var3.A0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            nf2 nf2Var2 = new nf2(bundle2);
                            nf2Var2.J0(b92Var3.C0);
                            b92Var3.presentFragment(nf2Var2);
                            break;
                        case 4:
                            b92Var3.presentFragment(new sv0(b92Var3.A0));
                            break;
                        case 5:
                            b92Var3.presentFragment(new gh1(-b92Var3.A0));
                            break;
                        case 6:
                            b92Var3.presentFragment(new pg1(b92Var3.B0));
                            break;
                        case 7:
                            b92Var3.presentFragment(tza.k0(false, b92Var3.B0));
                            break;
                        case 8:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", b92Var3.G0);
                            b92Var3.presentFragment(new sf1(bundle3));
                            break;
                        case 9:
                            b92Var3.presentFragment(new fc(b92Var3.G0));
                            break;
                        case 10:
                            i4h.u(view.getContext(), "https://t.me/BotFather?start=" + b92.k0(b92Var3.H0) + "-intro");
                            break;
                        case 11:
                            i4h.u(view.getContext(), "https://t.me/BotFather?start=" + b92.k0(b92Var3.H0) + "-commands");
                            break;
                        case 12:
                            b92Var3.v0();
                            break;
                        case 13:
                            i4h.u(view.getContext(), "https://t.me/BotFather?start=" + b92.k0(b92Var3.H0));
                            break;
                        case 14:
                            b92Var3.p0();
                            break;
                        case 15:
                            b92 b92Var4 = this.b;
                            sk.r(b92Var4, false, b92Var4.B0, null, false, true, true, false, new t82(b92Var4, (byte) 5));
                            break;
                        case 16:
                            if (pm.L1(b92Var3)) {
                                qe6 qe6Var = new qe6(4);
                                qe6Var.p0 = -b92Var3.A0;
                                nlb nlbVar5 = b92Var3.C0;
                                if (nlbVar5 != null) {
                                    ykb ykbVar = nlbVar5.location;
                                    if (ykbVar instanceof zkb) {
                                        qe6Var.L0 = (zkb) ykbVar;
                                    }
                                }
                                qe6Var.P0 = new t82(b92Var3, (byte) 7);
                                b92Var3.presentFragment(qe6Var);
                                break;
                            }
                            break;
                        case 17:
                            long j42 = b92Var3.A0;
                            wre wreVar72 = b92Var3.L;
                            m92 m92Var = new m92(j42, wreVar72 != null && wreVar72.getVisibility() == 0);
                            nlb nlbVar6 = b92Var3.C0;
                            m92Var.c0 = nlbVar6;
                            if (nlbVar6 != null) {
                                cvb cvbVar = nlbVar6.exported_invite;
                                if (cvbVar != null) {
                                    m92Var.p0 = cvbVar;
                                } else {
                                    m92Var.j0(false);
                                }
                            }
                            b92Var3.presentFragment(m92Var);
                            break;
                        case 18:
                            m92 m92Var2 = new m92(b92Var3.A0, false);
                            m92Var2.u0 = true;
                            b92Var3.presentFragment(m92Var2);
                            break;
                        case 19:
                            long j5 = b92Var3.A0;
                            ba2 ba2Var = new ba2(null);
                            ba2Var.w = new ArrayList();
                            ba2Var.S = false;
                            ba2Var.T = false;
                            ba2Var.I = j5;
                            jlb O02 = ba2Var.getMessagesController().O0(Long.valueOf(j5));
                            ba2Var.f = O02;
                            ba2Var.s = lc2.T(O02) && !ba2Var.f.megagroup;
                            ba2Var.h = b92Var3.C0;
                            b92Var3.presentFragment(ba2Var);
                            break;
                        case 20:
                            ql8 ql8Var = new ql8(b92Var3.A0);
                            ql8Var.s = new t82(b92Var3, b42);
                            b92Var3.presentFragment(ql8Var);
                            break;
                        case 21:
                            b92Var3.l0();
                            break;
                        case 22:
                            de5 de5Var = new de5(-b92Var3.B0.id);
                            de5Var.c = b92Var3.Q0;
                            de5Var.p0 = b92Var3;
                            b92Var3.presentFragment(de5Var);
                            break;
                        case 23:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", b92Var3.A0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(b92Var3.N0 || b92Var3.B0.gigagroup) || lc2.Y(b92Var3.B0)) ? 3 : 0);
                            nf2 nf2Var3 = new nf2(bundle4);
                            nf2Var3.J0(b92Var3.C0);
                            b92Var3.presentFragment(nf2Var3);
                            break;
                        case 24:
                            ul6 ul6Var = new ul6(b92Var3.A0, 0, 0L);
                            nlb nlbVar7 = b92Var3.C0;
                            ul6Var.u0(nlbVar7, nlbVar7.exported_invite);
                            b92Var3.presentFragment(ul6Var);
                            break;
                        default:
                            if (!lc2.V(b92Var3.B0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", b92Var3.A0);
                                vc2 vc2Var = new vc2(bundle5);
                                nlb nlbVar8 = b92Var3.C0;
                                vc2Var.b = nlbVar8;
                                if (nlbVar8 != null) {
                                    if (vc2Var.a == null) {
                                        vc2Var.a = vc2Var.getMessagesController().O0(Long.valueOf(vc2Var.c));
                                    }
                                    vc2Var.d = new ArrayList();
                                    fob fobVar = nlbVar8.available_reactions;
                                    if (fobVar instanceof gob) {
                                        vc2Var.w = (byte) 0;
                                    } else if (fobVar instanceof hob) {
                                        vc2Var.w = (byte) 2;
                                    } else if (fobVar instanceof iob) {
                                        iob iobVar = (iob) fobVar;
                                        while (r9 < iobVar.reactions.size()) {
                                            if (iobVar.reactions.get(r9) instanceof eqc) {
                                                vc2Var.d.add(((eqc) iobVar.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        vc2Var.w = (byte) 1;
                                    }
                                }
                                b92Var3.presentFragment(vc2Var);
                                break;
                            } else {
                                b92Var3.presentFragment(new m82(b92Var3.A0, b92Var3.C0));
                                break;
                            }
                    }
                }
            });
            wre wreVar182 = new wre(context2);
            b92Var.T = wreVar182;
            fwe.Q(wreVar182, eve.L0(false), bweVar, fwe.M(i11));
            final byte b152 = 25;
            b92Var.T.setOnClickListener(new View.OnClickListener(b92Var) { // from class: n82
                public final /* synthetic */ b92 b;

                {
                    this.b = b92Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b32 = b152;
                    vo5 vo5Var = null;
                    byte b42 = 4;
                    b92 b92Var3 = this.b;
                    switch (b32) {
                        case 0:
                            Bundle h = s98.h(9, "chatMode");
                            h.putLong("chat_id", b92Var3.A0);
                            h.putLong("welcome_messages_chat_id", b92Var3.A0);
                            b92Var3.presentFragment(new ku1(h));
                            break;
                        case 1:
                            x82 x82Var = b92Var3.V0;
                            long j32 = b92Var3.G0;
                            if (!b92Var3.s.g()) {
                                w8d b22 = j32 == 0 ? null : b92Var3.getMessagesController().b2(Long.valueOf(j32));
                                if (b22 == null) {
                                    jlb O0 = b92Var3.getMessagesController().O0(Long.valueOf(b92Var3.A0));
                                    cob cobVar = O0.photo;
                                    if (cobVar != null && cobVar.photo_big != null) {
                                        PhotoViewer.s0().U1(null, b92Var3, null);
                                        cob cobVar2 = O0.photo;
                                        int i92 = cobVar2.dc_id;
                                        if (i92 != 0) {
                                            cobVar2.photo_big.dc_id = i92;
                                        }
                                        nlb nlbVar42 = b92Var3.C0;
                                        if (nlbVar42 != null) {
                                            TLRPC.Photo photo = nlbVar42.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                vo5Var = vo5.i(b92Var3.C0.chat_photo.video_sizes.get(0), b92Var3.C0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.s0().n1(null, O0.photo.photo_big, null, vo5Var, null, null, null, 0, x82Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    u9d u9dVar = b22.photo;
                                    if (u9dVar != null && u9dVar.photo_big != null) {
                                        PhotoViewer.s0().U1(null, b92Var3, null);
                                        u9d u9dVar2 = b22.photo;
                                        int i102 = u9dVar2.dc_id;
                                        if (i102 != 0) {
                                            u9dVar2.photo_big.dc_id = i102;
                                        }
                                        PhotoViewer.s0().n1(null, b22.photo.photo_big, null, null, null, null, null, 0, x82Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", b92Var3.A0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            nf2 nf2Var = new nf2(bundle);
                            nf2Var.J0(b92Var3.C0);
                            b92Var3.presentFragment(nf2Var);
                            break;
                        case 3:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", b92Var3.A0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            nf2 nf2Var2 = new nf2(bundle2);
                            nf2Var2.J0(b92Var3.C0);
                            b92Var3.presentFragment(nf2Var2);
                            break;
                        case 4:
                            b92Var3.presentFragment(new sv0(b92Var3.A0));
                            break;
                        case 5:
                            b92Var3.presentFragment(new gh1(-b92Var3.A0));
                            break;
                        case 6:
                            b92Var3.presentFragment(new pg1(b92Var3.B0));
                            break;
                        case 7:
                            b92Var3.presentFragment(tza.k0(false, b92Var3.B0));
                            break;
                        case 8:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", b92Var3.G0);
                            b92Var3.presentFragment(new sf1(bundle3));
                            break;
                        case 9:
                            b92Var3.presentFragment(new fc(b92Var3.G0));
                            break;
                        case 10:
                            i4h.u(view.getContext(), "https://t.me/BotFather?start=" + b92.k0(b92Var3.H0) + "-intro");
                            break;
                        case 11:
                            i4h.u(view.getContext(), "https://t.me/BotFather?start=" + b92.k0(b92Var3.H0) + "-commands");
                            break;
                        case 12:
                            b92Var3.v0();
                            break;
                        case 13:
                            i4h.u(view.getContext(), "https://t.me/BotFather?start=" + b92.k0(b92Var3.H0));
                            break;
                        case 14:
                            b92Var3.p0();
                            break;
                        case 15:
                            b92 b92Var4 = this.b;
                            sk.r(b92Var4, false, b92Var4.B0, null, false, true, true, false, new t82(b92Var4, (byte) 5));
                            break;
                        case 16:
                            if (pm.L1(b92Var3)) {
                                qe6 qe6Var = new qe6(4);
                                qe6Var.p0 = -b92Var3.A0;
                                nlb nlbVar5 = b92Var3.C0;
                                if (nlbVar5 != null) {
                                    ykb ykbVar = nlbVar5.location;
                                    if (ykbVar instanceof zkb) {
                                        qe6Var.L0 = (zkb) ykbVar;
                                    }
                                }
                                qe6Var.P0 = new t82(b92Var3, (byte) 7);
                                b92Var3.presentFragment(qe6Var);
                                break;
                            }
                            break;
                        case 17:
                            long j42 = b92Var3.A0;
                            wre wreVar72 = b92Var3.L;
                            m92 m92Var = new m92(j42, wreVar72 != null && wreVar72.getVisibility() == 0);
                            nlb nlbVar6 = b92Var3.C0;
                            m92Var.c0 = nlbVar6;
                            if (nlbVar6 != null) {
                                cvb cvbVar = nlbVar6.exported_invite;
                                if (cvbVar != null) {
                                    m92Var.p0 = cvbVar;
                                } else {
                                    m92Var.j0(false);
                                }
                            }
                            b92Var3.presentFragment(m92Var);
                            break;
                        case 18:
                            m92 m92Var2 = new m92(b92Var3.A0, false);
                            m92Var2.u0 = true;
                            b92Var3.presentFragment(m92Var2);
                            break;
                        case 19:
                            long j5 = b92Var3.A0;
                            ba2 ba2Var = new ba2(null);
                            ba2Var.w = new ArrayList();
                            ba2Var.S = false;
                            ba2Var.T = false;
                            ba2Var.I = j5;
                            jlb O02 = ba2Var.getMessagesController().O0(Long.valueOf(j5));
                            ba2Var.f = O02;
                            ba2Var.s = lc2.T(O02) && !ba2Var.f.megagroup;
                            ba2Var.h = b92Var3.C0;
                            b92Var3.presentFragment(ba2Var);
                            break;
                        case 20:
                            ql8 ql8Var = new ql8(b92Var3.A0);
                            ql8Var.s = new t82(b92Var3, b42);
                            b92Var3.presentFragment(ql8Var);
                            break;
                        case 21:
                            b92Var3.l0();
                            break;
                        case 22:
                            de5 de5Var = new de5(-b92Var3.B0.id);
                            de5Var.c = b92Var3.Q0;
                            de5Var.p0 = b92Var3;
                            b92Var3.presentFragment(de5Var);
                            break;
                        case 23:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", b92Var3.A0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(b92Var3.N0 || b92Var3.B0.gigagroup) || lc2.Y(b92Var3.B0)) ? 3 : 0);
                            nf2 nf2Var3 = new nf2(bundle4);
                            nf2Var3.J0(b92Var3.C0);
                            b92Var3.presentFragment(nf2Var3);
                            break;
                        case 24:
                            ul6 ul6Var = new ul6(b92Var3.A0, 0, 0L);
                            nlb nlbVar7 = b92Var3.C0;
                            ul6Var.u0(nlbVar7, nlbVar7.exported_invite);
                            b92Var3.presentFragment(ul6Var);
                            break;
                        default:
                            if (!lc2.V(b92Var3.B0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", b92Var3.A0);
                                vc2 vc2Var = new vc2(bundle5);
                                nlb nlbVar8 = b92Var3.C0;
                                vc2Var.b = nlbVar8;
                                if (nlbVar8 != null) {
                                    if (vc2Var.a == null) {
                                        vc2Var.a = vc2Var.getMessagesController().O0(Long.valueOf(vc2Var.c));
                                    }
                                    vc2Var.d = new ArrayList();
                                    fob fobVar = nlbVar8.available_reactions;
                                    if (fobVar instanceof gob) {
                                        vc2Var.w = (byte) 0;
                                    } else if (fobVar instanceof hob) {
                                        vc2Var.w = (byte) 2;
                                    } else if (fobVar instanceof iob) {
                                        iob iobVar = (iob) fobVar;
                                        while (r9 < iobVar.reactions.size()) {
                                            if (iobVar.reactions.get(r9) instanceof eqc) {
                                                vc2Var.d.add(((eqc) iobVar.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        vc2Var.w = (byte) 1;
                                    }
                                }
                                b92Var3.presentFragment(vc2Var);
                                break;
                            } else {
                                b92Var3.presentFragment(new m82(b92Var3.A0, b92Var3.C0));
                                break;
                            }
                    }
                }
            });
            if (lc2.y(28, b92Var.B0)) {
            }
            wre wreVar212 = new wre(context2);
            b92Var.b0 = wreVar212;
            fwe.Q(wreVar212, eve.L0(z3), bweVar, fwe.M(i11));
            final byte b162 = 2;
            b92Var.b0.setOnClickListener(new View.OnClickListener(b92Var) { // from class: n82
                public final /* synthetic */ b92 b;

                {
                    this.b = b92Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b32 = b162;
                    vo5 vo5Var = null;
                    byte b42 = 4;
                    b92 b92Var3 = this.b;
                    switch (b32) {
                        case 0:
                            Bundle h = s98.h(9, "chatMode");
                            h.putLong("chat_id", b92Var3.A0);
                            h.putLong("welcome_messages_chat_id", b92Var3.A0);
                            b92Var3.presentFragment(new ku1(h));
                            break;
                        case 1:
                            x82 x82Var = b92Var3.V0;
                            long j32 = b92Var3.G0;
                            if (!b92Var3.s.g()) {
                                w8d b22 = j32 == 0 ? null : b92Var3.getMessagesController().b2(Long.valueOf(j32));
                                if (b22 == null) {
                                    jlb O0 = b92Var3.getMessagesController().O0(Long.valueOf(b92Var3.A0));
                                    cob cobVar = O0.photo;
                                    if (cobVar != null && cobVar.photo_big != null) {
                                        PhotoViewer.s0().U1(null, b92Var3, null);
                                        cob cobVar2 = O0.photo;
                                        int i92 = cobVar2.dc_id;
                                        if (i92 != 0) {
                                            cobVar2.photo_big.dc_id = i92;
                                        }
                                        nlb nlbVar42 = b92Var3.C0;
                                        if (nlbVar42 != null) {
                                            TLRPC.Photo photo = nlbVar42.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                vo5Var = vo5.i(b92Var3.C0.chat_photo.video_sizes.get(0), b92Var3.C0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.s0().n1(null, O0.photo.photo_big, null, vo5Var, null, null, null, 0, x82Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    u9d u9dVar = b22.photo;
                                    if (u9dVar != null && u9dVar.photo_big != null) {
                                        PhotoViewer.s0().U1(null, b92Var3, null);
                                        u9d u9dVar2 = b22.photo;
                                        int i102 = u9dVar2.dc_id;
                                        if (i102 != 0) {
                                            u9dVar2.photo_big.dc_id = i102;
                                        }
                                        PhotoViewer.s0().n1(null, b22.photo.photo_big, null, null, null, null, null, 0, x82Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", b92Var3.A0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            nf2 nf2Var = new nf2(bundle);
                            nf2Var.J0(b92Var3.C0);
                            b92Var3.presentFragment(nf2Var);
                            break;
                        case 3:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", b92Var3.A0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            nf2 nf2Var2 = new nf2(bundle2);
                            nf2Var2.J0(b92Var3.C0);
                            b92Var3.presentFragment(nf2Var2);
                            break;
                        case 4:
                            b92Var3.presentFragment(new sv0(b92Var3.A0));
                            break;
                        case 5:
                            b92Var3.presentFragment(new gh1(-b92Var3.A0));
                            break;
                        case 6:
                            b92Var3.presentFragment(new pg1(b92Var3.B0));
                            break;
                        case 7:
                            b92Var3.presentFragment(tza.k0(false, b92Var3.B0));
                            break;
                        case 8:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", b92Var3.G0);
                            b92Var3.presentFragment(new sf1(bundle3));
                            break;
                        case 9:
                            b92Var3.presentFragment(new fc(b92Var3.G0));
                            break;
                        case 10:
                            i4h.u(view.getContext(), "https://t.me/BotFather?start=" + b92.k0(b92Var3.H0) + "-intro");
                            break;
                        case 11:
                            i4h.u(view.getContext(), "https://t.me/BotFather?start=" + b92.k0(b92Var3.H0) + "-commands");
                            break;
                        case 12:
                            b92Var3.v0();
                            break;
                        case 13:
                            i4h.u(view.getContext(), "https://t.me/BotFather?start=" + b92.k0(b92Var3.H0));
                            break;
                        case 14:
                            b92Var3.p0();
                            break;
                        case 15:
                            b92 b92Var4 = this.b;
                            sk.r(b92Var4, false, b92Var4.B0, null, false, true, true, false, new t82(b92Var4, (byte) 5));
                            break;
                        case 16:
                            if (pm.L1(b92Var3)) {
                                qe6 qe6Var = new qe6(4);
                                qe6Var.p0 = -b92Var3.A0;
                                nlb nlbVar5 = b92Var3.C0;
                                if (nlbVar5 != null) {
                                    ykb ykbVar = nlbVar5.location;
                                    if (ykbVar instanceof zkb) {
                                        qe6Var.L0 = (zkb) ykbVar;
                                    }
                                }
                                qe6Var.P0 = new t82(b92Var3, (byte) 7);
                                b92Var3.presentFragment(qe6Var);
                                break;
                            }
                            break;
                        case 17:
                            long j42 = b92Var3.A0;
                            wre wreVar72 = b92Var3.L;
                            m92 m92Var = new m92(j42, wreVar72 != null && wreVar72.getVisibility() == 0);
                            nlb nlbVar6 = b92Var3.C0;
                            m92Var.c0 = nlbVar6;
                            if (nlbVar6 != null) {
                                cvb cvbVar = nlbVar6.exported_invite;
                                if (cvbVar != null) {
                                    m92Var.p0 = cvbVar;
                                } else {
                                    m92Var.j0(false);
                                }
                            }
                            b92Var3.presentFragment(m92Var);
                            break;
                        case 18:
                            m92 m92Var2 = new m92(b92Var3.A0, false);
                            m92Var2.u0 = true;
                            b92Var3.presentFragment(m92Var2);
                            break;
                        case 19:
                            long j5 = b92Var3.A0;
                            ba2 ba2Var = new ba2(null);
                            ba2Var.w = new ArrayList();
                            ba2Var.S = false;
                            ba2Var.T = false;
                            ba2Var.I = j5;
                            jlb O02 = ba2Var.getMessagesController().O0(Long.valueOf(j5));
                            ba2Var.f = O02;
                            ba2Var.s = lc2.T(O02) && !ba2Var.f.megagroup;
                            ba2Var.h = b92Var3.C0;
                            b92Var3.presentFragment(ba2Var);
                            break;
                        case 20:
                            ql8 ql8Var = new ql8(b92Var3.A0);
                            ql8Var.s = new t82(b92Var3, b42);
                            b92Var3.presentFragment(ql8Var);
                            break;
                        case 21:
                            b92Var3.l0();
                            break;
                        case 22:
                            de5 de5Var = new de5(-b92Var3.B0.id);
                            de5Var.c = b92Var3.Q0;
                            de5Var.p0 = b92Var3;
                            b92Var3.presentFragment(de5Var);
                            break;
                        case 23:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", b92Var3.A0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(b92Var3.N0 || b92Var3.B0.gigagroup) || lc2.Y(b92Var3.B0)) ? 3 : 0);
                            nf2 nf2Var3 = new nf2(bundle4);
                            nf2Var3.J0(b92Var3.C0);
                            b92Var3.presentFragment(nf2Var3);
                            break;
                        case 24:
                            ul6 ul6Var = new ul6(b92Var3.A0, 0, 0L);
                            nlb nlbVar7 = b92Var3.C0;
                            ul6Var.u0(nlbVar7, nlbVar7.exported_invite);
                            b92Var3.presentFragment(ul6Var);
                            break;
                        default:
                            if (!lc2.V(b92Var3.B0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", b92Var3.A0);
                                vc2 vc2Var = new vc2(bundle5);
                                nlb nlbVar8 = b92Var3.C0;
                                vc2Var.b = nlbVar8;
                                if (nlbVar8 != null) {
                                    if (vc2Var.a == null) {
                                        vc2Var.a = vc2Var.getMessagesController().O0(Long.valueOf(vc2Var.c));
                                    }
                                    vc2Var.d = new ArrayList();
                                    fob fobVar = nlbVar8.available_reactions;
                                    if (fobVar instanceof gob) {
                                        vc2Var.w = (byte) 0;
                                    } else if (fobVar instanceof hob) {
                                        vc2Var.w = (byte) 2;
                                    } else if (fobVar instanceof iob) {
                                        iob iobVar = (iob) fobVar;
                                        while (r9 < iobVar.reactions.size()) {
                                            if (iobVar.reactions.get(r9) instanceof eqc) {
                                                vc2Var.d.add(((eqc) iobVar.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        vc2Var.w = (byte) 1;
                                    }
                                }
                                b92Var3.presentFragment(vc2Var);
                                break;
                            } else {
                                b92Var3.presentFragment(new m82(b92Var3.A0, b92Var3.C0));
                                break;
                            }
                    }
                }
            });
            wre wreVar222 = new wre(context2);
            b92Var.Y = wreVar222;
            fwe.Q(wreVar222, eve.L0(z3), bweVar, fwe.M(i11));
            final byte b172 = 3;
            b92Var.Y.setOnClickListener(new View.OnClickListener(b92Var) { // from class: n82
                public final /* synthetic */ b92 b;

                {
                    this.b = b92Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b32 = b172;
                    vo5 vo5Var = null;
                    byte b42 = 4;
                    b92 b92Var3 = this.b;
                    switch (b32) {
                        case 0:
                            Bundle h = s98.h(9, "chatMode");
                            h.putLong("chat_id", b92Var3.A0);
                            h.putLong("welcome_messages_chat_id", b92Var3.A0);
                            b92Var3.presentFragment(new ku1(h));
                            break;
                        case 1:
                            x82 x82Var = b92Var3.V0;
                            long j32 = b92Var3.G0;
                            if (!b92Var3.s.g()) {
                                w8d b22 = j32 == 0 ? null : b92Var3.getMessagesController().b2(Long.valueOf(j32));
                                if (b22 == null) {
                                    jlb O0 = b92Var3.getMessagesController().O0(Long.valueOf(b92Var3.A0));
                                    cob cobVar = O0.photo;
                                    if (cobVar != null && cobVar.photo_big != null) {
                                        PhotoViewer.s0().U1(null, b92Var3, null);
                                        cob cobVar2 = O0.photo;
                                        int i92 = cobVar2.dc_id;
                                        if (i92 != 0) {
                                            cobVar2.photo_big.dc_id = i92;
                                        }
                                        nlb nlbVar42 = b92Var3.C0;
                                        if (nlbVar42 != null) {
                                            TLRPC.Photo photo = nlbVar42.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                vo5Var = vo5.i(b92Var3.C0.chat_photo.video_sizes.get(0), b92Var3.C0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.s0().n1(null, O0.photo.photo_big, null, vo5Var, null, null, null, 0, x82Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    u9d u9dVar = b22.photo;
                                    if (u9dVar != null && u9dVar.photo_big != null) {
                                        PhotoViewer.s0().U1(null, b92Var3, null);
                                        u9d u9dVar2 = b22.photo;
                                        int i102 = u9dVar2.dc_id;
                                        if (i102 != 0) {
                                            u9dVar2.photo_big.dc_id = i102;
                                        }
                                        PhotoViewer.s0().n1(null, b22.photo.photo_big, null, null, null, null, null, 0, x82Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", b92Var3.A0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            nf2 nf2Var = new nf2(bundle);
                            nf2Var.J0(b92Var3.C0);
                            b92Var3.presentFragment(nf2Var);
                            break;
                        case 3:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", b92Var3.A0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            nf2 nf2Var2 = new nf2(bundle2);
                            nf2Var2.J0(b92Var3.C0);
                            b92Var3.presentFragment(nf2Var2);
                            break;
                        case 4:
                            b92Var3.presentFragment(new sv0(b92Var3.A0));
                            break;
                        case 5:
                            b92Var3.presentFragment(new gh1(-b92Var3.A0));
                            break;
                        case 6:
                            b92Var3.presentFragment(new pg1(b92Var3.B0));
                            break;
                        case 7:
                            b92Var3.presentFragment(tza.k0(false, b92Var3.B0));
                            break;
                        case 8:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", b92Var3.G0);
                            b92Var3.presentFragment(new sf1(bundle3));
                            break;
                        case 9:
                            b92Var3.presentFragment(new fc(b92Var3.G0));
                            break;
                        case 10:
                            i4h.u(view.getContext(), "https://t.me/BotFather?start=" + b92.k0(b92Var3.H0) + "-intro");
                            break;
                        case 11:
                            i4h.u(view.getContext(), "https://t.me/BotFather?start=" + b92.k0(b92Var3.H0) + "-commands");
                            break;
                        case 12:
                            b92Var3.v0();
                            break;
                        case 13:
                            i4h.u(view.getContext(), "https://t.me/BotFather?start=" + b92.k0(b92Var3.H0));
                            break;
                        case 14:
                            b92Var3.p0();
                            break;
                        case 15:
                            b92 b92Var4 = this.b;
                            sk.r(b92Var4, false, b92Var4.B0, null, false, true, true, false, new t82(b92Var4, (byte) 5));
                            break;
                        case 16:
                            if (pm.L1(b92Var3)) {
                                qe6 qe6Var = new qe6(4);
                                qe6Var.p0 = -b92Var3.A0;
                                nlb nlbVar5 = b92Var3.C0;
                                if (nlbVar5 != null) {
                                    ykb ykbVar = nlbVar5.location;
                                    if (ykbVar instanceof zkb) {
                                        qe6Var.L0 = (zkb) ykbVar;
                                    }
                                }
                                qe6Var.P0 = new t82(b92Var3, (byte) 7);
                                b92Var3.presentFragment(qe6Var);
                                break;
                            }
                            break;
                        case 17:
                            long j42 = b92Var3.A0;
                            wre wreVar72 = b92Var3.L;
                            m92 m92Var = new m92(j42, wreVar72 != null && wreVar72.getVisibility() == 0);
                            nlb nlbVar6 = b92Var3.C0;
                            m92Var.c0 = nlbVar6;
                            if (nlbVar6 != null) {
                                cvb cvbVar = nlbVar6.exported_invite;
                                if (cvbVar != null) {
                                    m92Var.p0 = cvbVar;
                                } else {
                                    m92Var.j0(false);
                                }
                            }
                            b92Var3.presentFragment(m92Var);
                            break;
                        case 18:
                            m92 m92Var2 = new m92(b92Var3.A0, false);
                            m92Var2.u0 = true;
                            b92Var3.presentFragment(m92Var2);
                            break;
                        case 19:
                            long j5 = b92Var3.A0;
                            ba2 ba2Var = new ba2(null);
                            ba2Var.w = new ArrayList();
                            ba2Var.S = false;
                            ba2Var.T = false;
                            ba2Var.I = j5;
                            jlb O02 = ba2Var.getMessagesController().O0(Long.valueOf(j5));
                            ba2Var.f = O02;
                            ba2Var.s = lc2.T(O02) && !ba2Var.f.megagroup;
                            ba2Var.h = b92Var3.C0;
                            b92Var3.presentFragment(ba2Var);
                            break;
                        case 20:
                            ql8 ql8Var = new ql8(b92Var3.A0);
                            ql8Var.s = new t82(b92Var3, b42);
                            b92Var3.presentFragment(ql8Var);
                            break;
                        case 21:
                            b92Var3.l0();
                            break;
                        case 22:
                            de5 de5Var = new de5(-b92Var3.B0.id);
                            de5Var.c = b92Var3.Q0;
                            de5Var.p0 = b92Var3;
                            b92Var3.presentFragment(de5Var);
                            break;
                        case 23:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", b92Var3.A0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(b92Var3.N0 || b92Var3.B0.gigagroup) || lc2.Y(b92Var3.B0)) ? 3 : 0);
                            nf2 nf2Var3 = new nf2(bundle4);
                            nf2Var3.J0(b92Var3.C0);
                            b92Var3.presentFragment(nf2Var3);
                            break;
                        case 24:
                            ul6 ul6Var = new ul6(b92Var3.A0, 0, 0L);
                            nlb nlbVar7 = b92Var3.C0;
                            ul6Var.u0(nlbVar7, nlbVar7.exported_invite);
                            b92Var3.presentFragment(ul6Var);
                            break;
                        default:
                            if (!lc2.V(b92Var3.B0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", b92Var3.A0);
                                vc2 vc2Var = new vc2(bundle5);
                                nlb nlbVar8 = b92Var3.C0;
                                vc2Var.b = nlbVar8;
                                if (nlbVar8 != null) {
                                    if (vc2Var.a == null) {
                                        vc2Var.a = vc2Var.getMessagesController().O0(Long.valueOf(vc2Var.c));
                                    }
                                    vc2Var.d = new ArrayList();
                                    fob fobVar = nlbVar8.available_reactions;
                                    if (fobVar instanceof gob) {
                                        vc2Var.w = (byte) 0;
                                    } else if (fobVar instanceof hob) {
                                        vc2Var.w = (byte) 2;
                                    } else if (fobVar instanceof iob) {
                                        iob iobVar = (iob) fobVar;
                                        while (r9 < iobVar.reactions.size()) {
                                            if (iobVar.reactions.get(r9) instanceof eqc) {
                                                vc2Var.d.add(((eqc) iobVar.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        vc2Var.w = (byte) 1;
                                    }
                                }
                                b92Var3.presentFragment(vc2Var);
                                break;
                            } else {
                                b92Var3.presentFragment(new m82(b92Var3.A0, b92Var3.C0));
                                break;
                            }
                    }
                }
            });
            if (!lc2.V(b92Var.B0)) {
            }
            wre wreVar242 = new wre(context2);
            b92Var.e0 = wreVar242;
            wreVar242.o(R.drawable.menu_feature_premium, h0(md6.L0(2131752408)), false);
            fwe.Q(b92Var.e0, eve.L0(false), bweVar, fwe.M(i11));
            final byte b192 = 5;
            b92Var.e0.setOnClickListener(new View.OnClickListener(b92Var) { // from class: n82
                public final /* synthetic */ b92 b;

                {
                    this.b = b92Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b32 = b192;
                    vo5 vo5Var = null;
                    byte b42 = 4;
                    b92 b92Var3 = this.b;
                    switch (b32) {
                        case 0:
                            Bundle h = s98.h(9, "chatMode");
                            h.putLong("chat_id", b92Var3.A0);
                            h.putLong("welcome_messages_chat_id", b92Var3.A0);
                            b92Var3.presentFragment(new ku1(h));
                            break;
                        case 1:
                            x82 x82Var = b92Var3.V0;
                            long j32 = b92Var3.G0;
                            if (!b92Var3.s.g()) {
                                w8d b22 = j32 == 0 ? null : b92Var3.getMessagesController().b2(Long.valueOf(j32));
                                if (b22 == null) {
                                    jlb O0 = b92Var3.getMessagesController().O0(Long.valueOf(b92Var3.A0));
                                    cob cobVar = O0.photo;
                                    if (cobVar != null && cobVar.photo_big != null) {
                                        PhotoViewer.s0().U1(null, b92Var3, null);
                                        cob cobVar2 = O0.photo;
                                        int i92 = cobVar2.dc_id;
                                        if (i92 != 0) {
                                            cobVar2.photo_big.dc_id = i92;
                                        }
                                        nlb nlbVar42 = b92Var3.C0;
                                        if (nlbVar42 != null) {
                                            TLRPC.Photo photo = nlbVar42.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                vo5Var = vo5.i(b92Var3.C0.chat_photo.video_sizes.get(0), b92Var3.C0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.s0().n1(null, O0.photo.photo_big, null, vo5Var, null, null, null, 0, x82Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    u9d u9dVar = b22.photo;
                                    if (u9dVar != null && u9dVar.photo_big != null) {
                                        PhotoViewer.s0().U1(null, b92Var3, null);
                                        u9d u9dVar2 = b22.photo;
                                        int i102 = u9dVar2.dc_id;
                                        if (i102 != 0) {
                                            u9dVar2.photo_big.dc_id = i102;
                                        }
                                        PhotoViewer.s0().n1(null, b22.photo.photo_big, null, null, null, null, null, 0, x82Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", b92Var3.A0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            nf2 nf2Var = new nf2(bundle);
                            nf2Var.J0(b92Var3.C0);
                            b92Var3.presentFragment(nf2Var);
                            break;
                        case 3:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", b92Var3.A0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            nf2 nf2Var2 = new nf2(bundle2);
                            nf2Var2.J0(b92Var3.C0);
                            b92Var3.presentFragment(nf2Var2);
                            break;
                        case 4:
                            b92Var3.presentFragment(new sv0(b92Var3.A0));
                            break;
                        case 5:
                            b92Var3.presentFragment(new gh1(-b92Var3.A0));
                            break;
                        case 6:
                            b92Var3.presentFragment(new pg1(b92Var3.B0));
                            break;
                        case 7:
                            b92Var3.presentFragment(tza.k0(false, b92Var3.B0));
                            break;
                        case 8:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", b92Var3.G0);
                            b92Var3.presentFragment(new sf1(bundle3));
                            break;
                        case 9:
                            b92Var3.presentFragment(new fc(b92Var3.G0));
                            break;
                        case 10:
                            i4h.u(view.getContext(), "https://t.me/BotFather?start=" + b92.k0(b92Var3.H0) + "-intro");
                            break;
                        case 11:
                            i4h.u(view.getContext(), "https://t.me/BotFather?start=" + b92.k0(b92Var3.H0) + "-commands");
                            break;
                        case 12:
                            b92Var3.v0();
                            break;
                        case 13:
                            i4h.u(view.getContext(), "https://t.me/BotFather?start=" + b92.k0(b92Var3.H0));
                            break;
                        case 14:
                            b92Var3.p0();
                            break;
                        case 15:
                            b92 b92Var4 = this.b;
                            sk.r(b92Var4, false, b92Var4.B0, null, false, true, true, false, new t82(b92Var4, (byte) 5));
                            break;
                        case 16:
                            if (pm.L1(b92Var3)) {
                                qe6 qe6Var = new qe6(4);
                                qe6Var.p0 = -b92Var3.A0;
                                nlb nlbVar5 = b92Var3.C0;
                                if (nlbVar5 != null) {
                                    ykb ykbVar = nlbVar5.location;
                                    if (ykbVar instanceof zkb) {
                                        qe6Var.L0 = (zkb) ykbVar;
                                    }
                                }
                                qe6Var.P0 = new t82(b92Var3, (byte) 7);
                                b92Var3.presentFragment(qe6Var);
                                break;
                            }
                            break;
                        case 17:
                            long j42 = b92Var3.A0;
                            wre wreVar72 = b92Var3.L;
                            m92 m92Var = new m92(j42, wreVar72 != null && wreVar72.getVisibility() == 0);
                            nlb nlbVar6 = b92Var3.C0;
                            m92Var.c0 = nlbVar6;
                            if (nlbVar6 != null) {
                                cvb cvbVar = nlbVar6.exported_invite;
                                if (cvbVar != null) {
                                    m92Var.p0 = cvbVar;
                                } else {
                                    m92Var.j0(false);
                                }
                            }
                            b92Var3.presentFragment(m92Var);
                            break;
                        case 18:
                            m92 m92Var2 = new m92(b92Var3.A0, false);
                            m92Var2.u0 = true;
                            b92Var3.presentFragment(m92Var2);
                            break;
                        case 19:
                            long j5 = b92Var3.A0;
                            ba2 ba2Var = new ba2(null);
                            ba2Var.w = new ArrayList();
                            ba2Var.S = false;
                            ba2Var.T = false;
                            ba2Var.I = j5;
                            jlb O02 = ba2Var.getMessagesController().O0(Long.valueOf(j5));
                            ba2Var.f = O02;
                            ba2Var.s = lc2.T(O02) && !ba2Var.f.megagroup;
                            ba2Var.h = b92Var3.C0;
                            b92Var3.presentFragment(ba2Var);
                            break;
                        case 20:
                            ql8 ql8Var = new ql8(b92Var3.A0);
                            ql8Var.s = new t82(b92Var3, b42);
                            b92Var3.presentFragment(ql8Var);
                            break;
                        case 21:
                            b92Var3.l0();
                            break;
                        case 22:
                            de5 de5Var = new de5(-b92Var3.B0.id);
                            de5Var.c = b92Var3.Q0;
                            de5Var.p0 = b92Var3;
                            b92Var3.presentFragment(de5Var);
                            break;
                        case 23:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", b92Var3.A0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(b92Var3.N0 || b92Var3.B0.gigagroup) || lc2.Y(b92Var3.B0)) ? 3 : 0);
                            nf2 nf2Var3 = new nf2(bundle4);
                            nf2Var3.J0(b92Var3.C0);
                            b92Var3.presentFragment(nf2Var3);
                            break;
                        case 24:
                            ul6 ul6Var = new ul6(b92Var3.A0, 0, 0L);
                            nlb nlbVar7 = b92Var3.C0;
                            ul6Var.u0(nlbVar7, nlbVar7.exported_invite);
                            b92Var3.presentFragment(ul6Var);
                            break;
                        default:
                            if (!lc2.V(b92Var3.B0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", b92Var3.A0);
                                vc2 vc2Var = new vc2(bundle5);
                                nlb nlbVar8 = b92Var3.C0;
                                vc2Var.b = nlbVar8;
                                if (nlbVar8 != null) {
                                    if (vc2Var.a == null) {
                                        vc2Var.a = vc2Var.getMessagesController().O0(Long.valueOf(vc2Var.c));
                                    }
                                    vc2Var.d = new ArrayList();
                                    fob fobVar = nlbVar8.available_reactions;
                                    if (fobVar instanceof gob) {
                                        vc2Var.w = (byte) 0;
                                    } else if (fobVar instanceof hob) {
                                        vc2Var.w = (byte) 2;
                                    } else if (fobVar instanceof iob) {
                                        iob iobVar = (iob) fobVar;
                                        while (r9 < iobVar.reactions.size()) {
                                            if (iobVar.reactions.get(r9) instanceof eqc) {
                                                vc2Var.d.add(((eqc) iobVar.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        vc2Var.w = (byte) 1;
                                    }
                                }
                                b92Var3.presentFragment(vc2Var);
                                break;
                            } else {
                                b92Var3.presentFragment(new m82(b92Var3.A0, b92Var3.C0));
                                break;
                            }
                    }
                }
            });
            b92Var.e0.setVisibility(8);
            if (!lc2.T(b92Var.B0)) {
            }
            wre wreVar252 = new wre(context2);
            b92Var.d0 = wreVar252;
            wreVar252.o(R.drawable.msg_log, md6.L0(2131751002), false);
            fwe.Q(b92Var.d0, eve.L0(false), bweVar, fwe.M(i11));
            final byte b202 = 6;
            b92Var.d0.setOnClickListener(new View.OnClickListener(b92Var) { // from class: n82
                public final /* synthetic */ b92 b;

                {
                    this.b = b92Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b32 = b202;
                    vo5 vo5Var = null;
                    byte b42 = 4;
                    b92 b92Var3 = this.b;
                    switch (b32) {
                        case 0:
                            Bundle h = s98.h(9, "chatMode");
                            h.putLong("chat_id", b92Var3.A0);
                            h.putLong("welcome_messages_chat_id", b92Var3.A0);
                            b92Var3.presentFragment(new ku1(h));
                            break;
                        case 1:
                            x82 x82Var = b92Var3.V0;
                            long j32 = b92Var3.G0;
                            if (!b92Var3.s.g()) {
                                w8d b22 = j32 == 0 ? null : b92Var3.getMessagesController().b2(Long.valueOf(j32));
                                if (b22 == null) {
                                    jlb O0 = b92Var3.getMessagesController().O0(Long.valueOf(b92Var3.A0));
                                    cob cobVar = O0.photo;
                                    if (cobVar != null && cobVar.photo_big != null) {
                                        PhotoViewer.s0().U1(null, b92Var3, null);
                                        cob cobVar2 = O0.photo;
                                        int i92 = cobVar2.dc_id;
                                        if (i92 != 0) {
                                            cobVar2.photo_big.dc_id = i92;
                                        }
                                        nlb nlbVar42 = b92Var3.C0;
                                        if (nlbVar42 != null) {
                                            TLRPC.Photo photo = nlbVar42.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                vo5Var = vo5.i(b92Var3.C0.chat_photo.video_sizes.get(0), b92Var3.C0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.s0().n1(null, O0.photo.photo_big, null, vo5Var, null, null, null, 0, x82Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    u9d u9dVar = b22.photo;
                                    if (u9dVar != null && u9dVar.photo_big != null) {
                                        PhotoViewer.s0().U1(null, b92Var3, null);
                                        u9d u9dVar2 = b22.photo;
                                        int i102 = u9dVar2.dc_id;
                                        if (i102 != 0) {
                                            u9dVar2.photo_big.dc_id = i102;
                                        }
                                        PhotoViewer.s0().n1(null, b22.photo.photo_big, null, null, null, null, null, 0, x82Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", b92Var3.A0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            nf2 nf2Var = new nf2(bundle);
                            nf2Var.J0(b92Var3.C0);
                            b92Var3.presentFragment(nf2Var);
                            break;
                        case 3:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", b92Var3.A0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            nf2 nf2Var2 = new nf2(bundle2);
                            nf2Var2.J0(b92Var3.C0);
                            b92Var3.presentFragment(nf2Var2);
                            break;
                        case 4:
                            b92Var3.presentFragment(new sv0(b92Var3.A0));
                            break;
                        case 5:
                            b92Var3.presentFragment(new gh1(-b92Var3.A0));
                            break;
                        case 6:
                            b92Var3.presentFragment(new pg1(b92Var3.B0));
                            break;
                        case 7:
                            b92Var3.presentFragment(tza.k0(false, b92Var3.B0));
                            break;
                        case 8:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", b92Var3.G0);
                            b92Var3.presentFragment(new sf1(bundle3));
                            break;
                        case 9:
                            b92Var3.presentFragment(new fc(b92Var3.G0));
                            break;
                        case 10:
                            i4h.u(view.getContext(), "https://t.me/BotFather?start=" + b92.k0(b92Var3.H0) + "-intro");
                            break;
                        case 11:
                            i4h.u(view.getContext(), "https://t.me/BotFather?start=" + b92.k0(b92Var3.H0) + "-commands");
                            break;
                        case 12:
                            b92Var3.v0();
                            break;
                        case 13:
                            i4h.u(view.getContext(), "https://t.me/BotFather?start=" + b92.k0(b92Var3.H0));
                            break;
                        case 14:
                            b92Var3.p0();
                            break;
                        case 15:
                            b92 b92Var4 = this.b;
                            sk.r(b92Var4, false, b92Var4.B0, null, false, true, true, false, new t82(b92Var4, (byte) 5));
                            break;
                        case 16:
                            if (pm.L1(b92Var3)) {
                                qe6 qe6Var = new qe6(4);
                                qe6Var.p0 = -b92Var3.A0;
                                nlb nlbVar5 = b92Var3.C0;
                                if (nlbVar5 != null) {
                                    ykb ykbVar = nlbVar5.location;
                                    if (ykbVar instanceof zkb) {
                                        qe6Var.L0 = (zkb) ykbVar;
                                    }
                                }
                                qe6Var.P0 = new t82(b92Var3, (byte) 7);
                                b92Var3.presentFragment(qe6Var);
                                break;
                            }
                            break;
                        case 17:
                            long j42 = b92Var3.A0;
                            wre wreVar72 = b92Var3.L;
                            m92 m92Var = new m92(j42, wreVar72 != null && wreVar72.getVisibility() == 0);
                            nlb nlbVar6 = b92Var3.C0;
                            m92Var.c0 = nlbVar6;
                            if (nlbVar6 != null) {
                                cvb cvbVar = nlbVar6.exported_invite;
                                if (cvbVar != null) {
                                    m92Var.p0 = cvbVar;
                                } else {
                                    m92Var.j0(false);
                                }
                            }
                            b92Var3.presentFragment(m92Var);
                            break;
                        case 18:
                            m92 m92Var2 = new m92(b92Var3.A0, false);
                            m92Var2.u0 = true;
                            b92Var3.presentFragment(m92Var2);
                            break;
                        case 19:
                            long j5 = b92Var3.A0;
                            ba2 ba2Var = new ba2(null);
                            ba2Var.w = new ArrayList();
                            ba2Var.S = false;
                            ba2Var.T = false;
                            ba2Var.I = j5;
                            jlb O02 = ba2Var.getMessagesController().O0(Long.valueOf(j5));
                            ba2Var.f = O02;
                            ba2Var.s = lc2.T(O02) && !ba2Var.f.megagroup;
                            ba2Var.h = b92Var3.C0;
                            b92Var3.presentFragment(ba2Var);
                            break;
                        case 20:
                            ql8 ql8Var = new ql8(b92Var3.A0);
                            ql8Var.s = new t82(b92Var3, b42);
                            b92Var3.presentFragment(ql8Var);
                            break;
                        case 21:
                            b92Var3.l0();
                            break;
                        case 22:
                            de5 de5Var = new de5(-b92Var3.B0.id);
                            de5Var.c = b92Var3.Q0;
                            de5Var.p0 = b92Var3;
                            b92Var3.presentFragment(de5Var);
                            break;
                        case 23:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", b92Var3.A0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(b92Var3.N0 || b92Var3.B0.gigagroup) || lc2.Y(b92Var3.B0)) ? 3 : 0);
                            nf2 nf2Var3 = new nf2(bundle4);
                            nf2Var3.J0(b92Var3.C0);
                            b92Var3.presentFragment(nf2Var3);
                            break;
                        case 24:
                            ul6 ul6Var = new ul6(b92Var3.A0, 0, 0L);
                            nlb nlbVar7 = b92Var3.C0;
                            ul6Var.u0(nlbVar7, nlbVar7.exported_invite);
                            b92Var3.presentFragment(ul6Var);
                            break;
                        default:
                            if (!lc2.V(b92Var3.B0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", b92Var3.A0);
                                vc2 vc2Var = new vc2(bundle5);
                                nlb nlbVar8 = b92Var3.C0;
                                vc2Var.b = nlbVar8;
                                if (nlbVar8 != null) {
                                    if (vc2Var.a == null) {
                                        vc2Var.a = vc2Var.getMessagesController().O0(Long.valueOf(vc2Var.c));
                                    }
                                    vc2Var.d = new ArrayList();
                                    fob fobVar = nlbVar8.available_reactions;
                                    if (fobVar instanceof gob) {
                                        vc2Var.w = (byte) 0;
                                    } else if (fobVar instanceof hob) {
                                        vc2Var.w = (byte) 2;
                                    } else if (fobVar instanceof iob) {
                                        iob iobVar = (iob) fobVar;
                                        while (r9 < iobVar.reactions.size()) {
                                            if (iobVar.reactions.get(r9) instanceof eqc) {
                                                vc2Var.d.add(((eqc) iobVar.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        vc2Var.w = (byte) 1;
                                    }
                                }
                                b92Var3.presentFragment(vc2Var);
                                break;
                            } else {
                                b92Var3.presentFragment(new m82(b92Var3.A0, b92Var3.C0));
                                break;
                            }
                    }
                }
            });
            if (lc2.R(b92Var.B0)) {
            }
            b92Var.W.addView(b92Var.T, f2i.o(-1, i2));
            wreVar = b92Var.j0;
            if (wreVar != null) {
            }
            if (!b92Var.N0) {
                b92Var.W.addView(b92Var.c0, f2i.o(-1, i2));
            }
            if (!b92Var.N0) {
            }
            b92Var.W.addView(b92Var.b0, f2i.o(-1, i2));
            b92Var.W.addView(b92Var.Y, f2i.o(-1, i2));
            wreVar2 = b92Var.Z;
            if (wreVar2 != null) {
                b92Var.W.addView(wreVar2, f2i.o(-1, i2));
            }
            if (b92Var.N0) {
            }
            if (b92Var.N0) {
            }
            i6 = -1;
            b92Var.W.addView(b92Var.c0, f2i.o(-1, i2));
            wreVar3 = b92Var.f0;
            if (wreVar3 != null) {
            }
            wreVar4 = b92Var.d0;
            if (wreVar4 != null) {
            }
            wreVar5 = b92Var.e0;
            if (wreVar5 != null) {
            }
            if (b92Var.e0 != null) {
                b92Var.e0.setVisibility(0);
            }
            wreVar6 = b92Var.d0;
            if (wreVar6 != null) {
            }
        }
        if (b92Var.H0 != null) {
            wre wreVar28 = new wre(context2);
            b92Var.p0 = wreVar28;
            km9 L02 = eve.L0(false);
            int i12 = eve.c6;
            fwe.Q(wreVar28, L02, bweVar, fwe.M(i12));
            b92Var.p0.setPrioritizeTitleOverValue(true);
            b92Var.W.addView(b92Var.p0, f2i.o(-1, i2));
            final byte b22 = 8;
            b92Var.p0.setOnClickListener(new View.OnClickListener(b92Var) { // from class: n82
                public final /* synthetic */ b92 b;

                {
                    this.b = b92Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b32 = b22;
                    vo5 vo5Var = null;
                    byte b42 = 4;
                    b92 b92Var3 = this.b;
                    switch (b32) {
                        case 0:
                            Bundle h = s98.h(9, "chatMode");
                            h.putLong("chat_id", b92Var3.A0);
                            h.putLong("welcome_messages_chat_id", b92Var3.A0);
                            b92Var3.presentFragment(new ku1(h));
                            break;
                        case 1:
                            x82 x82Var = b92Var3.V0;
                            long j32 = b92Var3.G0;
                            if (!b92Var3.s.g()) {
                                w8d b222 = j32 == 0 ? null : b92Var3.getMessagesController().b2(Long.valueOf(j32));
                                if (b222 == null) {
                                    jlb O0 = b92Var3.getMessagesController().O0(Long.valueOf(b92Var3.A0));
                                    cob cobVar = O0.photo;
                                    if (cobVar != null && cobVar.photo_big != null) {
                                        PhotoViewer.s0().U1(null, b92Var3, null);
                                        cob cobVar2 = O0.photo;
                                        int i92 = cobVar2.dc_id;
                                        if (i92 != 0) {
                                            cobVar2.photo_big.dc_id = i92;
                                        }
                                        nlb nlbVar42 = b92Var3.C0;
                                        if (nlbVar42 != null) {
                                            TLRPC.Photo photo = nlbVar42.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                vo5Var = vo5.i(b92Var3.C0.chat_photo.video_sizes.get(0), b92Var3.C0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.s0().n1(null, O0.photo.photo_big, null, vo5Var, null, null, null, 0, x82Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    u9d u9dVar = b222.photo;
                                    if (u9dVar != null && u9dVar.photo_big != null) {
                                        PhotoViewer.s0().U1(null, b92Var3, null);
                                        u9d u9dVar2 = b222.photo;
                                        int i102 = u9dVar2.dc_id;
                                        if (i102 != 0) {
                                            u9dVar2.photo_big.dc_id = i102;
                                        }
                                        PhotoViewer.s0().n1(null, b222.photo.photo_big, null, null, null, null, null, 0, x82Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", b92Var3.A0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            nf2 nf2Var = new nf2(bundle);
                            nf2Var.J0(b92Var3.C0);
                            b92Var3.presentFragment(nf2Var);
                            break;
                        case 3:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", b92Var3.A0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            nf2 nf2Var2 = new nf2(bundle2);
                            nf2Var2.J0(b92Var3.C0);
                            b92Var3.presentFragment(nf2Var2);
                            break;
                        case 4:
                            b92Var3.presentFragment(new sv0(b92Var3.A0));
                            break;
                        case 5:
                            b92Var3.presentFragment(new gh1(-b92Var3.A0));
                            break;
                        case 6:
                            b92Var3.presentFragment(new pg1(b92Var3.B0));
                            break;
                        case 7:
                            b92Var3.presentFragment(tza.k0(false, b92Var3.B0));
                            break;
                        case 8:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", b92Var3.G0);
                            b92Var3.presentFragment(new sf1(bundle3));
                            break;
                        case 9:
                            b92Var3.presentFragment(new fc(b92Var3.G0));
                            break;
                        case 10:
                            i4h.u(view.getContext(), "https://t.me/BotFather?start=" + b92.k0(b92Var3.H0) + "-intro");
                            break;
                        case 11:
                            i4h.u(view.getContext(), "https://t.me/BotFather?start=" + b92.k0(b92Var3.H0) + "-commands");
                            break;
                        case 12:
                            b92Var3.v0();
                            break;
                        case 13:
                            i4h.u(view.getContext(), "https://t.me/BotFather?start=" + b92.k0(b92Var3.H0));
                            break;
                        case 14:
                            b92Var3.p0();
                            break;
                        case 15:
                            b92 b92Var4 = this.b;
                            sk.r(b92Var4, false, b92Var4.B0, null, false, true, true, false, new t82(b92Var4, (byte) 5));
                            break;
                        case 16:
                            if (pm.L1(b92Var3)) {
                                qe6 qe6Var = new qe6(4);
                                qe6Var.p0 = -b92Var3.A0;
                                nlb nlbVar5 = b92Var3.C0;
                                if (nlbVar5 != null) {
                                    ykb ykbVar = nlbVar5.location;
                                    if (ykbVar instanceof zkb) {
                                        qe6Var.L0 = (zkb) ykbVar;
                                    }
                                }
                                qe6Var.P0 = new t82(b92Var3, (byte) 7);
                                b92Var3.presentFragment(qe6Var);
                                break;
                            }
                            break;
                        case 17:
                            long j42 = b92Var3.A0;
                            wre wreVar72 = b92Var3.L;
                            m92 m92Var = new m92(j42, wreVar72 != null && wreVar72.getVisibility() == 0);
                            nlb nlbVar6 = b92Var3.C0;
                            m92Var.c0 = nlbVar6;
                            if (nlbVar6 != null) {
                                cvb cvbVar = nlbVar6.exported_invite;
                                if (cvbVar != null) {
                                    m92Var.p0 = cvbVar;
                                } else {
                                    m92Var.j0(false);
                                }
                            }
                            b92Var3.presentFragment(m92Var);
                            break;
                        case 18:
                            m92 m92Var2 = new m92(b92Var3.A0, false);
                            m92Var2.u0 = true;
                            b92Var3.presentFragment(m92Var2);
                            break;
                        case 19:
                            long j5 = b92Var3.A0;
                            ba2 ba2Var = new ba2(null);
                            ba2Var.w = new ArrayList();
                            ba2Var.S = false;
                            ba2Var.T = false;
                            ba2Var.I = j5;
                            jlb O02 = ba2Var.getMessagesController().O0(Long.valueOf(j5));
                            ba2Var.f = O02;
                            ba2Var.s = lc2.T(O02) && !ba2Var.f.megagroup;
                            ba2Var.h = b92Var3.C0;
                            b92Var3.presentFragment(ba2Var);
                            break;
                        case 20:
                            ql8 ql8Var = new ql8(b92Var3.A0);
                            ql8Var.s = new t82(b92Var3, b42);
                            b92Var3.presentFragment(ql8Var);
                            break;
                        case 21:
                            b92Var3.l0();
                            break;
                        case 22:
                            de5 de5Var = new de5(-b92Var3.B0.id);
                            de5Var.c = b92Var3.Q0;
                            de5Var.p0 = b92Var3;
                            b92Var3.presentFragment(de5Var);
                            break;
                        case 23:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", b92Var3.A0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(b92Var3.N0 || b92Var3.B0.gigagroup) || lc2.Y(b92Var3.B0)) ? 3 : 0);
                            nf2 nf2Var3 = new nf2(bundle4);
                            nf2Var3.J0(b92Var3.C0);
                            b92Var3.presentFragment(nf2Var3);
                            break;
                        case 24:
                            ul6 ul6Var = new ul6(b92Var3.A0, 0, 0L);
                            nlb nlbVar7 = b92Var3.C0;
                            ul6Var.u0(nlbVar7, nlbVar7.exported_invite);
                            b92Var3.presentFragment(ul6Var);
                            break;
                        default:
                            if (!lc2.V(b92Var3.B0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", b92Var3.A0);
                                vc2 vc2Var = new vc2(bundle5);
                                nlb nlbVar8 = b92Var3.C0;
                                vc2Var.b = nlbVar8;
                                if (nlbVar8 != null) {
                                    if (vc2Var.a == null) {
                                        vc2Var.a = vc2Var.getMessagesController().O0(Long.valueOf(vc2Var.c));
                                    }
                                    vc2Var.d = new ArrayList();
                                    fob fobVar = nlbVar8.available_reactions;
                                    if (fobVar instanceof gob) {
                                        vc2Var.w = (byte) 0;
                                    } else if (fobVar instanceof hob) {
                                        vc2Var.w = (byte) 2;
                                    } else if (fobVar instanceof iob) {
                                        iob iobVar = (iob) fobVar;
                                        while (r9 < iobVar.reactions.size()) {
                                            if (iobVar.reactions.get(r9) instanceof eqc) {
                                                vc2Var.d.add(((eqc) iobVar.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        vc2Var.w = (byte) 1;
                                    }
                                }
                                b92Var3.presentFragment(vc2Var);
                                break;
                            } else {
                                b92Var3.presentFragment(new m82(b92Var3.A0, b92Var3.C0));
                                break;
                            }
                    }
                }
            });
            b92Var.E0();
            wre wreVar29 = new wre(context2);
            b92Var.s0 = wreVar29;
            fwe.Q(wreVar29, eve.L0(false), bweVar, fwe.M(i12));
            b92Var.s0.s(h0(md6.L0(2131754331)), "", R.drawable.msg_shareout, true);
            b92Var.W.addView(b92Var.s0, f2i.o(-1, i2));
            final byte b23 = 9;
            b92Var.s0.setOnClickListener(new View.OnClickListener(b92Var) { // from class: n82
                public final /* synthetic */ b92 b;

                {
                    this.b = b92Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b32 = b23;
                    vo5 vo5Var = null;
                    byte b42 = 4;
                    b92 b92Var3 = this.b;
                    switch (b32) {
                        case 0:
                            Bundle h = s98.h(9, "chatMode");
                            h.putLong("chat_id", b92Var3.A0);
                            h.putLong("welcome_messages_chat_id", b92Var3.A0);
                            b92Var3.presentFragment(new ku1(h));
                            break;
                        case 1:
                            x82 x82Var = b92Var3.V0;
                            long j32 = b92Var3.G0;
                            if (!b92Var3.s.g()) {
                                w8d b222 = j32 == 0 ? null : b92Var3.getMessagesController().b2(Long.valueOf(j32));
                                if (b222 == null) {
                                    jlb O0 = b92Var3.getMessagesController().O0(Long.valueOf(b92Var3.A0));
                                    cob cobVar = O0.photo;
                                    if (cobVar != null && cobVar.photo_big != null) {
                                        PhotoViewer.s0().U1(null, b92Var3, null);
                                        cob cobVar2 = O0.photo;
                                        int i92 = cobVar2.dc_id;
                                        if (i92 != 0) {
                                            cobVar2.photo_big.dc_id = i92;
                                        }
                                        nlb nlbVar42 = b92Var3.C0;
                                        if (nlbVar42 != null) {
                                            TLRPC.Photo photo = nlbVar42.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                vo5Var = vo5.i(b92Var3.C0.chat_photo.video_sizes.get(0), b92Var3.C0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.s0().n1(null, O0.photo.photo_big, null, vo5Var, null, null, null, 0, x82Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    u9d u9dVar = b222.photo;
                                    if (u9dVar != null && u9dVar.photo_big != null) {
                                        PhotoViewer.s0().U1(null, b92Var3, null);
                                        u9d u9dVar2 = b222.photo;
                                        int i102 = u9dVar2.dc_id;
                                        if (i102 != 0) {
                                            u9dVar2.photo_big.dc_id = i102;
                                        }
                                        PhotoViewer.s0().n1(null, b222.photo.photo_big, null, null, null, null, null, 0, x82Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", b92Var3.A0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            nf2 nf2Var = new nf2(bundle);
                            nf2Var.J0(b92Var3.C0);
                            b92Var3.presentFragment(nf2Var);
                            break;
                        case 3:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", b92Var3.A0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            nf2 nf2Var2 = new nf2(bundle2);
                            nf2Var2.J0(b92Var3.C0);
                            b92Var3.presentFragment(nf2Var2);
                            break;
                        case 4:
                            b92Var3.presentFragment(new sv0(b92Var3.A0));
                            break;
                        case 5:
                            b92Var3.presentFragment(new gh1(-b92Var3.A0));
                            break;
                        case 6:
                            b92Var3.presentFragment(new pg1(b92Var3.B0));
                            break;
                        case 7:
                            b92Var3.presentFragment(tza.k0(false, b92Var3.B0));
                            break;
                        case 8:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", b92Var3.G0);
                            b92Var3.presentFragment(new sf1(bundle3));
                            break;
                        case 9:
                            b92Var3.presentFragment(new fc(b92Var3.G0));
                            break;
                        case 10:
                            i4h.u(view.getContext(), "https://t.me/BotFather?start=" + b92.k0(b92Var3.H0) + "-intro");
                            break;
                        case 11:
                            i4h.u(view.getContext(), "https://t.me/BotFather?start=" + b92.k0(b92Var3.H0) + "-commands");
                            break;
                        case 12:
                            b92Var3.v0();
                            break;
                        case 13:
                            i4h.u(view.getContext(), "https://t.me/BotFather?start=" + b92.k0(b92Var3.H0));
                            break;
                        case 14:
                            b92Var3.p0();
                            break;
                        case 15:
                            b92 b92Var4 = this.b;
                            sk.r(b92Var4, false, b92Var4.B0, null, false, true, true, false, new t82(b92Var4, (byte) 5));
                            break;
                        case 16:
                            if (pm.L1(b92Var3)) {
                                qe6 qe6Var = new qe6(4);
                                qe6Var.p0 = -b92Var3.A0;
                                nlb nlbVar5 = b92Var3.C0;
                                if (nlbVar5 != null) {
                                    ykb ykbVar = nlbVar5.location;
                                    if (ykbVar instanceof zkb) {
                                        qe6Var.L0 = (zkb) ykbVar;
                                    }
                                }
                                qe6Var.P0 = new t82(b92Var3, (byte) 7);
                                b92Var3.presentFragment(qe6Var);
                                break;
                            }
                            break;
                        case 17:
                            long j42 = b92Var3.A0;
                            wre wreVar72 = b92Var3.L;
                            m92 m92Var = new m92(j42, wreVar72 != null && wreVar72.getVisibility() == 0);
                            nlb nlbVar6 = b92Var3.C0;
                            m92Var.c0 = nlbVar6;
                            if (nlbVar6 != null) {
                                cvb cvbVar = nlbVar6.exported_invite;
                                if (cvbVar != null) {
                                    m92Var.p0 = cvbVar;
                                } else {
                                    m92Var.j0(false);
                                }
                            }
                            b92Var3.presentFragment(m92Var);
                            break;
                        case 18:
                            m92 m92Var2 = new m92(b92Var3.A0, false);
                            m92Var2.u0 = true;
                            b92Var3.presentFragment(m92Var2);
                            break;
                        case 19:
                            long j5 = b92Var3.A0;
                            ba2 ba2Var = new ba2(null);
                            ba2Var.w = new ArrayList();
                            ba2Var.S = false;
                            ba2Var.T = false;
                            ba2Var.I = j5;
                            jlb O02 = ba2Var.getMessagesController().O0(Long.valueOf(j5));
                            ba2Var.f = O02;
                            ba2Var.s = lc2.T(O02) && !ba2Var.f.megagroup;
                            ba2Var.h = b92Var3.C0;
                            b92Var3.presentFragment(ba2Var);
                            break;
                        case 20:
                            ql8 ql8Var = new ql8(b92Var3.A0);
                            ql8Var.s = new t82(b92Var3, b42);
                            b92Var3.presentFragment(ql8Var);
                            break;
                        case 21:
                            b92Var3.l0();
                            break;
                        case 22:
                            de5 de5Var = new de5(-b92Var3.B0.id);
                            de5Var.c = b92Var3.Q0;
                            de5Var.p0 = b92Var3;
                            b92Var3.presentFragment(de5Var);
                            break;
                        case 23:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", b92Var3.A0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(b92Var3.N0 || b92Var3.B0.gigagroup) || lc2.Y(b92Var3.B0)) ? 3 : 0);
                            nf2 nf2Var3 = new nf2(bundle4);
                            nf2Var3.J0(b92Var3.C0);
                            b92Var3.presentFragment(nf2Var3);
                            break;
                        case 24:
                            ul6 ul6Var = new ul6(b92Var3.A0, 0, 0L);
                            nlb nlbVar7 = b92Var3.C0;
                            ul6Var.u0(nlbVar7, nlbVar7.exported_invite);
                            b92Var3.presentFragment(ul6Var);
                            break;
                        default:
                            if (!lc2.V(b92Var3.B0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", b92Var3.A0);
                                vc2 vc2Var = new vc2(bundle5);
                                nlb nlbVar8 = b92Var3.C0;
                                vc2Var.b = nlbVar8;
                                if (nlbVar8 != null) {
                                    if (vc2Var.a == null) {
                                        vc2Var.a = vc2Var.getMessagesController().O0(Long.valueOf(vc2Var.c));
                                    }
                                    vc2Var.d = new ArrayList();
                                    fob fobVar = nlbVar8.available_reactions;
                                    if (fobVar instanceof gob) {
                                        vc2Var.w = (byte) 0;
                                    } else if (fobVar instanceof hob) {
                                        vc2Var.w = (byte) 2;
                                    } else if (fobVar instanceof iob) {
                                        iob iobVar = (iob) fobVar;
                                        while (r9 < iobVar.reactions.size()) {
                                            if (iobVar.reactions.get(r9) instanceof eqc) {
                                                vc2Var.d.add(((eqc) iobVar.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        vc2Var.w = (byte) 1;
                                    }
                                }
                                b92Var3.presentFragment(vc2Var);
                                break;
                            } else {
                                b92Var3.presentFragment(new m82(b92Var3.A0, b92Var3.C0));
                                break;
                            }
                    }
                }
            });
            b92Var.s0.h(45, b92Var.I0 == null, false);
            x8d x8dVar = b92Var.I0;
            if (x8dVar != null) {
                wre wreVar30 = b92Var.s0;
                if (x8dVar.starref_program == null) {
                    format = md6.L0(2131754330);
                    z2 = false;
                } else {
                    z2 = false;
                    format = String.format(Locale.US, "%.1f%%", Float.valueOf(r0.commission_permille / 10.0f));
                }
                wreVar30.w(format, z2);
            }
            if (!b92Var.getMessagesController().r4.T2.f()) {
                b92Var.s0.setVisibility(8);
            }
            wre wreVar31 = new wre(context2);
            b92Var.t0 = wreVar31;
            fwe.Q(wreVar31, eve.L0(false), bweVar, fwe.M(i12));
            b92Var.t0.o(R.drawable.msg_log, md6.L0(2131753047), true);
            b92Var.W.addView(b92Var.t0, f2i.o(-1, i2));
            final byte b24 = 10;
            b92Var.t0.setOnClickListener(new View.OnClickListener(b92Var) { // from class: n82
                public final /* synthetic */ b92 b;

                {
                    this.b = b92Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b32 = b24;
                    vo5 vo5Var = null;
                    byte b42 = 4;
                    b92 b92Var3 = this.b;
                    switch (b32) {
                        case 0:
                            Bundle h = s98.h(9, "chatMode");
                            h.putLong("chat_id", b92Var3.A0);
                            h.putLong("welcome_messages_chat_id", b92Var3.A0);
                            b92Var3.presentFragment(new ku1(h));
                            break;
                        case 1:
                            x82 x82Var = b92Var3.V0;
                            long j32 = b92Var3.G0;
                            if (!b92Var3.s.g()) {
                                w8d b222 = j32 == 0 ? null : b92Var3.getMessagesController().b2(Long.valueOf(j32));
                                if (b222 == null) {
                                    jlb O0 = b92Var3.getMessagesController().O0(Long.valueOf(b92Var3.A0));
                                    cob cobVar = O0.photo;
                                    if (cobVar != null && cobVar.photo_big != null) {
                                        PhotoViewer.s0().U1(null, b92Var3, null);
                                        cob cobVar2 = O0.photo;
                                        int i92 = cobVar2.dc_id;
                                        if (i92 != 0) {
                                            cobVar2.photo_big.dc_id = i92;
                                        }
                                        nlb nlbVar42 = b92Var3.C0;
                                        if (nlbVar42 != null) {
                                            TLRPC.Photo photo = nlbVar42.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                vo5Var = vo5.i(b92Var3.C0.chat_photo.video_sizes.get(0), b92Var3.C0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.s0().n1(null, O0.photo.photo_big, null, vo5Var, null, null, null, 0, x82Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    u9d u9dVar = b222.photo;
                                    if (u9dVar != null && u9dVar.photo_big != null) {
                                        PhotoViewer.s0().U1(null, b92Var3, null);
                                        u9d u9dVar2 = b222.photo;
                                        int i102 = u9dVar2.dc_id;
                                        if (i102 != 0) {
                                            u9dVar2.photo_big.dc_id = i102;
                                        }
                                        PhotoViewer.s0().n1(null, b222.photo.photo_big, null, null, null, null, null, 0, x82Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", b92Var3.A0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            nf2 nf2Var = new nf2(bundle);
                            nf2Var.J0(b92Var3.C0);
                            b92Var3.presentFragment(nf2Var);
                            break;
                        case 3:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", b92Var3.A0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            nf2 nf2Var2 = new nf2(bundle2);
                            nf2Var2.J0(b92Var3.C0);
                            b92Var3.presentFragment(nf2Var2);
                            break;
                        case 4:
                            b92Var3.presentFragment(new sv0(b92Var3.A0));
                            break;
                        case 5:
                            b92Var3.presentFragment(new gh1(-b92Var3.A0));
                            break;
                        case 6:
                            b92Var3.presentFragment(new pg1(b92Var3.B0));
                            break;
                        case 7:
                            b92Var3.presentFragment(tza.k0(false, b92Var3.B0));
                            break;
                        case 8:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", b92Var3.G0);
                            b92Var3.presentFragment(new sf1(bundle3));
                            break;
                        case 9:
                            b92Var3.presentFragment(new fc(b92Var3.G0));
                            break;
                        case 10:
                            i4h.u(view.getContext(), "https://t.me/BotFather?start=" + b92.k0(b92Var3.H0) + "-intro");
                            break;
                        case 11:
                            i4h.u(view.getContext(), "https://t.me/BotFather?start=" + b92.k0(b92Var3.H0) + "-commands");
                            break;
                        case 12:
                            b92Var3.v0();
                            break;
                        case 13:
                            i4h.u(view.getContext(), "https://t.me/BotFather?start=" + b92.k0(b92Var3.H0));
                            break;
                        case 14:
                            b92Var3.p0();
                            break;
                        case 15:
                            b92 b92Var4 = this.b;
                            sk.r(b92Var4, false, b92Var4.B0, null, false, true, true, false, new t82(b92Var4, (byte) 5));
                            break;
                        case 16:
                            if (pm.L1(b92Var3)) {
                                qe6 qe6Var = new qe6(4);
                                qe6Var.p0 = -b92Var3.A0;
                                nlb nlbVar5 = b92Var3.C0;
                                if (nlbVar5 != null) {
                                    ykb ykbVar = nlbVar5.location;
                                    if (ykbVar instanceof zkb) {
                                        qe6Var.L0 = (zkb) ykbVar;
                                    }
                                }
                                qe6Var.P0 = new t82(b92Var3, (byte) 7);
                                b92Var3.presentFragment(qe6Var);
                                break;
                            }
                            break;
                        case 17:
                            long j42 = b92Var3.A0;
                            wre wreVar72 = b92Var3.L;
                            m92 m92Var = new m92(j42, wreVar72 != null && wreVar72.getVisibility() == 0);
                            nlb nlbVar6 = b92Var3.C0;
                            m92Var.c0 = nlbVar6;
                            if (nlbVar6 != null) {
                                cvb cvbVar = nlbVar6.exported_invite;
                                if (cvbVar != null) {
                                    m92Var.p0 = cvbVar;
                                } else {
                                    m92Var.j0(false);
                                }
                            }
                            b92Var3.presentFragment(m92Var);
                            break;
                        case 18:
                            m92 m92Var2 = new m92(b92Var3.A0, false);
                            m92Var2.u0 = true;
                            b92Var3.presentFragment(m92Var2);
                            break;
                        case 19:
                            long j5 = b92Var3.A0;
                            ba2 ba2Var = new ba2(null);
                            ba2Var.w = new ArrayList();
                            ba2Var.S = false;
                            ba2Var.T = false;
                            ba2Var.I = j5;
                            jlb O02 = ba2Var.getMessagesController().O0(Long.valueOf(j5));
                            ba2Var.f = O02;
                            ba2Var.s = lc2.T(O02) && !ba2Var.f.megagroup;
                            ba2Var.h = b92Var3.C0;
                            b92Var3.presentFragment(ba2Var);
                            break;
                        case 20:
                            ql8 ql8Var = new ql8(b92Var3.A0);
                            ql8Var.s = new t82(b92Var3, b42);
                            b92Var3.presentFragment(ql8Var);
                            break;
                        case 21:
                            b92Var3.l0();
                            break;
                        case 22:
                            de5 de5Var = new de5(-b92Var3.B0.id);
                            de5Var.c = b92Var3.Q0;
                            de5Var.p0 = b92Var3;
                            b92Var3.presentFragment(de5Var);
                            break;
                        case 23:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", b92Var3.A0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(b92Var3.N0 || b92Var3.B0.gigagroup) || lc2.Y(b92Var3.B0)) ? 3 : 0);
                            nf2 nf2Var3 = new nf2(bundle4);
                            nf2Var3.J0(b92Var3.C0);
                            b92Var3.presentFragment(nf2Var3);
                            break;
                        case 24:
                            ul6 ul6Var = new ul6(b92Var3.A0, 0, 0L);
                            nlb nlbVar7 = b92Var3.C0;
                            ul6Var.u0(nlbVar7, nlbVar7.exported_invite);
                            b92Var3.presentFragment(ul6Var);
                            break;
                        default:
                            if (!lc2.V(b92Var3.B0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", b92Var3.A0);
                                vc2 vc2Var = new vc2(bundle5);
                                nlb nlbVar8 = b92Var3.C0;
                                vc2Var.b = nlbVar8;
                                if (nlbVar8 != null) {
                                    if (vc2Var.a == null) {
                                        vc2Var.a = vc2Var.getMessagesController().O0(Long.valueOf(vc2Var.c));
                                    }
                                    vc2Var.d = new ArrayList();
                                    fob fobVar = nlbVar8.available_reactions;
                                    if (fobVar instanceof gob) {
                                        vc2Var.w = (byte) 0;
                                    } else if (fobVar instanceof hob) {
                                        vc2Var.w = (byte) 2;
                                    } else if (fobVar instanceof iob) {
                                        iob iobVar = (iob) fobVar;
                                        while (r9 < iobVar.reactions.size()) {
                                            if (iobVar.reactions.get(r9) instanceof eqc) {
                                                vc2Var.d.add(((eqc) iobVar.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        vc2Var.w = (byte) 1;
                                    }
                                }
                                b92Var3.presentFragment(vc2Var);
                                break;
                            } else {
                                b92Var3.presentFragment(new m82(b92Var3.A0, b92Var3.C0));
                                break;
                            }
                    }
                }
            });
            wre wreVar32 = new wre(context2);
            b92Var.u0 = wreVar32;
            fwe.Q(wreVar32, eve.L0(false), bweVar, fwe.M(i12));
            b92Var.u0.o(R.drawable.msg_media, md6.L0(2131753048), true);
            b92Var.W.addView(b92Var.u0, f2i.o(-1, i2));
            final byte b25 = 11;
            b92Var.u0.setOnClickListener(new View.OnClickListener(b92Var) { // from class: n82
                public final /* synthetic */ b92 b;

                {
                    this.b = b92Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b32 = b25;
                    vo5 vo5Var = null;
                    byte b42 = 4;
                    b92 b92Var3 = this.b;
                    switch (b32) {
                        case 0:
                            Bundle h = s98.h(9, "chatMode");
                            h.putLong("chat_id", b92Var3.A0);
                            h.putLong("welcome_messages_chat_id", b92Var3.A0);
                            b92Var3.presentFragment(new ku1(h));
                            break;
                        case 1:
                            x82 x82Var = b92Var3.V0;
                            long j32 = b92Var3.G0;
                            if (!b92Var3.s.g()) {
                                w8d b222 = j32 == 0 ? null : b92Var3.getMessagesController().b2(Long.valueOf(j32));
                                if (b222 == null) {
                                    jlb O0 = b92Var3.getMessagesController().O0(Long.valueOf(b92Var3.A0));
                                    cob cobVar = O0.photo;
                                    if (cobVar != null && cobVar.photo_big != null) {
                                        PhotoViewer.s0().U1(null, b92Var3, null);
                                        cob cobVar2 = O0.photo;
                                        int i92 = cobVar2.dc_id;
                                        if (i92 != 0) {
                                            cobVar2.photo_big.dc_id = i92;
                                        }
                                        nlb nlbVar42 = b92Var3.C0;
                                        if (nlbVar42 != null) {
                                            TLRPC.Photo photo = nlbVar42.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                vo5Var = vo5.i(b92Var3.C0.chat_photo.video_sizes.get(0), b92Var3.C0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.s0().n1(null, O0.photo.photo_big, null, vo5Var, null, null, null, 0, x82Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    u9d u9dVar = b222.photo;
                                    if (u9dVar != null && u9dVar.photo_big != null) {
                                        PhotoViewer.s0().U1(null, b92Var3, null);
                                        u9d u9dVar2 = b222.photo;
                                        int i102 = u9dVar2.dc_id;
                                        if (i102 != 0) {
                                            u9dVar2.photo_big.dc_id = i102;
                                        }
                                        PhotoViewer.s0().n1(null, b222.photo.photo_big, null, null, null, null, null, 0, x82Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", b92Var3.A0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            nf2 nf2Var = new nf2(bundle);
                            nf2Var.J0(b92Var3.C0);
                            b92Var3.presentFragment(nf2Var);
                            break;
                        case 3:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", b92Var3.A0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            nf2 nf2Var2 = new nf2(bundle2);
                            nf2Var2.J0(b92Var3.C0);
                            b92Var3.presentFragment(nf2Var2);
                            break;
                        case 4:
                            b92Var3.presentFragment(new sv0(b92Var3.A0));
                            break;
                        case 5:
                            b92Var3.presentFragment(new gh1(-b92Var3.A0));
                            break;
                        case 6:
                            b92Var3.presentFragment(new pg1(b92Var3.B0));
                            break;
                        case 7:
                            b92Var3.presentFragment(tza.k0(false, b92Var3.B0));
                            break;
                        case 8:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", b92Var3.G0);
                            b92Var3.presentFragment(new sf1(bundle3));
                            break;
                        case 9:
                            b92Var3.presentFragment(new fc(b92Var3.G0));
                            break;
                        case 10:
                            i4h.u(view.getContext(), "https://t.me/BotFather?start=" + b92.k0(b92Var3.H0) + "-intro");
                            break;
                        case 11:
                            i4h.u(view.getContext(), "https://t.me/BotFather?start=" + b92.k0(b92Var3.H0) + "-commands");
                            break;
                        case 12:
                            b92Var3.v0();
                            break;
                        case 13:
                            i4h.u(view.getContext(), "https://t.me/BotFather?start=" + b92.k0(b92Var3.H0));
                            break;
                        case 14:
                            b92Var3.p0();
                            break;
                        case 15:
                            b92 b92Var4 = this.b;
                            sk.r(b92Var4, false, b92Var4.B0, null, false, true, true, false, new t82(b92Var4, (byte) 5));
                            break;
                        case 16:
                            if (pm.L1(b92Var3)) {
                                qe6 qe6Var = new qe6(4);
                                qe6Var.p0 = -b92Var3.A0;
                                nlb nlbVar5 = b92Var3.C0;
                                if (nlbVar5 != null) {
                                    ykb ykbVar = nlbVar5.location;
                                    if (ykbVar instanceof zkb) {
                                        qe6Var.L0 = (zkb) ykbVar;
                                    }
                                }
                                qe6Var.P0 = new t82(b92Var3, (byte) 7);
                                b92Var3.presentFragment(qe6Var);
                                break;
                            }
                            break;
                        case 17:
                            long j42 = b92Var3.A0;
                            wre wreVar72 = b92Var3.L;
                            m92 m92Var = new m92(j42, wreVar72 != null && wreVar72.getVisibility() == 0);
                            nlb nlbVar6 = b92Var3.C0;
                            m92Var.c0 = nlbVar6;
                            if (nlbVar6 != null) {
                                cvb cvbVar = nlbVar6.exported_invite;
                                if (cvbVar != null) {
                                    m92Var.p0 = cvbVar;
                                } else {
                                    m92Var.j0(false);
                                }
                            }
                            b92Var3.presentFragment(m92Var);
                            break;
                        case 18:
                            m92 m92Var2 = new m92(b92Var3.A0, false);
                            m92Var2.u0 = true;
                            b92Var3.presentFragment(m92Var2);
                            break;
                        case 19:
                            long j5 = b92Var3.A0;
                            ba2 ba2Var = new ba2(null);
                            ba2Var.w = new ArrayList();
                            ba2Var.S = false;
                            ba2Var.T = false;
                            ba2Var.I = j5;
                            jlb O02 = ba2Var.getMessagesController().O0(Long.valueOf(j5));
                            ba2Var.f = O02;
                            ba2Var.s = lc2.T(O02) && !ba2Var.f.megagroup;
                            ba2Var.h = b92Var3.C0;
                            b92Var3.presentFragment(ba2Var);
                            break;
                        case 20:
                            ql8 ql8Var = new ql8(b92Var3.A0);
                            ql8Var.s = new t82(b92Var3, b42);
                            b92Var3.presentFragment(ql8Var);
                            break;
                        case 21:
                            b92Var3.l0();
                            break;
                        case 22:
                            de5 de5Var = new de5(-b92Var3.B0.id);
                            de5Var.c = b92Var3.Q0;
                            de5Var.p0 = b92Var3;
                            b92Var3.presentFragment(de5Var);
                            break;
                        case 23:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", b92Var3.A0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(b92Var3.N0 || b92Var3.B0.gigagroup) || lc2.Y(b92Var3.B0)) ? 3 : 0);
                            nf2 nf2Var3 = new nf2(bundle4);
                            nf2Var3.J0(b92Var3.C0);
                            b92Var3.presentFragment(nf2Var3);
                            break;
                        case 24:
                            ul6 ul6Var = new ul6(b92Var3.A0, 0, 0L);
                            nlb nlbVar7 = b92Var3.C0;
                            ul6Var.u0(nlbVar7, nlbVar7.exported_invite);
                            b92Var3.presentFragment(ul6Var);
                            break;
                        default:
                            if (!lc2.V(b92Var3.B0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", b92Var3.A0);
                                vc2 vc2Var = new vc2(bundle5);
                                nlb nlbVar8 = b92Var3.C0;
                                vc2Var.b = nlbVar8;
                                if (nlbVar8 != null) {
                                    if (vc2Var.a == null) {
                                        vc2Var.a = vc2Var.getMessagesController().O0(Long.valueOf(vc2Var.c));
                                    }
                                    vc2Var.d = new ArrayList();
                                    fob fobVar = nlbVar8.available_reactions;
                                    if (fobVar instanceof gob) {
                                        vc2Var.w = (byte) 0;
                                    } else if (fobVar instanceof hob) {
                                        vc2Var.w = (byte) 2;
                                    } else if (fobVar instanceof iob) {
                                        iob iobVar = (iob) fobVar;
                                        while (r9 < iobVar.reactions.size()) {
                                            if (iobVar.reactions.get(r9) instanceof eqc) {
                                                vc2Var.d.add(((eqc) iobVar.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        vc2Var.w = (byte) 1;
                                    }
                                }
                                b92Var3.presentFragment(vc2Var);
                                break;
                            } else {
                                b92Var3.presentFragment(new m82(b92Var3.A0, b92Var3.C0));
                                break;
                            }
                    }
                }
            });
            wre wreVar33 = new wre(context2);
            b92Var.v0 = wreVar33;
            fwe.Q(wreVar33, eve.L0(false), bweVar, fwe.M(i12));
            b92Var.v0.o(R.drawable.msg_bot, md6.L0(2131753056), true);
            b92Var.W.addView(b92Var.v0, f2i.o(-1, i2));
            final byte b26 = 13;
            b92Var.v0.setOnClickListener(new View.OnClickListener(b92Var) { // from class: n82
                public final /* synthetic */ b92 b;

                {
                    this.b = b92Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b32 = b26;
                    vo5 vo5Var = null;
                    byte b42 = 4;
                    b92 b92Var3 = this.b;
                    switch (b32) {
                        case 0:
                            Bundle h = s98.h(9, "chatMode");
                            h.putLong("chat_id", b92Var3.A0);
                            h.putLong("welcome_messages_chat_id", b92Var3.A0);
                            b92Var3.presentFragment(new ku1(h));
                            break;
                        case 1:
                            x82 x82Var = b92Var3.V0;
                            long j32 = b92Var3.G0;
                            if (!b92Var3.s.g()) {
                                w8d b222 = j32 == 0 ? null : b92Var3.getMessagesController().b2(Long.valueOf(j32));
                                if (b222 == null) {
                                    jlb O0 = b92Var3.getMessagesController().O0(Long.valueOf(b92Var3.A0));
                                    cob cobVar = O0.photo;
                                    if (cobVar != null && cobVar.photo_big != null) {
                                        PhotoViewer.s0().U1(null, b92Var3, null);
                                        cob cobVar2 = O0.photo;
                                        int i92 = cobVar2.dc_id;
                                        if (i92 != 0) {
                                            cobVar2.photo_big.dc_id = i92;
                                        }
                                        nlb nlbVar42 = b92Var3.C0;
                                        if (nlbVar42 != null) {
                                            TLRPC.Photo photo = nlbVar42.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                vo5Var = vo5.i(b92Var3.C0.chat_photo.video_sizes.get(0), b92Var3.C0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.s0().n1(null, O0.photo.photo_big, null, vo5Var, null, null, null, 0, x82Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    u9d u9dVar = b222.photo;
                                    if (u9dVar != null && u9dVar.photo_big != null) {
                                        PhotoViewer.s0().U1(null, b92Var3, null);
                                        u9d u9dVar2 = b222.photo;
                                        int i102 = u9dVar2.dc_id;
                                        if (i102 != 0) {
                                            u9dVar2.photo_big.dc_id = i102;
                                        }
                                        PhotoViewer.s0().n1(null, b222.photo.photo_big, null, null, null, null, null, 0, x82Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", b92Var3.A0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            nf2 nf2Var = new nf2(bundle);
                            nf2Var.J0(b92Var3.C0);
                            b92Var3.presentFragment(nf2Var);
                            break;
                        case 3:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", b92Var3.A0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            nf2 nf2Var2 = new nf2(bundle2);
                            nf2Var2.J0(b92Var3.C0);
                            b92Var3.presentFragment(nf2Var2);
                            break;
                        case 4:
                            b92Var3.presentFragment(new sv0(b92Var3.A0));
                            break;
                        case 5:
                            b92Var3.presentFragment(new gh1(-b92Var3.A0));
                            break;
                        case 6:
                            b92Var3.presentFragment(new pg1(b92Var3.B0));
                            break;
                        case 7:
                            b92Var3.presentFragment(tza.k0(false, b92Var3.B0));
                            break;
                        case 8:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", b92Var3.G0);
                            b92Var3.presentFragment(new sf1(bundle3));
                            break;
                        case 9:
                            b92Var3.presentFragment(new fc(b92Var3.G0));
                            break;
                        case 10:
                            i4h.u(view.getContext(), "https://t.me/BotFather?start=" + b92.k0(b92Var3.H0) + "-intro");
                            break;
                        case 11:
                            i4h.u(view.getContext(), "https://t.me/BotFather?start=" + b92.k0(b92Var3.H0) + "-commands");
                            break;
                        case 12:
                            b92Var3.v0();
                            break;
                        case 13:
                            i4h.u(view.getContext(), "https://t.me/BotFather?start=" + b92.k0(b92Var3.H0));
                            break;
                        case 14:
                            b92Var3.p0();
                            break;
                        case 15:
                            b92 b92Var4 = this.b;
                            sk.r(b92Var4, false, b92Var4.B0, null, false, true, true, false, new t82(b92Var4, (byte) 5));
                            break;
                        case 16:
                            if (pm.L1(b92Var3)) {
                                qe6 qe6Var = new qe6(4);
                                qe6Var.p0 = -b92Var3.A0;
                                nlb nlbVar5 = b92Var3.C0;
                                if (nlbVar5 != null) {
                                    ykb ykbVar = nlbVar5.location;
                                    if (ykbVar instanceof zkb) {
                                        qe6Var.L0 = (zkb) ykbVar;
                                    }
                                }
                                qe6Var.P0 = new t82(b92Var3, (byte) 7);
                                b92Var3.presentFragment(qe6Var);
                                break;
                            }
                            break;
                        case 17:
                            long j42 = b92Var3.A0;
                            wre wreVar72 = b92Var3.L;
                            m92 m92Var = new m92(j42, wreVar72 != null && wreVar72.getVisibility() == 0);
                            nlb nlbVar6 = b92Var3.C0;
                            m92Var.c0 = nlbVar6;
                            if (nlbVar6 != null) {
                                cvb cvbVar = nlbVar6.exported_invite;
                                if (cvbVar != null) {
                                    m92Var.p0 = cvbVar;
                                } else {
                                    m92Var.j0(false);
                                }
                            }
                            b92Var3.presentFragment(m92Var);
                            break;
                        case 18:
                            m92 m92Var2 = new m92(b92Var3.A0, false);
                            m92Var2.u0 = true;
                            b92Var3.presentFragment(m92Var2);
                            break;
                        case 19:
                            long j5 = b92Var3.A0;
                            ba2 ba2Var = new ba2(null);
                            ba2Var.w = new ArrayList();
                            ba2Var.S = false;
                            ba2Var.T = false;
                            ba2Var.I = j5;
                            jlb O02 = ba2Var.getMessagesController().O0(Long.valueOf(j5));
                            ba2Var.f = O02;
                            ba2Var.s = lc2.T(O02) && !ba2Var.f.megagroup;
                            ba2Var.h = b92Var3.C0;
                            b92Var3.presentFragment(ba2Var);
                            break;
                        case 20:
                            ql8 ql8Var = new ql8(b92Var3.A0);
                            ql8Var.s = new t82(b92Var3, b42);
                            b92Var3.presentFragment(ql8Var);
                            break;
                        case 21:
                            b92Var3.l0();
                            break;
                        case 22:
                            de5 de5Var = new de5(-b92Var3.B0.id);
                            de5Var.c = b92Var3.Q0;
                            de5Var.p0 = b92Var3;
                            b92Var3.presentFragment(de5Var);
                            break;
                        case 23:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", b92Var3.A0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(b92Var3.N0 || b92Var3.B0.gigagroup) || lc2.Y(b92Var3.B0)) ? 3 : 0);
                            nf2 nf2Var3 = new nf2(bundle4);
                            nf2Var3.J0(b92Var3.C0);
                            b92Var3.presentFragment(nf2Var3);
                            break;
                        case 24:
                            ul6 ul6Var = new ul6(b92Var3.A0, 0, 0L);
                            nlb nlbVar7 = b92Var3.C0;
                            ul6Var.u0(nlbVar7, nlbVar7.exported_invite);
                            b92Var3.presentFragment(ul6Var);
                            break;
                        default:
                            if (!lc2.V(b92Var3.B0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", b92Var3.A0);
                                vc2 vc2Var = new vc2(bundle5);
                                nlb nlbVar8 = b92Var3.C0;
                                vc2Var.b = nlbVar8;
                                if (nlbVar8 != null) {
                                    if (vc2Var.a == null) {
                                        vc2Var.a = vc2Var.getMessagesController().O0(Long.valueOf(vc2Var.c));
                                    }
                                    vc2Var.d = new ArrayList();
                                    fob fobVar = nlbVar8.available_reactions;
                                    if (fobVar instanceof gob) {
                                        vc2Var.w = (byte) 0;
                                    } else if (fobVar instanceof hob) {
                                        vc2Var.w = (byte) 2;
                                    } else if (fobVar instanceof iob) {
                                        iob iobVar = (iob) fobVar;
                                        while (r9 < iobVar.reactions.size()) {
                                            if (iobVar.reactions.get(r9) instanceof eqc) {
                                                vc2Var.d.add(((eqc) iobVar.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        vc2Var.w = (byte) 1;
                                    }
                                }
                                b92Var3.presentFragment(vc2Var);
                                break;
                            } else {
                                b92Var3.presentFragment(new m82(b92Var3.A0, b92Var3.C0));
                                break;
                            }
                    }
                }
            });
        }
        jlb jlbVar7 = b92Var.B0;
        if (jlbVar7 != null) {
            if (!lc2.N(jlbVar7)) {
                b92Var.W.setVisibility(8);
                b92Var.K.setVisibility(8);
            }
            t1Var.addView(new uba(context2), f2i.o(-1, i2));
        } else if (b92Var.H0 != null) {
            b92Var.w0 = new mse(12, b92Var.resourceProvider, context2);
            String L03 = md6.L0(2131752998);
            SpannableString valueOf = SpannableString.valueOf(L03);
            int indexOf = L03.indexOf("@BotFather");
            if (indexOf != -1) {
                valueOf.setSpan(new a92((byte) 0), indexOf, indexOf + 10, 33);
            }
            b92Var.w0.setText(valueOf);
            t1Var.addView(b92Var.w0, f2i.o(-1, i2));
            wre wreVar34 = new wre(context2);
            b92Var.y0 = wreVar34;
            km9 L04 = eve.L0(true);
            bwe M = fwe.M(i);
            int i13 = eve.c6;
            fwe.Q(wreVar34, L04, M, fwe.M(i13));
            b92Var.y0.o(R.drawable.menu_factcheck, md6.L0(2131752872), false);
            wre wreVar35 = b92Var.y0;
            int i14 = eve.k6;
            wreVar35.g(i14, i14);
            t1Var.addView(b92Var.y0, f2i.o(-1, i2));
            final byte b27 = 14;
            b92Var.y0.setOnClickListener(new View.OnClickListener(b92Var) { // from class: n82
                public final /* synthetic */ b92 b;

                {
                    this.b = b92Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b32 = b27;
                    vo5 vo5Var = null;
                    byte b42 = 4;
                    b92 b92Var3 = this.b;
                    switch (b32) {
                        case 0:
                            Bundle h = s98.h(9, "chatMode");
                            h.putLong("chat_id", b92Var3.A0);
                            h.putLong("welcome_messages_chat_id", b92Var3.A0);
                            b92Var3.presentFragment(new ku1(h));
                            break;
                        case 1:
                            x82 x82Var = b92Var3.V0;
                            long j32 = b92Var3.G0;
                            if (!b92Var3.s.g()) {
                                w8d b222 = j32 == 0 ? null : b92Var3.getMessagesController().b2(Long.valueOf(j32));
                                if (b222 == null) {
                                    jlb O0 = b92Var3.getMessagesController().O0(Long.valueOf(b92Var3.A0));
                                    cob cobVar = O0.photo;
                                    if (cobVar != null && cobVar.photo_big != null) {
                                        PhotoViewer.s0().U1(null, b92Var3, null);
                                        cob cobVar2 = O0.photo;
                                        int i92 = cobVar2.dc_id;
                                        if (i92 != 0) {
                                            cobVar2.photo_big.dc_id = i92;
                                        }
                                        nlb nlbVar42 = b92Var3.C0;
                                        if (nlbVar42 != null) {
                                            TLRPC.Photo photo = nlbVar42.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                vo5Var = vo5.i(b92Var3.C0.chat_photo.video_sizes.get(0), b92Var3.C0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.s0().n1(null, O0.photo.photo_big, null, vo5Var, null, null, null, 0, x82Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    u9d u9dVar = b222.photo;
                                    if (u9dVar != null && u9dVar.photo_big != null) {
                                        PhotoViewer.s0().U1(null, b92Var3, null);
                                        u9d u9dVar2 = b222.photo;
                                        int i102 = u9dVar2.dc_id;
                                        if (i102 != 0) {
                                            u9dVar2.photo_big.dc_id = i102;
                                        }
                                        PhotoViewer.s0().n1(null, b222.photo.photo_big, null, null, null, null, null, 0, x82Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", b92Var3.A0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            nf2 nf2Var = new nf2(bundle);
                            nf2Var.J0(b92Var3.C0);
                            b92Var3.presentFragment(nf2Var);
                            break;
                        case 3:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", b92Var3.A0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            nf2 nf2Var2 = new nf2(bundle2);
                            nf2Var2.J0(b92Var3.C0);
                            b92Var3.presentFragment(nf2Var2);
                            break;
                        case 4:
                            b92Var3.presentFragment(new sv0(b92Var3.A0));
                            break;
                        case 5:
                            b92Var3.presentFragment(new gh1(-b92Var3.A0));
                            break;
                        case 6:
                            b92Var3.presentFragment(new pg1(b92Var3.B0));
                            break;
                        case 7:
                            b92Var3.presentFragment(tza.k0(false, b92Var3.B0));
                            break;
                        case 8:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", b92Var3.G0);
                            b92Var3.presentFragment(new sf1(bundle3));
                            break;
                        case 9:
                            b92Var3.presentFragment(new fc(b92Var3.G0));
                            break;
                        case 10:
                            i4h.u(view.getContext(), "https://t.me/BotFather?start=" + b92.k0(b92Var3.H0) + "-intro");
                            break;
                        case 11:
                            i4h.u(view.getContext(), "https://t.me/BotFather?start=" + b92.k0(b92Var3.H0) + "-commands");
                            break;
                        case 12:
                            b92Var3.v0();
                            break;
                        case 13:
                            i4h.u(view.getContext(), "https://t.me/BotFather?start=" + b92.k0(b92Var3.H0));
                            break;
                        case 14:
                            b92Var3.p0();
                            break;
                        case 15:
                            b92 b92Var4 = this.b;
                            sk.r(b92Var4, false, b92Var4.B0, null, false, true, true, false, new t82(b92Var4, (byte) 5));
                            break;
                        case 16:
                            if (pm.L1(b92Var3)) {
                                qe6 qe6Var = new qe6(4);
                                qe6Var.p0 = -b92Var3.A0;
                                nlb nlbVar5 = b92Var3.C0;
                                if (nlbVar5 != null) {
                                    ykb ykbVar = nlbVar5.location;
                                    if (ykbVar instanceof zkb) {
                                        qe6Var.L0 = (zkb) ykbVar;
                                    }
                                }
                                qe6Var.P0 = new t82(b92Var3, (byte) 7);
                                b92Var3.presentFragment(qe6Var);
                                break;
                            }
                            break;
                        case 17:
                            long j42 = b92Var3.A0;
                            wre wreVar72 = b92Var3.L;
                            m92 m92Var = new m92(j42, wreVar72 != null && wreVar72.getVisibility() == 0);
                            nlb nlbVar6 = b92Var3.C0;
                            m92Var.c0 = nlbVar6;
                            if (nlbVar6 != null) {
                                cvb cvbVar = nlbVar6.exported_invite;
                                if (cvbVar != null) {
                                    m92Var.p0 = cvbVar;
                                } else {
                                    m92Var.j0(false);
                                }
                            }
                            b92Var3.presentFragment(m92Var);
                            break;
                        case 18:
                            m92 m92Var2 = new m92(b92Var3.A0, false);
                            m92Var2.u0 = true;
                            b92Var3.presentFragment(m92Var2);
                            break;
                        case 19:
                            long j5 = b92Var3.A0;
                            ba2 ba2Var = new ba2(null);
                            ba2Var.w = new ArrayList();
                            ba2Var.S = false;
                            ba2Var.T = false;
                            ba2Var.I = j5;
                            jlb O02 = ba2Var.getMessagesController().O0(Long.valueOf(j5));
                            ba2Var.f = O02;
                            ba2Var.s = lc2.T(O02) && !ba2Var.f.megagroup;
                            ba2Var.h = b92Var3.C0;
                            b92Var3.presentFragment(ba2Var);
                            break;
                        case 20:
                            ql8 ql8Var = new ql8(b92Var3.A0);
                            ql8Var.s = new t82(b92Var3, b42);
                            b92Var3.presentFragment(ql8Var);
                            break;
                        case 21:
                            b92Var3.l0();
                            break;
                        case 22:
                            de5 de5Var = new de5(-b92Var3.B0.id);
                            de5Var.c = b92Var3.Q0;
                            de5Var.p0 = b92Var3;
                            b92Var3.presentFragment(de5Var);
                            break;
                        case 23:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", b92Var3.A0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(b92Var3.N0 || b92Var3.B0.gigagroup) || lc2.Y(b92Var3.B0)) ? 3 : 0);
                            nf2 nf2Var3 = new nf2(bundle4);
                            nf2Var3.J0(b92Var3.C0);
                            b92Var3.presentFragment(nf2Var3);
                            break;
                        case 24:
                            ul6 ul6Var = new ul6(b92Var3.A0, 0, 0L);
                            nlb nlbVar7 = b92Var3.C0;
                            ul6Var.u0(nlbVar7, nlbVar7.exported_invite);
                            b92Var3.presentFragment(ul6Var);
                            break;
                        default:
                            if (!lc2.V(b92Var3.B0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", b92Var3.A0);
                                vc2 vc2Var = new vc2(bundle5);
                                nlb nlbVar8 = b92Var3.C0;
                                vc2Var.b = nlbVar8;
                                if (nlbVar8 != null) {
                                    if (vc2Var.a == null) {
                                        vc2Var.a = vc2Var.getMessagesController().O0(Long.valueOf(vc2Var.c));
                                    }
                                    vc2Var.d = new ArrayList();
                                    fob fobVar = nlbVar8.available_reactions;
                                    if (fobVar instanceof gob) {
                                        vc2Var.w = (byte) 0;
                                    } else if (fobVar instanceof hob) {
                                        vc2Var.w = (byte) 2;
                                    } else if (fobVar instanceof iob) {
                                        iob iobVar = (iob) fobVar;
                                        while (r9 < iobVar.reactions.size()) {
                                            if (iobVar.reactions.get(r9) instanceof eqc) {
                                                vc2Var.d.add(((eqc) iobVar.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        vc2Var.w = (byte) 1;
                                    }
                                }
                                b92Var3.presentFragment(vc2Var);
                                break;
                            } else {
                                b92Var3.presentFragment(new m82(b92Var3.A0, b92Var3.C0));
                                break;
                            }
                    }
                }
            });
            mse mseVar2 = new mse(12, b92Var.resourceProvider, context2);
            b92Var.x0 = mseVar2;
            mseVar2.setFixedSize(12);
            t1Var.addView(b92Var.x0, f2i.o(-1, i2));
            wre wreVar36 = b92Var.y0;
            x8d x8dVar2 = b92Var.I0;
            wreVar36.setVisibility((x8dVar2 == null || (igbVar2 = x8dVar2.bot_info) == null || igbVar2.verifier_settings == null) ? 8 : 0);
            mse mseVar3 = b92Var.x0;
            x8d x8dVar3 = b92Var.I0;
            mseVar3.setVisibility((x8dVar3 == null || (igbVar = x8dVar3.bot_info) == null || igbVar.verifier_settings == null) ? 8 : 0);
            w8d w8dVar2 = b92Var.H0;
            if (w8dVar2.bot && w8dVar2.bot_can_edit) {
                LinearLayout linearLayout7 = new LinearLayout(context2);
                b92Var.X = linearLayout7;
                linearLayout7.setOrientation(1);
                t1Var.addView(b92Var.X, f2i.o(-1, i2));
                bh5 bh5Var = new bh5(context2);
                bh5Var.setText(md6.L0(2131753067));
                b92Var.X.addView(bh5Var, f2i.o(-1, i2));
                wre wreVar37 = new wre(context2);
                b92Var.q0 = wreVar37;
                fwe.Q(wreVar37, eve.L0(false), bweVar, fwe.M(i13));
                b92Var.q0.setPrioritizeTitleOverValue(true);
                b92Var.X.addView(b92Var.q0, f2i.o(-1, i2));
                final nu0 g = nu0.g(b92Var.currentAccount);
                final byte b28 = 0;
                b92Var.q0.setOnClickListener(new View.OnClickListener(b92Var) { // from class: p82
                    public final /* synthetic */ b92 b;

                    {
                        this.b = b92Var;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b29 = b28;
                        nu0 nu0Var = g;
                        b92 b92Var3 = this.b;
                        switch (b29) {
                            case 0:
                                long j5 = b92Var3.G0;
                                if (nu0Var.h(j5, false) != null) {
                                    b92Var3.presentFragment(new du0(1, j5));
                                    break;
                                }
                                break;
                            default:
                                long j6 = b92Var3.G0;
                                if (nu0Var.h(j6, false) != null) {
                                    b92Var3.presentFragment(new du0(0, j6));
                                    break;
                                }
                                break;
                        }
                    }
                });
                if (g.m(j3)) {
                    long i15 = g.i(j3);
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    if (i15 > 0) {
                        double d = i15 / 1.0E9d;
                        if (d > 1000.0d) {
                            spannableStringBuilder.append((CharSequence) "TON ").append((CharSequence) pm.p0((int) d, 0));
                        } else {
                            DecimalFormatSymbols decimalFormatSymbols = new DecimalFormatSymbols(Locale.US);
                            decimalFormatSymbols.setDecimalSeparator('.');
                            i4 = i13;
                            DecimalFormat decimalFormat = new DecimalFormat("#.##", decimalFormatSymbols);
                            decimalFormat.setMinimumFractionDigits(2);
                            decimalFormat.setMaximumFractionDigits(3);
                            decimalFormat.setGroupingUsed(false);
                            spannableStringBuilder.append((CharSequence) "TON ").append((CharSequence) decimalFormat.format(d));
                            b92Var.q0.s(md6.L0(2131753065), spannableStringBuilder, R.drawable.outline_gram_24, true);
                        }
                    }
                    i4 = i13;
                    b92Var.q0.s(md6.L0(2131753065), spannableStringBuilder, R.drawable.outline_gram_24, true);
                } else {
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("x");
                    spannableStringBuilder2.setSpan(new hc6(pm.M(30.0f), b92Var.q0.c), 0, spannableStringBuilder2.length(), 33);
                    b92Var.q0.s(md6.L0(2131753065), spannableStringBuilder2, R.drawable.outline_gram_24, false);
                    i4 = i13;
                }
                b92Var.q0.setVisibility(g.b(j3) ? 0 : 8);
                wre wreVar38 = new wre(context2);
                b92Var.r0 = wreVar38;
                fwe.Q(wreVar38, eve.L0(false), null, fwe.M(i4));
                final byte b29 = 1;
                b92Var.r0.setPrioritizeTitleOverValue(true);
                b92Var.X.addView(b92Var.r0, f2i.o(-1, -2));
                b92Var.r0.setOnClickListener(new View.OnClickListener(b92Var) { // from class: p82
                    public final /* synthetic */ b92 b;

                    {
                        this.b = b92Var;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b292 = b29;
                        nu0 nu0Var = g;
                        b92 b92Var3 = this.b;
                        switch (b292) {
                            case 0:
                                long j5 = b92Var3.G0;
                                if (nu0Var.h(j5, false) != null) {
                                    b92Var3.presentFragment(new du0(1, j5));
                                    break;
                                }
                                break;
                            default:
                                long j6 = b92Var3.G0;
                                if (nu0Var.h(j6, false) != null) {
                                    b92Var3.presentFragment(new du0(0, j6));
                                    break;
                                }
                                break;
                        }
                    }
                });
                if (g.h(j3, false) != null) {
                    wre wreVar39 = b92Var.r0;
                    String L05 = md6.L0(2131753066);
                    if (g.c(j3).amount <= 0) {
                        j1 = "";
                        z = false;
                    } else {
                        z = false;
                        j1 = oxa.j1(false, TextUtils.concat("XTR", oxa.Q0(g.c(j3), 0.85f, ' ')), 0.85f, null);
                    }
                    wreVar39.s(L05, j1, R.drawable.menu_premium_main, z);
                } else {
                    SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder("x");
                    spannableStringBuilder3.setSpan(new hc6(pm.M(30.0f), b92Var.r0.c), 0, spannableStringBuilder3.length(), 33);
                    b92Var.r0.s(md6.L0(2131753066), spannableStringBuilder3, R.drawable.menu_premium_main, false);
                }
                b92Var.r0.setVisibility(g.a(j3) ? 0 : 8);
                mse mseVar4 = new mse(12, b92Var.getResourceProvider(), context2);
                mseVar4.setFixedSize(12);
                num2 = num;
                mseVar4.setTag(R.id.fit_width_tag, num2);
                t1Var.addView(mseVar4, f2i.o(-1, 12));
                b92Var.X.setVisibility((b92Var.r0.getVisibility() == 0 || b92Var.q0.getVisibility() == 0) ? 0 : 8);
                jlbVar = b92Var.B0;
                if ((jlbVar == null && jlbVar.creator) || ((w8dVar = b92Var.H0) != null && w8dVar.bot && w8dVar.bot_can_edit)) {
                    if (jlbVar != null) {
                        j = jlbVar.linked_community_id;
                        j2 = -jlbVar.id;
                    } else {
                        w8d w8dVar3 = b92Var.H0;
                        j = w8dVar3.linked_community_id;
                        j2 = w8dVar3.id;
                    }
                    final long j5 = j2;
                    final long j6 = j;
                    final boolean z10 = b92Var.H0 != null;
                    if (j6 != 0) {
                        mn2 mn2Var = new mn2(context2, b92Var.resourceProvider);
                        b92Var.l0 = mn2Var;
                        mn2Var.a(b92Var.currentAccount, b92Var.getMessagesController().O0(Long.valueOf(j6)));
                        mn2 mn2Var2 = b92Var.l0;
                        final byte b30 = 0;
                        km9 L06 = eve.L0(false);
                        int i16 = eve.c6;
                        fwe.Q(mn2Var2, L06, null, fwe.M(i16));
                        b92Var.l0.setOnClickListener(new View.OnClickListener(b92Var) { // from class: q82
                            public final /* synthetic */ b92 b;

                            {
                                this.b = b92Var;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                switch (b30) {
                                    case 0:
                                        b92 b92Var3 = this.b;
                                        rd7 messagesController = b92Var3.getMessagesController();
                                        long j7 = j6;
                                        if (!lc2.N(messagesController.O0(Long.valueOf(j7)))) {
                                            b92Var3.showDialog(new jo2(b92Var3, j7, null, null));
                                            break;
                                        } else {
                                            b92Var3.presentFragment(new kn2(s98.i(j7, "community_id")));
                                            break;
                                        }
                                    default:
                                        this.b.presentFragment(new dn2(s98.i(j6, "dialog_id")));
                                        break;
                                }
                            }
                        });
                        t1Var.addView(b92Var.l0, f2i.o(-1, -2));
                        wre wreVar40 = new wre(context2);
                        b92Var.n0 = wreVar40;
                        wreVar40.o(R.drawable.outline_community_remove_24, md6.L0(z10 ? 2131751807 : b92Var.N0 ? 2131751806 : 2131751805), false);
                        wre wreVar41 = b92Var.n0;
                        int i17 = eve.j7;
                        wreVar41.g(i17, i17);
                        fwe.Q(b92Var.n0, eve.L0(false), null, fwe.M(i16));
                        b92Var2 = b92Var;
                        b92Var.n0.setOnClickListener(new View.OnClickListener() { // from class: r82
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                String M0 = md6.M0(2131751838, null);
                                b92 b92Var3 = b92.this;
                                sk.s0(b92Var3, M0, md6.M0(z10 ? 2131751840 : b92Var3.N0 ? 2131751839 : 2131751837, null), md6.M0(2131745852, null), true, new r40(b92Var3, j5, j6, (byte) 2));
                            }
                        });
                        t1Var.addView(b92Var2.n0, f2i.o(-1, -2));
                        mse mseVar5 = new mse(12, b92Var2.getResourceProvider(), context2);
                        b92Var2.o0 = mseVar5;
                        mseVar5.setFixedSize(14);
                        b92Var2.o0.setTag(R.id.fit_width_tag, num2);
                        t1Var.addView(b92Var2.o0, f2i.o(-1, 14));
                    } else {
                        b92Var2 = b92Var;
                        wre wreVar42 = new wre(context2);
                        b92Var2.k0 = wreVar42;
                        wreVar42.g(eve.p6, eve.o6);
                        fwe.V(b92Var2.k0.getTextView(), eve.Rl);
                        fwe.Q(b92Var2.k0, eve.L0(false), null, fwe.M(eve.c6));
                        b92Var2.k0.o(R.drawable.msg_groups, md6.L0(z10 ? 2131751904 : b92Var2.N0 ? 2131751902 : 2131751899), false);
                        final byte b31 = 1;
                        b92Var2.k0.setOnClickListener(new View.OnClickListener(b92Var2) { // from class: q82
                            public final /* synthetic */ b92 b;

                            {
                                this.b = b92Var2;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                switch (b31) {
                                    case 0:
                                        b92 b92Var3 = this.b;
                                        rd7 messagesController = b92Var3.getMessagesController();
                                        long j7 = j5;
                                        if (!lc2.N(messagesController.O0(Long.valueOf(j7)))) {
                                            b92Var3.showDialog(new jo2(b92Var3, j7, null, null));
                                            break;
                                        } else {
                                            b92Var3.presentFragment(new kn2(s98.i(j7, "community_id")));
                                            break;
                                        }
                                    default:
                                        this.b.presentFragment(new dn2(s98.i(j5, "dialog_id")));
                                        break;
                                }
                            }
                        });
                        mse mseVar6 = new mse(12, b92Var2.resourceProvider, context2);
                        b92Var2.m0 = mseVar6;
                        mseVar6.setText(md6.L0(z10 ? 2131751903 : b92Var2.N0 ? 2131751901 : 2131751898));
                        t1Var.addView(b92Var2.k0, f2i.o(-1, -2));
                        t1Var.addView(b92Var2.m0, f2i.o(-1, -2));
                    }
                } else {
                    b92Var2 = b92Var;
                }
                jlbVar2 = b92Var2.B0;
                if (jlbVar2 != null && jlbVar2.creator) {
                    FrameLayout frameLayout3 = new FrameLayout(context2);
                    b92Var2.h0 = frameLayout3;
                    t1Var.addView(frameLayout3, f2i.o(-1, -2));
                    tte tteVar = new tte(context2);
                    b92Var2.i0 = tteVar;
                    fwe.X(tteVar.getTextView(), eve.j7, null);
                    fwe.Q(b92Var2.i0, eve.L0(false), null, fwe.M(eve.c6));
                    if (b92Var2.H0 == null) {
                        b92Var2.i0.b(md6.L0(2131751489), false);
                    } else {
                        boolean z11 = b92Var2.N0;
                        tte tteVar2 = b92Var2.i0;
                        if (z11) {
                            tteVar2.b(md6.L0(2131752355), false);
                        } else {
                            tteVar2.b(md6.L0(2131751495), false);
                        }
                    }
                    b92Var2.h0.addView(b92Var2.i0, f2i.c(-2.0f, -1));
                    final byte b32 = 15;
                    b92Var2.i0.setOnClickListener(new View.OnClickListener(b92Var2) { // from class: n82
                        public final /* synthetic */ b92 b;

                        {
                            this.b = b92Var2;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b322 = b32;
                            vo5 vo5Var = null;
                            byte b42 = 4;
                            b92 b92Var3 = this.b;
                            switch (b322) {
                                case 0:
                                    Bundle h = s98.h(9, "chatMode");
                                    h.putLong("chat_id", b92Var3.A0);
                                    h.putLong("welcome_messages_chat_id", b92Var3.A0);
                                    b92Var3.presentFragment(new ku1(h));
                                    break;
                                case 1:
                                    x82 x82Var = b92Var3.V0;
                                    long j32 = b92Var3.G0;
                                    if (!b92Var3.s.g()) {
                                        w8d b222 = j32 == 0 ? null : b92Var3.getMessagesController().b2(Long.valueOf(j32));
                                        if (b222 == null) {
                                            jlb O0 = b92Var3.getMessagesController().O0(Long.valueOf(b92Var3.A0));
                                            cob cobVar = O0.photo;
                                            if (cobVar != null && cobVar.photo_big != null) {
                                                PhotoViewer.s0().U1(null, b92Var3, null);
                                                cob cobVar2 = O0.photo;
                                                int i92 = cobVar2.dc_id;
                                                if (i92 != 0) {
                                                    cobVar2.photo_big.dc_id = i92;
                                                }
                                                nlb nlbVar42 = b92Var3.C0;
                                                if (nlbVar42 != null) {
                                                    TLRPC.Photo photo = nlbVar42.chat_photo;
                                                    if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                        vo5Var = vo5.i(b92Var3.C0.chat_photo.video_sizes.get(0), b92Var3.C0.chat_photo);
                                                    }
                                                }
                                                PhotoViewer.s0().n1(null, O0.photo.photo_big, null, vo5Var, null, null, null, 0, x82Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        } else {
                                            u9d u9dVar = b222.photo;
                                            if (u9dVar != null && u9dVar.photo_big != null) {
                                                PhotoViewer.s0().U1(null, b92Var3, null);
                                                u9d u9dVar2 = b222.photo;
                                                int i102 = u9dVar2.dc_id;
                                                if (i102 != 0) {
                                                    u9dVar2.photo_big.dc_id = i102;
                                                }
                                                PhotoViewer.s0().n1(null, b222.photo.photo_big, null, null, null, null, null, 0, x82Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        }
                                    }
                                    break;
                                case 2:
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("chat_id", b92Var3.A0);
                                    bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                    nf2 nf2Var = new nf2(bundle);
                                    nf2Var.J0(b92Var3.C0);
                                    b92Var3.presentFragment(nf2Var);
                                    break;
                                case 3:
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putLong("chat_id", b92Var3.A0);
                                    bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                    nf2 nf2Var2 = new nf2(bundle2);
                                    nf2Var2.J0(b92Var3.C0);
                                    b92Var3.presentFragment(nf2Var2);
                                    break;
                                case 4:
                                    b92Var3.presentFragment(new sv0(b92Var3.A0));
                                    break;
                                case 5:
                                    b92Var3.presentFragment(new gh1(-b92Var3.A0));
                                    break;
                                case 6:
                                    b92Var3.presentFragment(new pg1(b92Var3.B0));
                                    break;
                                case 7:
                                    b92Var3.presentFragment(tza.k0(false, b92Var3.B0));
                                    break;
                                case 8:
                                    Bundle bundle3 = new Bundle();
                                    bundle3.putLong("bot_id", b92Var3.G0);
                                    b92Var3.presentFragment(new sf1(bundle3));
                                    break;
                                case 9:
                                    b92Var3.presentFragment(new fc(b92Var3.G0));
                                    break;
                                case 10:
                                    i4h.u(view.getContext(), "https://t.me/BotFather?start=" + b92.k0(b92Var3.H0) + "-intro");
                                    break;
                                case 11:
                                    i4h.u(view.getContext(), "https://t.me/BotFather?start=" + b92.k0(b92Var3.H0) + "-commands");
                                    break;
                                case 12:
                                    b92Var3.v0();
                                    break;
                                case 13:
                                    i4h.u(view.getContext(), "https://t.me/BotFather?start=" + b92.k0(b92Var3.H0));
                                    break;
                                case 14:
                                    b92Var3.p0();
                                    break;
                                case 15:
                                    b92 b92Var4 = this.b;
                                    sk.r(b92Var4, false, b92Var4.B0, null, false, true, true, false, new t82(b92Var4, (byte) 5));
                                    break;
                                case 16:
                                    if (pm.L1(b92Var3)) {
                                        qe6 qe6Var = new qe6(4);
                                        qe6Var.p0 = -b92Var3.A0;
                                        nlb nlbVar5 = b92Var3.C0;
                                        if (nlbVar5 != null) {
                                            ykb ykbVar = nlbVar5.location;
                                            if (ykbVar instanceof zkb) {
                                                qe6Var.L0 = (zkb) ykbVar;
                                            }
                                        }
                                        qe6Var.P0 = new t82(b92Var3, (byte) 7);
                                        b92Var3.presentFragment(qe6Var);
                                        break;
                                    }
                                    break;
                                case 17:
                                    long j42 = b92Var3.A0;
                                    wre wreVar72 = b92Var3.L;
                                    m92 m92Var = new m92(j42, wreVar72 != null && wreVar72.getVisibility() == 0);
                                    nlb nlbVar6 = b92Var3.C0;
                                    m92Var.c0 = nlbVar6;
                                    if (nlbVar6 != null) {
                                        cvb cvbVar = nlbVar6.exported_invite;
                                        if (cvbVar != null) {
                                            m92Var.p0 = cvbVar;
                                        } else {
                                            m92Var.j0(false);
                                        }
                                    }
                                    b92Var3.presentFragment(m92Var);
                                    break;
                                case 18:
                                    m92 m92Var2 = new m92(b92Var3.A0, false);
                                    m92Var2.u0 = true;
                                    b92Var3.presentFragment(m92Var2);
                                    break;
                                case 19:
                                    long j52 = b92Var3.A0;
                                    ba2 ba2Var = new ba2(null);
                                    ba2Var.w = new ArrayList();
                                    ba2Var.S = false;
                                    ba2Var.T = false;
                                    ba2Var.I = j52;
                                    jlb O02 = ba2Var.getMessagesController().O0(Long.valueOf(j52));
                                    ba2Var.f = O02;
                                    ba2Var.s = lc2.T(O02) && !ba2Var.f.megagroup;
                                    ba2Var.h = b92Var3.C0;
                                    b92Var3.presentFragment(ba2Var);
                                    break;
                                case 20:
                                    ql8 ql8Var = new ql8(b92Var3.A0);
                                    ql8Var.s = new t82(b92Var3, b42);
                                    b92Var3.presentFragment(ql8Var);
                                    break;
                                case 21:
                                    b92Var3.l0();
                                    break;
                                case 22:
                                    de5 de5Var = new de5(-b92Var3.B0.id);
                                    de5Var.c = b92Var3.Q0;
                                    de5Var.p0 = b92Var3;
                                    b92Var3.presentFragment(de5Var);
                                    break;
                                case 23:
                                    Bundle bundle4 = new Bundle();
                                    bundle4.putLong("chat_id", b92Var3.A0);
                                    bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(b92Var3.N0 || b92Var3.B0.gigagroup) || lc2.Y(b92Var3.B0)) ? 3 : 0);
                                    nf2 nf2Var3 = new nf2(bundle4);
                                    nf2Var3.J0(b92Var3.C0);
                                    b92Var3.presentFragment(nf2Var3);
                                    break;
                                case 24:
                                    ul6 ul6Var = new ul6(b92Var3.A0, 0, 0L);
                                    nlb nlbVar7 = b92Var3.C0;
                                    ul6Var.u0(nlbVar7, nlbVar7.exported_invite);
                                    b92Var3.presentFragment(ul6Var);
                                    break;
                                default:
                                    if (!lc2.V(b92Var3.B0)) {
                                        Bundle bundle5 = new Bundle();
                                        bundle5.putLong("chat_id", b92Var3.A0);
                                        vc2 vc2Var = new vc2(bundle5);
                                        nlb nlbVar8 = b92Var3.C0;
                                        vc2Var.b = nlbVar8;
                                        if (nlbVar8 != null) {
                                            if (vc2Var.a == null) {
                                                vc2Var.a = vc2Var.getMessagesController().O0(Long.valueOf(vc2Var.c));
                                            }
                                            vc2Var.d = new ArrayList();
                                            fob fobVar = nlbVar8.available_reactions;
                                            if (fobVar instanceof gob) {
                                                vc2Var.w = (byte) 0;
                                            } else if (fobVar instanceof hob) {
                                                vc2Var.w = (byte) 2;
                                            } else if (fobVar instanceof iob) {
                                                iob iobVar = (iob) fobVar;
                                                while (r9 < iobVar.reactions.size()) {
                                                    if (iobVar.reactions.get(r9) instanceof eqc) {
                                                        vc2Var.d.add(((eqc) iobVar.reactions.get(r9)).emoticon);
                                                    }
                                                    r9++;
                                                }
                                                vc2Var.w = (byte) 1;
                                            }
                                        }
                                        b92Var3.presentFragment(vc2Var);
                                        break;
                                    } else {
                                        b92Var3.presentFragment(new m82(b92Var3.A0, b92Var3.C0));
                                        break;
                                    }
                            }
                        }
                    });
                    t1Var.addView(new uba(context2), f2i.o(-1, -2));
                }
                UndoView undoView = new UndoView(context2);
                b92Var2.c = undoView;
                jz0Var.addView(undoView, f2i.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
                zu3 zu3Var6 = b92Var2.w;
                w8d w8dVar4 = b92Var2.H0;
                zu3Var6.setText(lw3.l(w8dVar4 == null ? wu2.n(w8dVar4) : b92Var2.B0.title, b92Var2.w.getEditText().getPaint().getFontMetricsInt(), true));
                zu3 zu3Var7 = b92Var2.w;
                zu3Var7.setSelection(zu3Var7.p());
                nlbVar = b92Var2.C0;
                if (nlbVar == null) {
                    b92Var2.I.setText(nlbVar.about);
                } else {
                    x8d x8dVar4 = b92Var2.I0;
                    if (x8dVar4 != null) {
                        b92Var2.I.setText(x8dVar4.about);
                    }
                }
                b92Var2.x0();
                b92Var2.C0(true, false);
                return b92Var2.fragmentView;
            }
        }
        num2 = num;
        jlbVar = b92Var.B0;
        if (jlbVar == null) {
        }
        b92Var2 = b92Var;
        jlbVar2 = b92Var2.B0;
        if (jlbVar2 != null) {
            FrameLayout frameLayout32 = new FrameLayout(context2);
            b92Var2.h0 = frameLayout32;
            t1Var.addView(frameLayout32, f2i.o(-1, -2));
            tte tteVar3 = new tte(context2);
            b92Var2.i0 = tteVar3;
            fwe.X(tteVar3.getTextView(), eve.j7, null);
            fwe.Q(b92Var2.i0, eve.L0(false), null, fwe.M(eve.c6));
            if (b92Var2.H0 == null) {
            }
            b92Var2.h0.addView(b92Var2.i0, f2i.c(-2.0f, -1));
            final byte b322 = 15;
            b92Var2.i0.setOnClickListener(new View.OnClickListener(b92Var2) { // from class: n82
                public final /* synthetic */ b92 b;

                {
                    this.b = b92Var2;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b3222 = b322;
                    vo5 vo5Var = null;
                    byte b42 = 4;
                    b92 b92Var3 = this.b;
                    switch (b3222) {
                        case 0:
                            Bundle h = s98.h(9, "chatMode");
                            h.putLong("chat_id", b92Var3.A0);
                            h.putLong("welcome_messages_chat_id", b92Var3.A0);
                            b92Var3.presentFragment(new ku1(h));
                            break;
                        case 1:
                            x82 x82Var = b92Var3.V0;
                            long j32 = b92Var3.G0;
                            if (!b92Var3.s.g()) {
                                w8d b222 = j32 == 0 ? null : b92Var3.getMessagesController().b2(Long.valueOf(j32));
                                if (b222 == null) {
                                    jlb O0 = b92Var3.getMessagesController().O0(Long.valueOf(b92Var3.A0));
                                    cob cobVar = O0.photo;
                                    if (cobVar != null && cobVar.photo_big != null) {
                                        PhotoViewer.s0().U1(null, b92Var3, null);
                                        cob cobVar2 = O0.photo;
                                        int i92 = cobVar2.dc_id;
                                        if (i92 != 0) {
                                            cobVar2.photo_big.dc_id = i92;
                                        }
                                        nlb nlbVar42 = b92Var3.C0;
                                        if (nlbVar42 != null) {
                                            TLRPC.Photo photo = nlbVar42.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                vo5Var = vo5.i(b92Var3.C0.chat_photo.video_sizes.get(0), b92Var3.C0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.s0().n1(null, O0.photo.photo_big, null, vo5Var, null, null, null, 0, x82Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    u9d u9dVar = b222.photo;
                                    if (u9dVar != null && u9dVar.photo_big != null) {
                                        PhotoViewer.s0().U1(null, b92Var3, null);
                                        u9d u9dVar2 = b222.photo;
                                        int i102 = u9dVar2.dc_id;
                                        if (i102 != 0) {
                                            u9dVar2.photo_big.dc_id = i102;
                                        }
                                        PhotoViewer.s0().n1(null, b222.photo.photo_big, null, null, null, null, null, 0, x82Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", b92Var3.A0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            nf2 nf2Var = new nf2(bundle);
                            nf2Var.J0(b92Var3.C0);
                            b92Var3.presentFragment(nf2Var);
                            break;
                        case 3:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", b92Var3.A0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            nf2 nf2Var2 = new nf2(bundle2);
                            nf2Var2.J0(b92Var3.C0);
                            b92Var3.presentFragment(nf2Var2);
                            break;
                        case 4:
                            b92Var3.presentFragment(new sv0(b92Var3.A0));
                            break;
                        case 5:
                            b92Var3.presentFragment(new gh1(-b92Var3.A0));
                            break;
                        case 6:
                            b92Var3.presentFragment(new pg1(b92Var3.B0));
                            break;
                        case 7:
                            b92Var3.presentFragment(tza.k0(false, b92Var3.B0));
                            break;
                        case 8:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", b92Var3.G0);
                            b92Var3.presentFragment(new sf1(bundle3));
                            break;
                        case 9:
                            b92Var3.presentFragment(new fc(b92Var3.G0));
                            break;
                        case 10:
                            i4h.u(view.getContext(), "https://t.me/BotFather?start=" + b92.k0(b92Var3.H0) + "-intro");
                            break;
                        case 11:
                            i4h.u(view.getContext(), "https://t.me/BotFather?start=" + b92.k0(b92Var3.H0) + "-commands");
                            break;
                        case 12:
                            b92Var3.v0();
                            break;
                        case 13:
                            i4h.u(view.getContext(), "https://t.me/BotFather?start=" + b92.k0(b92Var3.H0));
                            break;
                        case 14:
                            b92Var3.p0();
                            break;
                        case 15:
                            b92 b92Var4 = this.b;
                            sk.r(b92Var4, false, b92Var4.B0, null, false, true, true, false, new t82(b92Var4, (byte) 5));
                            break;
                        case 16:
                            if (pm.L1(b92Var3)) {
                                qe6 qe6Var = new qe6(4);
                                qe6Var.p0 = -b92Var3.A0;
                                nlb nlbVar5 = b92Var3.C0;
                                if (nlbVar5 != null) {
                                    ykb ykbVar = nlbVar5.location;
                                    if (ykbVar instanceof zkb) {
                                        qe6Var.L0 = (zkb) ykbVar;
                                    }
                                }
                                qe6Var.P0 = new t82(b92Var3, (byte) 7);
                                b92Var3.presentFragment(qe6Var);
                                break;
                            }
                            break;
                        case 17:
                            long j42 = b92Var3.A0;
                            wre wreVar72 = b92Var3.L;
                            m92 m92Var = new m92(j42, wreVar72 != null && wreVar72.getVisibility() == 0);
                            nlb nlbVar6 = b92Var3.C0;
                            m92Var.c0 = nlbVar6;
                            if (nlbVar6 != null) {
                                cvb cvbVar = nlbVar6.exported_invite;
                                if (cvbVar != null) {
                                    m92Var.p0 = cvbVar;
                                } else {
                                    m92Var.j0(false);
                                }
                            }
                            b92Var3.presentFragment(m92Var);
                            break;
                        case 18:
                            m92 m92Var2 = new m92(b92Var3.A0, false);
                            m92Var2.u0 = true;
                            b92Var3.presentFragment(m92Var2);
                            break;
                        case 19:
                            long j52 = b92Var3.A0;
                            ba2 ba2Var = new ba2(null);
                            ba2Var.w = new ArrayList();
                            ba2Var.S = false;
                            ba2Var.T = false;
                            ba2Var.I = j52;
                            jlb O02 = ba2Var.getMessagesController().O0(Long.valueOf(j52));
                            ba2Var.f = O02;
                            ba2Var.s = lc2.T(O02) && !ba2Var.f.megagroup;
                            ba2Var.h = b92Var3.C0;
                            b92Var3.presentFragment(ba2Var);
                            break;
                        case 20:
                            ql8 ql8Var = new ql8(b92Var3.A0);
                            ql8Var.s = new t82(b92Var3, b42);
                            b92Var3.presentFragment(ql8Var);
                            break;
                        case 21:
                            b92Var3.l0();
                            break;
                        case 22:
                            de5 de5Var = new de5(-b92Var3.B0.id);
                            de5Var.c = b92Var3.Q0;
                            de5Var.p0 = b92Var3;
                            b92Var3.presentFragment(de5Var);
                            break;
                        case 23:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", b92Var3.A0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(b92Var3.N0 || b92Var3.B0.gigagroup) || lc2.Y(b92Var3.B0)) ? 3 : 0);
                            nf2 nf2Var3 = new nf2(bundle4);
                            nf2Var3.J0(b92Var3.C0);
                            b92Var3.presentFragment(nf2Var3);
                            break;
                        case 24:
                            ul6 ul6Var = new ul6(b92Var3.A0, 0, 0L);
                            nlb nlbVar7 = b92Var3.C0;
                            ul6Var.u0(nlbVar7, nlbVar7.exported_invite);
                            b92Var3.presentFragment(ul6Var);
                            break;
                        default:
                            if (!lc2.V(b92Var3.B0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", b92Var3.A0);
                                vc2 vc2Var = new vc2(bundle5);
                                nlb nlbVar8 = b92Var3.C0;
                                vc2Var.b = nlbVar8;
                                if (nlbVar8 != null) {
                                    if (vc2Var.a == null) {
                                        vc2Var.a = vc2Var.getMessagesController().O0(Long.valueOf(vc2Var.c));
                                    }
                                    vc2Var.d = new ArrayList();
                                    fob fobVar = nlbVar8.available_reactions;
                                    if (fobVar instanceof gob) {
                                        vc2Var.w = (byte) 0;
                                    } else if (fobVar instanceof hob) {
                                        vc2Var.w = (byte) 2;
                                    } else if (fobVar instanceof iob) {
                                        iob iobVar = (iob) fobVar;
                                        while (r9 < iobVar.reactions.size()) {
                                            if (iobVar.reactions.get(r9) instanceof eqc) {
                                                vc2Var.d.add(((eqc) iobVar.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        vc2Var.w = (byte) 1;
                                    }
                                }
                                b92Var3.presentFragment(vc2Var);
                                break;
                            } else {
                                b92Var3.presentFragment(new m82(b92Var3.A0, b92Var3.C0));
                                break;
                            }
                    }
                }
            });
            t1Var.addView(new uba(context2), f2i.o(-1, -2));
        }
        UndoView undoView2 = new UndoView(context2);
        b92Var2.c = undoView2;
        jz0Var.addView(undoView2, f2i.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
        zu3 zu3Var62 = b92Var2.w;
        w8d w8dVar42 = b92Var2.H0;
        zu3Var62.setText(lw3.l(w8dVar42 == null ? wu2.n(w8dVar42) : b92Var2.B0.title, b92Var2.w.getEditText().getPaint().getFontMetricsInt(), true));
        zu3 zu3Var72 = b92Var2.w;
        zu3Var72.setSelection(zu3Var72.p());
        nlbVar = b92Var2.C0;
        if (nlbVar == null) {
        }
        b92Var2.x0();
        b92Var2.C0(true, false);
        return b92Var2.fragmentView;
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x0056, code lost:
    
        if (java.lang.Math.max(r13 == null ? 0 : r13.participants_count, r12.B0.participants_count) >= getMessagesController().r4.G1.f()) goto L26;
     */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006b  */
    @Override // fq7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        mlb mlbVar;
        mlb mlbVar2;
        boolean z;
        wre wreVar;
        EditTextBoldCursor editTextBoldCursor;
        int i3 = jq7.V;
        boolean z2 = true;
        long j = this.G0;
        int i4 = 0;
        if (i == i3) {
            nlb nlbVar = (nlb) objArr[0];
            if (nlbVar.id == this.A0) {
                if (this.C0 == null && (editTextBoldCursor = this.I) != null) {
                    editTextBoldCursor.setText(nlbVar.about);
                }
                boolean z3 = this.C0 == null;
                this.C0 = nlbVar;
                j0();
                if (j != 0) {
                    this.K0 = false;
                } else {
                    if (!this.J0) {
                        nlb nlbVar2 = this.C0;
                    }
                    nlb nlbVar3 = this.C0;
                    if (nlbVar3 == null || nlbVar3.linked_chat_id == 0) {
                        z = true;
                        this.K0 = z;
                        wreVar = this.V;
                        if (wreVar != null) {
                            wreVar.getCheckBox().setIcon(this.K0 ? 0 : R.drawable.permission_locked);
                        }
                    }
                    z = false;
                    this.K0 = z;
                    wreVar = this.V;
                    if (wreVar != null) {
                    }
                }
                if (lc2.T(this.B0) && !this.C0.hidden_prehistory) {
                    z2 = false;
                }
                this.O0 = z2;
                C0(false, false);
                if (z3) {
                    u0();
                    return;
                }
                return;
            }
            return;
        }
        if (i == jq7.A5) {
            long longValue = ((Long) objArr[0]).longValue();
            boolean booleanValue = ((Boolean) objArr[1]).booleanValue();
            boolean booleanValue2 = ((Boolean) objArr[2]).booleanValue();
            if (this.A0 == longValue) {
                this.J0 = booleanValue;
                this.L0 = booleanValue2;
                if (objArr.length > 3) {
                    this.M0 = ((Boolean) objArr[3]).booleanValue();
                }
                wre wreVar2 = this.V;
                if (wreVar2 != null) {
                    wreVar2.setChecked(this.J0);
                    return;
                }
                return;
            }
            return;
        }
        if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i5 = rd7.A5;
            if ((intValue & 2) != 0) {
                x0();
            }
            if ((intValue & 1) != 0) {
                E0();
                return;
            }
            return;
        }
        if (i == jq7.d1) {
            jlb jlbVar = (jlb) objArr[0];
            if (jlbVar == null || jlbVar.id != this.A0) {
                return;
            }
            klb klbVar = this.D0;
            if ((klbVar == null || klbVar.equals(jlbVar.admin_rights)) && (((mlbVar = this.E0) == null || mlbVar.equals(jlbVar.banned_rights)) && ((mlbVar2 = this.F0) == null || mlbVar2.equals(jlbVar.default_banned_rights)))) {
                return;
            }
            hm5 hm5Var = this.parentLayout;
            if (hm5Var == null || hm5Var.getLastFragment() != this) {
                removeSelfFromStack();
                return;
            } else {
                finishFragment();
                return;
            }
        }
        if (i == jq7.g5) {
            long longValue2 = ((Long) objArr[0]).longValue();
            if (longValue2 == this.A0) {
                nlb P0 = getMessagesController().P0(longValue2);
                this.C0 = P0;
                if (P0 != null) {
                    this.P0 = P0.available_reactions;
                }
                F0(true);
                return;
            }
            return;
        }
        if (i != jq7.I3) {
            if (i == jq7.G0) {
                if (((Long) objArr[0]).longValue() == j) {
                    z0(getMessagesController().c2(j));
                    return;
                }
                return;
            } else {
                if (i == jq7.S3) {
                    ((Long) objArr[0]).getClass();
                    return;
                }
                if (i == jq7.A1 && (-this.A0) == ((Long) objArr[0]).longValue()) {
                    hm5 hm5Var2 = this.parentLayout;
                    if (hm5Var2 == null || hm5Var2.getLastFragment() != this) {
                        removeSelfFromStack();
                        return;
                    } else {
                        finishFragment();
                        return;
                    }
                }
                return;
            }
        }
        if (((Long) objArr[0]).longValue() == j) {
            if (this.r0 != null) {
                nu0 g = nu0.g(this.currentAccount);
                this.r0.setVisibility(g.a(j) ? 0 : 8);
                this.r0.w(oxa.j1(false, TextUtils.concat("XTR", oxa.P0(g.c(j), 0.8f, ' ')), 0.85f, null), true);
                wre wreVar3 = this.p0;
                if (wreVar3 != null) {
                    wreVar3.setNeedDivider(g.a(j) || g.b(j));
                }
                this.X.setVisibility((this.r0.getVisibility() == 0 || this.q0.getVisibility() == 0) ? 0 : 8);
            }
            if (this.q0 != null) {
                nu0 g2 = nu0.g(this.currentAccount);
                this.q0.setVisibility(g2.b(j) ? 0 : 8);
                long i6 = g2.i(j);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                if (i6 > 0) {
                    double d = i6 / 1.0E9d;
                    if (d > 1000.0d) {
                        spannableStringBuilder.append((CharSequence) "TON ").append((CharSequence) pm.p0((int) d, 0));
                    } else {
                        DecimalFormatSymbols decimalFormatSymbols = new DecimalFormatSymbols(Locale.US);
                        decimalFormatSymbols.setDecimalSeparator('.');
                        DecimalFormat decimalFormat = new DecimalFormat("#.##", decimalFormatSymbols);
                        decimalFormat.setMinimumFractionDigits(2);
                        decimalFormat.setMaximumFractionDigits(3);
                        decimalFormat.setGroupingUsed(false);
                        spannableStringBuilder.append((CharSequence) "TON ").append((CharSequence) decimalFormat.format(d));
                    }
                }
                this.q0.w(spannableStringBuilder, true);
                wre wreVar4 = this.p0;
                if (wreVar4 != null) {
                    if (!g2.a(j) && !g2.b(j)) {
                        z2 = false;
                    }
                    wreVar4.setNeedDivider(z2);
                }
                LinearLayout linearLayout = this.X;
                if (this.r0.getVisibility() != 0 && this.q0.getVisibility() != 0) {
                    i4 = 8;
                }
                linearLayout.setVisibility(i4);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void dismissCurrentDialog() {
        if (this.s.f(this.visibleDialog)) {
            return;
        }
        super.dismissCurrentDialog();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean dismissDialogOnPause(Dialog dialog) {
        return dialog != this.s.c && super.dismissDialogOnPause(dialog);
    }

    @Override // ip5
    public final boolean g() {
        return true;
    }

    @Override // ip5
    public final rf8 getCloseIntoObject() {
        return null;
    }

    @Override // ip5
    public final String getInitialSearchString() {
        return this.w.getText().toString();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final by9 getScrollViewForSimpleGlass() {
        return this.y;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        y82 y82Var = this.g0;
        int i = eve.c6;
        arrayList.add(new hwe(y82Var, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, i));
        arrayList.add(new hwe(this.g0, 4, new Class[]{wre.class}, new String[]{"textView"}, (Drawable[]) null, (gwe) null, eve.o6));
        arrayList.add(new hwe(this.g0, 0, new Class[]{wre.class}, new String[]{"imageView"}, (Drawable[]) null, (gwe) null, eve.p6));
        arrayList.add(new hwe(this.Y, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, i));
        arrayList.add(new hwe(this.b0, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, i));
        arrayList.add(new hwe(this.a0, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, i));
        wre wreVar = this.Z;
        if (wreVar != null) {
            arrayList.add(new hwe(wreVar, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, i));
        }
        arrayList.add(new hwe(this.c0, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, i));
        arrayList.add(new hwe(this.d0, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, i));
        arrayList.add(new hwe(this.M, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, i));
        arrayList.add(new hwe(this.S, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, i));
        arrayList.add(new hwe(this.L, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, i));
        arrayList.add(new hwe(this.w, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.e6));
        arrayList.add(new hwe(this.w, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.f6));
        LinearLayout linearLayout = this.H;
        int i2 = eve.X5;
        arrayList.add(new hwe(linearLayout, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, i2));
        arrayList.add(new hwe(this.J, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, i2));
        arrayList.add(new hwe(this.h0, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, i2));
        arrayList.add(new hwe((View) null, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, i2));
        arrayList.add(new hwe(this.W, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, i2));
        arrayList.add(new hwe(this.i0, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, i));
        arrayList.add(new hwe(this.i0, 4, new Class[]{tte.class}, new String[]{"textView"}, (Drawable[]) null, (gwe) null, eve.j7));
        arrayList.add(new hwe((View) null, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, i));
        arrayList.add(new hwe(this.T, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, i));
        wre wreVar2 = this.P;
        if (wreVar2 != null) {
            arrayList.add(new hwe(wreVar2, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, i));
        }
        wre wreVar3 = this.f0;
        if (wreVar3 != null) {
            arrayList.add(new hwe(wreVar3, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, i));
        }
        return arrayList;
    }

    public final boolean i0(boolean z) {
        zu3 zu3Var;
        EditTextBoldCursor editTextBoldCursor;
        String str;
        EditTextBoldCursor editTextBoldCursor2;
        String str2;
        byte b = 1;
        byte b2 = 0;
        String str3 = "";
        if (this.G0 != 0) {
            x8d x8dVar = this.I0;
            if (x8dVar != null && (str2 = x8dVar.about) != null) {
                str3 = str2;
            }
            zu3 zu3Var2 = this.w;
            if ((zu3Var2 != null && !this.H0.first_name.equals(zu3Var2.getText().toString())) || ((editTextBoldCursor2 = this.I) != null && !str3.equals(editTextBoldCursor2.getText().toString()))) {
                if (z) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    String M0 = md6.M0(2131743077, null);
                    bf bfVar = alertDialog$Builder.a;
                    bfVar.V = M0;
                    bfVar.X = md6.M0(2131752926, null);
                    alertDialog$Builder.j(md6.M0(2131754169, null), new t82(this, b2));
                    alertDialog$Builder.g(md6.M0(2131747112, null), new t82(this, b));
                    showDialog(bfVar);
                    return false;
                }
                return false;
            }
            return true;
        }
        nlb nlbVar = this.C0;
        if (nlbVar != null && (str = nlbVar.about) != null) {
            str3 = str;
        }
        if ((nlbVar != null && lc2.T(this.B0) && this.C0.hidden_prehistory != this.O0) || (((zu3Var = this.w) != null && !this.B0.title.equals(zu3Var.getText().toString())) || (((editTextBoldCursor = this.I) != null && !str3.equals(editTextBoldCursor.getText().toString())) || this.J0 != this.B0.forum))) {
            if (z) {
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
                String M02 = md6.M0(2131743077, "UserRestrictionsApplyChanges");
                bf bfVar2 = alertDialog$Builder2.a;
                bfVar2.V = M02;
                if (this.N0) {
                    bfVar2.X = md6.M0(2131752230, "ChannelSettingsChangedAlert");
                } else {
                    bfVar2.X = md6.M0(2131749043, "GroupSettingsChangedAlert");
                }
                alertDialog$Builder2.j(md6.M0(2131754169, "ApplyTheme"), new t82(this, (byte) 2));
                alertDialog$Builder2.g(md6.M0(2131747112, "PassportDiscard"), new t82(this, (byte) 3));
                showDialog(bfVar2);
            }
            return false;
        }
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0() {
        String str;
        if (this.j0 == null) {
            return;
        }
        ArrayList arrayList = (ArrayList) getMessagesController().M2.f(-this.A0);
        if (arrayList == null || arrayList.isEmpty()) {
            str = null;
        } else {
            n57 n57Var = (n57) b50.g(1, arrayList);
            str = !TextUtils.isEmpty(n57Var.z) ? n57Var.z.toString() : !TextUtils.isEmpty(n57Var.v) ? n57Var.v.toString() : "";
        }
        nlb nlbVar = this.C0;
        if (nlbVar != null && !nlbVar.has_welcome_messages && str == null) {
            str = md6.M0(2131742139, null);
        }
        this.j0.u(md6.M0(2131742145, null), str, false, R.drawable.menu_welcome_messages, true);
    }

    public final void l0() {
        mi1 mi1Var = new mi1(-this.B0.id);
        mi1Var.p0 = this;
        presentFragment(mi1Var);
        rd7.w1(this.currentAccount).d4.edit().putInt("boostingappearance", rd7.w1(this.currentAccount).d4.getInt("boostingappearance", 0) + 1).apply();
    }

    public final void m0(bf bfVar, usd usdVar, long j, ph1 ph1Var) {
        bfVar.dismiss();
        if (getParentActivity() == null) {
            return;
        }
        u56 u56Var = new u56(35, this.currentAccount, getResourceProvider(), getParentActivity(), this);
        u56Var.n1(ph1Var);
        u56Var.m1(usdVar, true);
        u56Var.o1(j);
        jlb O0 = getMessagesController().O0(Long.valueOf(-j));
        if (O0 != null) {
            u56Var.K2 = new nx1(this, O0, (byte) 25);
        }
        showDialog(u56Var);
    }

    public final void n0(FrameLayout frameLayout, View view) {
        if (!this.K0) {
            nlb nlbVar = this.C0;
            d41.b0(this).Q(R.raw.topics, 36, (nlbVar == null || nlbVar.linked_chat_id == 0) ? pm.X2(md6.G(getMessagesController().r4.G1.f(), "ChannelTopicsForbidden", new Object[0])) : pm.X2(md6.M0(2131752205, "ChannelTopicsDiscussionForbidden"))).j();
            try {
                frameLayout.performHapticFeedback(3);
                return;
            } catch (Exception unused) {
                return;
            }
        }
        long j = -this.A0;
        x24 x24Var = new x24(null);
        x24Var.a = j;
        x24Var.setResourceProvider(this.resourceProvider);
        boolean z = this.J0;
        boolean z2 = this.L0;
        boolean z3 = this.M0;
        bq0 bq0Var = new bq0(this, view, (byte) 1);
        x24Var.c = z;
        x24Var.d = z2;
        x24Var.e = z3;
        x24Var.h = bq0Var;
        presentFragment(x24Var);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        this.s.h(i, i2, intent);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        zu3 zu3Var = this.w;
        if (zu3Var == null || !zu3Var.e) {
            return i0(z);
        }
        if (!z) {
            return false;
        }
        zu3Var.m(true);
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onBecomeFullyHidden() {
        UndoView undoView = this.c;
        if (undoView != null) {
            undoView.d(true, 0);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0060, code lost:
    
        if (r1 == null) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0144, code lost:
    
        if (java.lang.Math.max(r5 == null ? 0 : r5.participants_count, r1.participants_count) >= getMessagesController().r4.G1.f()) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x014e, code lost:
    
        if (r1.linked_chat_id != 0) goto L52;
     */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0178  */
    @Override // org.telegram.ui.ActionBar.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onFragmentCreate() {
        jlb jlbVar;
        klb a;
        long j = this.A0;
        long j2 = this.G0;
        boolean z = true;
        if (j == 0) {
            w8d b2 = j2 == 0 ? null : getMessagesController().b2(Long.valueOf(j2));
            this.H0 = b2;
            if (b2 == null) {
                w8d l0 = hg7.c0(this.currentAccount).l0(j2);
                this.H0 = l0;
                if (l0 != null) {
                    getMessagesController().n4(this.H0, true, false);
                    if (this.I0 == null) {
                        HashSet hashSet = new HashSet();
                        hashSet.add(Long.valueOf(j2));
                        ArrayList Q0 = hg7.c0(this.currentAccount).Q0(hashSet);
                        if (!Q0.isEmpty()) {
                            this.I0 = (x8d) Q0.get(0);
                        }
                    }
                }
                return false;
            }
            jlbVar = this.B0;
            md0 md0Var = this.r;
            if (jlbVar == null) {
            }
            jp5 jp5Var = this.s;
            jp5Var.a = this;
            jp5Var.b = this;
            getNotificationCenter().b(this, 2);
            getNotificationCenter().b(this, jq7.A1);
            getNotificationCenter().b(this, jq7.d1);
            if (this.C0 != null) {
            }
            return super.onFragmentCreate();
        }
        jlb O0 = getMessagesController().O0(Long.valueOf(this.A0));
        this.B0 = O0;
        if (O0 == null) {
            jlb S = hg7.c0(this.currentAccount).S(this.A0);
            this.B0 = S;
            if (S != null) {
                getMessagesController().f4(true, this.B0);
                if (this.C0 == null) {
                    nlb J0 = hg7.c0(this.currentAccount).J0(this.A0, lc2.T(this.B0), new CountDownLatch(1), false, false, 0);
                    this.C0 = J0;
                }
            }
            return false;
        }
        jlbVar = this.B0;
        md0 md0Var2 = this.r;
        if (jlbVar == null) {
            klb klbVar = jlbVar.admin_rights;
            if (klbVar == null) {
                a = null;
            } else {
                SerializedData serializedData = new SerializedData(klbVar.getObjectSize());
                klbVar.serializeToStream(serializedData);
                SerializedData serializedData2 = new SerializedData(serializedData.toByteArray());
                a = klb.a(serializedData2, serializedData2.readInt32(false), false);
            }
            this.D0 = a;
            this.E0 = bci.a(this.B0.banned_rights);
            this.F0 = bci.a(this.B0.default_banned_rights);
            md0Var2.j(5L, this.B0.title, null, null);
            this.N0 = lc2.T(this.B0) && !this.B0.megagroup;
            jlb jlbVar2 = this.B0;
            boolean z2 = jlbVar2.forum;
            this.J0 = z2;
            this.L0 = jlbVar2.forum_tabs;
            this.M0 = jlbVar2.forum_sidebar;
            if (j2 == 0) {
                if (!z2) {
                    nlb nlbVar = this.C0;
                }
                nlb nlbVar2 = this.C0;
                if (nlbVar2 != null) {
                }
                this.K0 = z;
                getNotificationCenter().b(this, jq7.V);
                getNotificationCenter().b(this, jq7.A5);
                getNotificationCenter().b(this, jq7.g5);
                getNotificationCenter().b(this, jq7.S3);
            }
            z = false;
            this.K0 = z;
            getNotificationCenter().b(this, jq7.V);
            getNotificationCenter().b(this, jq7.A5);
            getNotificationCenter().b(this, jq7.g5);
            getNotificationCenter().b(this, jq7.S3);
        } else {
            md0Var2.j(5L, this.H0.first_name, null, null);
            this.N0 = false;
            this.J0 = false;
            this.L0 = false;
            this.M0 = false;
            this.K0 = false;
            getNotificationCenter().b(this, jq7.G0);
            if (this.H0.bot) {
                getNotificationCenter().b(this, jq7.I3);
            }
        }
        jp5 jp5Var2 = this.s;
        jp5Var2.a = this;
        jp5Var2.b = this;
        getNotificationCenter().b(this, 2);
        getNotificationCenter().b(this, jq7.A1);
        getNotificationCenter().b(this, jq7.d1);
        if (this.C0 != null) {
            u0();
        }
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        jp5 jp5Var = this.s;
        if (jp5Var != null) {
            jp5Var.c();
        }
        if (this.B0 != null) {
            getNotificationCenter().n(this, jq7.V);
            getNotificationCenter().n(this, jq7.A5);
            getNotificationCenter().n(this, jq7.g5);
            getNotificationCenter().n(this, jq7.S3);
        } else {
            getNotificationCenter().n(this, jq7.G0);
            if (this.H0.bot) {
                getNotificationCenter().n(this, jq7.I3);
            }
        }
        getNotificationCenter().n(this, 2);
        getNotificationCenter().n(this, jq7.A1);
        getNotificationCenter().n(this, jq7.d1);
        zu3 zu3Var = this.w;
        if (zu3Var != null) {
            zu3Var.q();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        UndoView undoView = this.c;
        if (undoView != null) {
            undoView.setTranslationY(-i4);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        ArrayList arrayList = this.U0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((en) obj).n(null);
        }
        zu3 zu3Var = this.w;
        if (zu3Var != null) {
            zu3Var.u();
        }
        UndoView undoView = this.c;
        if (undoView != null) {
            undoView.d(true, 0);
        }
        this.s.i();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        this.s.j(i, strArr, iArr);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        zu3 zu3Var = this.w;
        if (zu3Var != null) {
            zu3Var.v();
            this.w.getEditText().requestFocus();
        }
        B0();
        pm.a3(getParentActivity(), this.classGuid);
        C0(true, true);
        this.s.k();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            EditTextBoldCursor editTextBoldCursor = this.I;
            if (editTextBoldCursor != null) {
                fwe.l(editTextBoldCursor, 30, eve.A6, null);
            }
            id0 id0Var = this.e;
            if (id0Var != null) {
                id0Var.invalidate();
            }
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    public final void p0() {
        int i = this.currentAccount;
        shb shbVar = this.I0.bot_info.verifier_settings;
        e T = LaunchActivity.T();
        if (T == null) {
            return;
        }
        Bundle l = vd4.l(16, "onlySelect", "dialogsType", true);
        l.putBoolean("resetDelegate", false);
        dk3 dk3Var = new dk3(l);
        dk3Var.setCurrentAccount(i);
        dk3Var.H2 = new bh(dk3Var, i, this.G0, shbVar);
        T.presentFragment(dk3Var);
    }

    public final void r0(long j, long j2) {
        rd7.w1(this.currentAccount).b3(j, j2, true, false, new i82(this, (byte) 1));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void restoreSelfArgs(Bundle bundle) {
        jp5 jp5Var = this.s;
        if (jp5Var != null) {
            jp5Var.f = bundle.getString("path");
        }
    }

    public final /* synthetic */ void s0() {
        this.T0 = true;
        jq7 f = jq7.f(this.currentAccount);
        int i = rd7.A5;
        f.k(2, 2);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void saveSelfArgs(Bundle bundle) {
        String str;
        jp5 jp5Var = this.s;
        if (jp5Var != null && (str = jp5Var.f) != null) {
            bundle.putString("path", str);
        }
        zu3 zu3Var = this.w;
        if (zu3Var != null) {
            String obj = zu3Var.getText().toString();
            if (obj.length() != 0) {
                bundle.putString("nameTextView", obj);
            }
        }
    }

    public final void t0() {
        this.z0 = null;
        long j = this.G0;
        if (j == 0) {
            rd7.w1(this.currentAccount).z(this.A0, null, null, null, null, 0.0d, null, null, null, null);
        } else {
            ile ileVar = new ile();
            ileVar.bot = getMessagesController().s1(j);
            ileVar.id = new h3c((byte) 1);
            getConnectionsManager().sendRequest(ileVar, new s82(this, (byte) 2));
        }
        A0(false, true);
        id0 id0Var = this.e;
        Object obj = this.H0;
        if (obj == null) {
            obj = this.B0;
        }
        id0Var.m(null, null, this.r, obj);
        this.W0.I(0);
        this.g0.e.d();
    }

    public final void u0() {
        mae maeVar = new mae();
        maeVar.peer = getMessagesController().n1(-this.A0);
        maeVar.admin_id = getMessagesController().u1(getUserConfig().f());
        maeVar.limit = 0;
        getConnectionsManager().sendRequest(maeVar, new s82(this, (byte) 0));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void v0() {
        this.s.n(this.z0 != null, new u82(this, (byte) 0), new n1(this, (byte) 18), 0);
        this.W0.I(0);
        this.W0.L(43);
        this.g0.e.d();
    }

    public final void w0() {
        zu3 zu3Var;
        String str;
        String str2;
        if (this.S0 || (zu3Var = this.w) == null) {
            return;
        }
        if (zu3Var.a.length() == 0) {
            Vibrator vibrator = (Vibrator) getParentActivity().getSystemService("vibrator");
            if (vibrator != null) {
                vibrator.vibrate(200L);
            }
            pm.E3(this.w);
            return;
        }
        this.S0 = true;
        String str3 = "";
        if (this.H0 != null) {
            x1e x1eVar = new x1e();
            x1eVar.bot = getMessagesController().u1(this.H0);
            x1eVar.lang_code = "";
            if (!this.H0.first_name.equals(this.w.getText().toString())) {
                x1eVar.name = this.w.getText().toString();
            }
            x8d x8dVar = this.I0;
            if (x8dVar != null && (str2 = x8dVar.about) != null) {
                str3 = str2;
            }
            EditTextBoldCursor editTextBoldCursor = this.I;
            if (editTextBoldCursor != null && !str3.equals(editTextBoldCursor.getText().toString())) {
                x1eVar.about = this.I.getText().toString();
            }
            this.b = new bf(3, null, getParentActivity());
            this.b.setOnCancelListener(new ju0(this, getConnectionsManager().sendRequest(x1eVar, new ym(this, x1eVar, (byte) 20)), (byte) 4));
            this.b.show();
            return;
        }
        byte b = 6;
        if (!lc2.T(this.B0) && (!this.O0 || this.J0)) {
            getMessagesController().R(getParentActivity(), this.A0, this, new t82(this, b), null);
            return;
        }
        if (this.C0 != null && lc2.T(this.B0)) {
            nlb nlbVar = this.C0;
            boolean z = nlbVar.hidden_prehistory;
            boolean z2 = this.O0;
            if (z != z2) {
                nlbVar.hidden_prehistory = z2;
                getMessagesController().u5(this.A0, this.O0);
            }
        }
        if (this.s.g()) {
            this.R0 = true;
            bf bfVar = new bf(3, null, getParentActivity());
            this.b = bfVar;
            bfVar.setOnCancelListener(new ht0(this, b));
            this.b.show();
            return;
        }
        if (!this.B0.title.equals(this.w.getText().toString())) {
            getMessagesController().A(this.A0, this.w.getText().toString(), null);
        }
        nlb nlbVar2 = this.C0;
        if (nlbVar2 != null && (str = nlbVar2.about) != null) {
            str3 = str;
        }
        EditTextBoldCursor editTextBoldCursor2 = this.I;
        if (editTextBoldCursor2 != null && !str3.equals(editTextBoldCursor2.getText().toString())) {
            rd7 messagesController = getMessagesController();
            long j = this.A0;
            String obj = this.I.getText().toString();
            nlb nlbVar3 = this.C0;
            messagesController.getClass();
            u8e u8eVar = new u8e();
            u8eVar.peer = messagesController.n1(-j);
            u8eVar.about = obj;
            messagesController.getConnectionsManager().sendRequest(u8eVar, new y95(messagesController, nlbVar3, obj, (byte) 23), 64);
        }
        boolean z3 = this.J0;
        jlb jlbVar = this.B0;
        boolean z4 = jlbVar.forum;
        if (z3 != z4 || this.L0 != jlbVar.forum_tabs || this.M0 != jlbVar.forum_sidebar) {
            boolean z5 = this.L0 != jlbVar.forum_tabs;
            boolean z6 = this.M0 != jlbVar.forum_sidebar;
            boolean z7 = z3 != z4;
            getMessagesController().t5(this.A0, this.J0, this.L0, this.M0);
            if (this.J0 && !this.L0 && (z7 || z5)) {
                List fragmentStack = getParentLayout().getFragmentStack();
                for (int i = 0; i < fragmentStack.size(); i++) {
                    if ((fragmentStack.get(i) instanceof ku1) && ((ku1) fragmentStack.get(i)).getArguments().getLong("chat_id") == this.A0) {
                        ((ActionBarLayout) getParentLayout()).a0(i);
                        Bundle bundle = new Bundle();
                        bundle.putLong("chat_id", this.A0);
                        hm5 parentLayout = getParentLayout();
                        HashSet hashSet = n6f.v1;
                        ((ActionBarLayout) parentLayout).b(i, n6f.N0(getMessagesController(), getMessagesStorage(), bundle));
                    }
                }
            }
            if (z5 || z6) {
                D0(z5);
            }
        }
        finishFragment();
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x005b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void x0() {
        TLRPC.FileLocation fileLocation;
        boolean z;
        vo5 m;
        if (this.e == null || this.T0) {
            return;
        }
        jlb O0 = getMessagesController().O0(Long.valueOf(this.A0));
        w8d b2 = this.G0 == 0 ? null : getMessagesController().b2(Long.valueOf(this.G0));
        if (O0 == null && b2 == null) {
            return;
        }
        this.H0 = b2;
        this.B0 = O0;
        if (b2 != null) {
            u9d u9dVar = b2.photo;
            if (u9dVar != null) {
                fileLocation = u9dVar.photo_small;
                this.z0 = fileLocation;
                m = vo5.m(this.currentAccount, 1, b2);
                this.e.h(b2, this.r);
                if (m != null) {
                    z = true;
                }
                z = false;
            }
            this.e.setImageDrawable(this.r);
            z = false;
        } else {
            cob cobVar = O0.photo;
            if (cobVar != null) {
                TLRPC.FileLocation fileLocation2 = cobVar.photo_small;
                b2 = O0;
                fileLocation = fileLocation2;
                this.z0 = fileLocation;
                m = vo5.m(this.currentAccount, 1, b2);
                this.e.h(b2, this.r);
                if (m != null) {
                }
                z = false;
            }
            this.e.setImageDrawable(this.r);
            z = false;
        }
        if (this.g0 != null) {
            if (z || this.s.g()) {
                this.g0.o(R.drawable.msg_addphoto, md6.M0(2131752137, "ChatSetNewPhoto"), true);
            } else {
                this.g0.o(R.drawable.msg_addphoto, md6.M0(2131752136, "ChatSetPhotoOrVideo"), true);
            }
            if (this.W0 == null) {
                this.W0 = new n39(R.raw.camera_outline, pm.M(50.0f), pm.M(50.0f), false, null);
            }
            this.g0.e.setTranslationX(-pm.M(8.0f));
            this.g0.e.setAnimation(this.W0);
        }
        if (PhotoViewer.D0() && PhotoViewer.s0().W0()) {
            PhotoViewer.s0().s();
        }
        if (this.e0 != null && getMessagesController().r4.U2.f && lc2.V(this.B0)) {
            this.e0.setVisibility(0);
        }
    }

    public final void y0(nlb nlbVar) {
        en m;
        this.C0 = nlbVar;
        if (nlbVar != null) {
            jlb jlbVar = this.B0;
            if (jlbVar == null) {
                jlbVar = getMessagesController().O0(Long.valueOf(this.A0));
                this.B0 = jlbVar;
            }
            this.O0 = !lc2.T(jlbVar) || this.C0.hidden_prehistory;
            this.P0 = this.C0.available_reactions;
            this.U0.clear();
            ArrayList arrayList = this.U0;
            jlb jlbVar2 = this.B0;
            nlb nlbVar2 = this.C0;
            ArrayList arrayList2 = new ArrayList();
            if (nlbVar2 != null && lc2.V(jlbVar2)) {
                fob fobVar = nlbVar2.available_reactions;
                if (fobVar instanceof iob) {
                    ArrayList<zpc> arrayList3 = ((iob) fobVar).reactions;
                    int size = arrayList3.size();
                    int i = 0;
                    while (i < size) {
                        zpc zpcVar = arrayList3.get(i);
                        i++;
                        zpc zpcVar2 = zpcVar;
                        if (zpcVar2 instanceof eqc) {
                            tfb tfbVar = (tfb) ut6.e0(yhf.w0).r.get(((eqc) zpcVar2).emoticon);
                            if (tfbVar != null) {
                                m = en.l(yhf.w0, en.f(), tfbVar.activate_animation);
                            }
                        } else {
                            m = zpcVar2 instanceof dqc ? en.m(yhf.w0, ((dqc) zpcVar2).document_id, null, en.f()) : null;
                        }
                        if (m != null) {
                            arrayList2.add(m);
                            m.a(null);
                        }
                    }
                } else if (fobVar instanceof gob) {
                    ArrayList arrayList4 = ut6.e0(yhf.w0).n;
                    int size2 = arrayList4.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        Object obj = arrayList4.get(i2);
                        i2++;
                        tfb tfbVar2 = (tfb) obj;
                        if (tfbVar2 != null) {
                            en l = en.l(yhf.w0, en.f(), tfbVar2.activate_animation);
                            arrayList2.add(l);
                            l.a(null);
                        }
                    }
                }
            }
            arrayList.addAll(arrayList2);
            if (this.e0 != null && getMessagesController().r4.U2.f && lc2.V(this.B0)) {
                this.e0.setVisibility(0);
            }
        }
        j0();
    }

    public final void z0(x8d x8dVar) {
        igb igbVar;
        igb igbVar2;
        this.I0 = x8dVar;
        if (x8dVar != null) {
            if (this.H0 == null) {
                long j = this.G0;
                this.H0 = j == 0 ? null : getMessagesController().b2(Long.valueOf(j));
            }
            wre wreVar = this.s0;
            if (wreVar != null) {
                wreVar.h(45, this.I0 == null, true);
                x8d x8dVar2 = this.I0;
                if (x8dVar2 != null) {
                    this.s0.w(x8dVar2.starref_program == null ? md6.M0(2131754330, null) : String.format(Locale.US, "%.1f%%", Float.valueOf(r6.commission_permille / 10.0f)), false);
                }
            }
            wre wreVar2 = this.y0;
            if (wreVar2 != null) {
                x8d x8dVar3 = this.I0;
                wreVar2.setVisibility((x8dVar3 == null || (igbVar2 = x8dVar3.bot_info) == null || igbVar2.verifier_settings == null) ? 8 : 0);
            }
            mse mseVar = this.x0;
            if (mseVar != null) {
                x8d x8dVar4 = this.I0;
                mseVar.setVisibility((x8dVar4 == null || (igbVar = x8dVar4.bot_info) == null || igbVar.verifier_settings == null) ? 8 : 0);
            }
        }
    }

    @Override // ip5
    public final void b0() {
    }
}
