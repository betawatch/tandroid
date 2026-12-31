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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public class u92 extends e implements gr5, ss7 {
    public long A0;
    public iqb B0;
    public lqb C0;
    public jqb D0;
    public TLRPC.TL_chatBannedRights E0;
    public TLRPC.TL_chatBannedRights F0;
    public final long G0;
    public LinearLayout H;
    public s8d H0;
    public EditTextBoldCursor I;
    public t8d I0;
    public LinearLayout J;
    public boolean J0;
    public iga K;
    public boolean K0;
    public rre L;
    public boolean L0;
    public rre M;
    public boolean M0;
    public rre N;
    public boolean N0;
    public rre O;
    public boolean O0;
    public rre P;
    public zsb P0;
    public b98 Q;
    public osd Q0;
    public rre R;
    public boolean R0;
    public rre S;
    public boolean S0;
    public rre T;
    public boolean T0;
    public hse U;
    public final ArrayList U0;
    public rre V;
    public final q92 V0;
    public LinearLayout W;
    public a79 W0;
    public LinearLayout X;
    public ValueAnimator X0;
    public rre Y;
    public rre Z;
    public soa a;
    public rre a0;
    public bf b;
    public rre b0;
    public UndoView c;
    public rre c0;
    public LinearLayout d;
    public rre d0;
    public jd0 e;
    public rre e0;
    public i91 f;
    public rre f0;
    public r92 g0;
    public AnimatorSet h;
    public FrameLayout h0;
    public pte i0;
    public rre j0;
    public rre k0;
    public io2 l0;
    public hse m0;
    public RadialProgressView n;
    public rre n0;
    public hse o0;
    public rre p0;
    public rre q0;
    public final nd0 r;
    public rre r0;
    public final hr5 s;
    public rre s0;
    public rre t0;
    public rre u0;
    public rre v0;
    public jw3 w;
    public hse w0;
    public t1 x;
    public hse x0;
    public l2a y;
    public rre y0;
    public TLRPC.FileLocation z0;

    public u92(Bundle bundle) {
        super(bundle);
        this.U0 = new ArrayList();
        this.V0 = new q92(this);
        this.r = new nd0((wue) null);
        this.A0 = bundle.getLong("chat_id", 0L);
        this.G0 = bundle.getLong("user_id", 0L);
        if (this.A0 == 0) {
            this.s = new hr5(0, false, false);
        } else {
            iqb O0 = getMessagesController().O0(Long.valueOf(this.A0));
            this.s = new hr5((O0 == null || !gd2.V(O0)) ? 2 : 1, true, true);
        }
    }

    public static SpannableStringBuilder i0(String str) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        spannableStringBuilder.append((CharSequence) "  d");
        wh4 wh4Var = new wh4(10);
        wh4Var.a.setTypeface(pm.r1("fonts/num.otf"));
        wh4Var.f = ave.v0(null, ave.uk, false);
        wh4Var.n = false;
        spannableStringBuilder.setSpan(wh4Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 0);
        return spannableStringBuilder;
    }

    public static String l0(s8d s8dVar) {
        String str = s8dVar.username;
        if (str != null) {
            return str;
        }
        ArrayList<sad> arrayList = s8dVar.usernames;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            sad sadVar = arrayList.get(i);
            i++;
            sad sadVar2 = sadVar;
            if (sadVar2.active) {
                return sadVar2.username;
            }
        }
        return null;
    }

    @Override // gr5
    public final boolean A() {
        return false;
    }

    public final void A0() {
        rre rreVar;
        rre rreVar2;
        p98 p98Var;
        int u0;
        ArrayList<Integer> arrayList;
        b98 b98Var = this.Q;
        if (b98Var != null) {
            iqb iqbVar = this.B0;
            rre rreVar3 = this.S;
            boolean z = (rreVar3 != null && rreVar3.getVisibility() == 0) || ((rreVar = this.V) != null && rreVar.getVisibility() == 0) || ((gd2.n0(this.B0) && gd2.N(this.B0)) || ((rreVar2 = this.R) != null && rreVar2.getVisibility() == 0));
            Paint paint = b98Var.n;
            int i = b98Var.a;
            wue wueVar = b98Var.d;
            if (iqbVar != null) {
                b98Var.w = z;
                b98Var.r = new ore(wx3.m(iqbVar.title, ave.i2.getFontMetricsInt(), false, null, 0), 13.0f, pm.o());
                p98 p98Var2 = b98Var.x;
                if (p98Var2 != null) {
                    p98Var2.e(null);
                }
                rwb rwbVar = iqbVar.emoji_status;
                if (rwbVar instanceof twb) {
                    twb twbVar = (twb) rwbVar;
                    int i2 = p98.j;
                    int i3 = twbVar.center_color | (-16777216);
                    p98Var = new p98(i3, i3, i3, twbVar.document_id);
                    b98Var.x = p98Var;
                } else {
                    if (gd2.I(iqbVar) >= 0) {
                        p98 c = p98.c(i, gd2.I(iqbVar));
                        c.a = pm.M(11.0f);
                        c.d();
                        p98Var = c;
                    } else {
                        p98Var = null;
                    }
                    b98Var.x = p98Var;
                }
                if (p98Var != null) {
                    p98Var.e(b98Var);
                }
                dnc dncVar = iqbVar.color;
                if (dncVar instanceof gnc) {
                    gnc gncVar = (gnc) dncVar;
                    boolean a = wueVar != null ? wueVar.a() : ave.I.o();
                    int i4 = (!a || (gncVar.flags & 1) == 0) ? gncVar.accent_color : gncVar.dark_accent_color;
                    if (!a || (arrayList = gncVar.dark_colors) == null) {
                        arrayList = gncVar.colors;
                    }
                    int intValue = arrayList.get(0).intValue() | (-16777216);
                    int intValue2 = arrayList.size() >= 2 ? arrayList.get(1).intValue() | (-16777216) : intValue;
                    int intValue3 = arrayList.size() >= 3 ? arrayList.get(2).intValue() | (-16777216) : intValue;
                    b98Var.r.m(i4);
                    paint.setColor(ave.q1(0.1f, i4));
                    p98 p98Var3 = new p98(intValue, intValue2, intValue3, gncVar.gift_emoji_id);
                    p98Var3.a = pm.M(11.0f);
                    p98Var3.d();
                    b98Var.y = p98Var3;
                    p98Var3.e(b98Var);
                    return;
                }
                int F = gd2.F(iqbVar);
                if (F < 7) {
                    int i5 = ave.l8[F];
                    b98Var.s = i5;
                    u0 = ave.u0(i5, wueVar);
                } else {
                    a01 a01Var = gg7.w1(zhf.w0).K3;
                    wf7 g = a01Var != null ? a01Var.g(F) : null;
                    if (g != null) {
                        b98Var.s = -1;
                        u0 = g.f();
                    } else {
                        int i6 = ave.l8[0];
                        b98Var.s = i6;
                        u0 = ave.u0(i6, wueVar);
                    }
                }
                b98Var.r.m(u0);
                paint.setColor(ave.q1(0.1f, u0));
                p98 a2 = p98.a(i, F);
                a2.a = pm.M(11.0f);
                a2.d();
                b98Var.y = a2;
                a2.e(b98Var);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void B0(boolean z, boolean z2) {
        boolean z3;
        int i;
        int i2;
        int i3;
        int i4;
        String str;
        int i5;
        lqb lqbVar;
        String str2;
        int i6;
        String M0;
        rre rreVar;
        rre rreVar2;
        rre rreVar3;
        rre rreVar4;
        String str3;
        int i7;
        rre rreVar5;
        rre rreVar6;
        rre rreVar7;
        rre rreVar8;
        rre rreVar9;
        iqb O0;
        if (z && (O0 = getMessagesController().O0(Long.valueOf(this.A0))) != null) {
            this.B0 = O0;
        }
        boolean t0 = gd2.t0(this.B0);
        hse hseVar = this.U;
        if (hseVar != null) {
            hseVar.setVisibility((this.M == null && this.N == null && ((rreVar7 = this.O) == null || rreVar7.getVisibility() != 0) && (((rreVar8 = this.S) == null || rreVar8.getVisibility() != 0) && ((rreVar9 = this.L) == null || rreVar9.getVisibility() != 0))) ? 8 : 0);
        }
        rre rreVar10 = this.d0;
        if (rreVar10 != null) {
            rreVar10.setVisibility(gd2.T(this.B0) ? 0 : 8);
        }
        rre rreVar11 = this.O;
        if (rreVar11 != null) {
            lqb lqbVar2 = this.C0;
            if (lqbVar2 == null || (!this.N0 && lqbVar2.linked_chat_id == 0)) {
                rreVar11.setVisibility(8);
            } else {
                rreVar11.setVisibility(0);
                if (this.C0.linked_chat_id == 0) {
                    this.O.u(rf6.M0(2131751312, "Discussion"), rf6.M0(2131751304, "DiscussionInfoShort"), false, R.drawable.msg_discuss, true);
                } else {
                    iqb O02 = getMessagesController().O0(Long.valueOf(this.C0.linked_chat_id));
                    if (O02 == null) {
                        this.O.setVisibility(8);
                    } else if (this.N0) {
                        String K = gd2.K(false, O02);
                        boolean isEmpty = TextUtils.isEmpty(K);
                        rre rreVar12 = this.O;
                        if (isEmpty) {
                            rreVar12.u(rf6.M0(2131751312, "Discussion"), O02.title, false, R.drawable.msg_discuss, true);
                        } else {
                            rreVar12.u(rf6.M0(2131751312, "Discussion"), c50.i("@", K), false, R.drawable.msg_discuss, true);
                        }
                    } else {
                        String K2 = gd2.K(false, O02);
                        boolean isEmpty2 = TextUtils.isEmpty(K2);
                        rre rreVar13 = this.O;
                        if (isEmpty2) {
                            String M02 = rf6.M0(2131748519, "LinkedChannel");
                            String str4 = O02.title;
                            rre rreVar14 = this.V;
                            rreVar13.u(M02, str4, false, R.drawable.msg_channel, rreVar14 != null && rreVar14.getVisibility() == 0);
                        } else {
                            String M03 = rf6.M0(2131748519, "LinkedChannel");
                            String i8 = c50.i("@", K2);
                            rre rreVar15 = this.V;
                            rreVar13.u(M03, i8, false, R.drawable.msg_channel, rreVar15 != null && rreVar15.getVisibility() == 0);
                        }
                    }
                }
            }
        }
        rre rreVar16 = this.L;
        if (rreVar16 != null) {
            lqb lqbVar3 = this.C0;
            if (lqbVar3 == null || !lqbVar3.can_set_location) {
                rreVar16.setVisibility(8);
            } else {
                rreVar16.setVisibility(0);
                xpb xpbVar = this.C0.location;
                boolean z4 = xpbVar instanceof ypb;
                rre rreVar17 = this.L;
                if (z4) {
                    rreVar17.q(rf6.M0(2131753914, "AttachLocation"), ((ypb) xpbVar).address, z2, true);
                } else {
                    rreVar17.q(rf6.M0(2131753914, "AttachLocation"), "Unknown address", z2, true);
                }
            }
        }
        if (this.M != null) {
            lqb lqbVar4 = this.C0;
            if (lqbVar4 == null || !(lqbVar4.location instanceof ypb)) {
                boolean z5 = this.B0.noforwards;
                if (this.N0) {
                    if (t0) {
                        str3 = "TypePublic";
                        i7 = 2131743333;
                    } else if (z5) {
                        str3 = "TypePrivateRestrictedForwards";
                        i7 = 2131743334;
                    } else {
                        str3 = "TypePrivate";
                        i7 = 2131743337;
                    }
                    M0 = rf6.M0(i7, str3);
                } else {
                    if (t0) {
                        str2 = "TypePublicGroup";
                        i6 = 2131743332;
                    } else if (z5) {
                        str2 = "TypePrivateGroupRestrictedForwards";
                        i6 = 2131743335;
                    } else {
                        str2 = "TypePrivateGroup";
                        i6 = 2131743336;
                    }
                    M0 = rf6.M0(i6, str2);
                }
                String str5 = M0;
                boolean z6 = this.N0;
                rre rreVar18 = this.M;
                if (z6) {
                    String M04 = rf6.M0(2131752201, "ChannelType");
                    rre rreVar19 = this.S;
                    rreVar18.u(M04, str5, false, R.drawable.msg_channel, (rreVar19 != null && rreVar19.getVisibility() == 0) || ((rreVar3 = this.O) != null && rreVar3.getVisibility() == 0) || ((rreVar4 = this.V) != null && rreVar4.getVisibility() == 0));
                } else {
                    String M05 = rf6.M0(2131749034, "GroupType");
                    rre rreVar20 = this.S;
                    rreVar18.u(M05, str5, false, R.drawable.msg_groups, (rreVar20 != null && rreVar20.getVisibility() == 0) || ((rreVar = this.O) != null && rreVar.getVisibility() == 0) || ((rreVar2 = this.V) != null && rreVar2.getVisibility() == 0));
                }
            } else {
                String M06 = !t0 ? rf6.M0(2131743342, "TypeLocationGroupEdit") : String.format(c50.k(new StringBuilder("https://"), getMessagesController().S2, "/%s"), gd2.K(false, this.B0));
                rre rreVar21 = this.M;
                String M07 = rf6.M0(2131743343, "TypeLocationGroup");
                rre rreVar22 = this.S;
                rreVar21.u(M07, M06, false, R.drawable.msg_channel, (rreVar22 != null && rreVar22.getVisibility() == 0) || ((rreVar5 = this.O) != null && rreVar5.getVisibility() == 0) || ((rreVar6 = this.V) != null && rreVar6.getVisibility() == 0));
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
            this.S.u(rf6.M0(2131752153, "ChatHistoryShort"), rf6.M0(i5, str), z2, R.drawable.msg_discuss, this.V != null);
            this.S.setEnabled(!this.J0);
            boolean z7 = (this.J0 || t0 || ((lqbVar = this.C0) != null && (lqbVar.linked_chat_id != 0 || (lqbVar.location instanceof ypb)))) ? false : true;
            ValueAnimator valueAnimator = this.X0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            if (this.S.getAlpha() <= 0.0f && !z7) {
                this.S.setVisibility(8);
                A0();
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
                rre rreVar23 = this.S;
                if (z2) {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(rreVar23.getAlpha(), z7 ? 1.0f : 0.0f);
                    this.X0 = ofFloat;
                    ofFloat.addUpdateListener(new tl(this, arrayList, (byte) 9));
                    this.X0.addListener(new ux(this, z7, arrayList, b));
                    this.X0.setDuration(320L);
                    this.X0.setInterpolator(t43.h);
                    this.X0.start();
                } else {
                    rreVar23.setAlpha(z7 ? 1.0f : 0.0f);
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
                rre rreVar24 = this.Z;
                if (rreVar24 != null) {
                    if (rreVar24.getParent() == null) {
                        i = 0;
                        this.W.addView(this.Z, this.W.indexOfChild(this.Y) + 1, g2i.o(-1, -2));
                    } else {
                        i = 0;
                    }
                    this.Z.setVisibility(this.C0.requests_pending > 0 ? i : 8);
                } else {
                    i = 0;
                }
                if (!this.N0 || gd2.Y(this.B0)) {
                    boolean T = gd2.T(this.B0);
                    rre rreVar25 = this.Y;
                    if (T) {
                        CharSequence M08 = rf6.M0(2131752308, "ChannelMembers");
                        Object[] objArr = new Object[1];
                        objArr[i] = Integer.valueOf(this.C0.participants_count);
                        rreVar25.u(M08, String.format("%d", objArr), false, R.drawable.msg_groups, true);
                    } else {
                        CharSequence M09 = rf6.M0(2131752308, "ChannelMembers");
                        Object[] objArr2 = new Object[1];
                        objArr2[i] = Integer.valueOf(this.C0.participants.participants.size());
                        rreVar25.u(M09, String.format("%d", objArr2), false, R.drawable.msg_groups, this.Z.getVisibility() == 0 ? 1 : i);
                    }
                    iqb iqbVar = this.B0;
                    if (!iqbVar.gigagroup || gd2.Y(iqbVar)) {
                        int i13 = this.J0 ? 16 : 15;
                        TLRPC.TL_chatBannedRights tL_chatBannedRights = this.B0.default_banned_rights;
                        if (tL_chatBannedRights != null) {
                            int i14 = !tL_chatBannedRights.send_plain ? 1 : 0;
                            if (!tL_chatBannedRights.edit_rank) {
                                i14++;
                            }
                            i2 = ig2.v0(tL_chatBannedRights) + i14;
                            TLRPC.TL_chatBannedRights tL_chatBannedRights2 = this.B0.default_banned_rights;
                            if (!tL_chatBannedRights2.pin_messages) {
                                i2++;
                            }
                            if (!tL_chatBannedRights2.invite_users) {
                                i2++;
                            }
                            if (this.J0 && !tL_chatBannedRights2.manage_topics) {
                                i2++;
                            }
                            if (!tL_chatBannedRights2.change_info) {
                                i2++;
                            }
                            i3 = i13;
                        } else {
                            i2 = i13;
                            i3 = i2;
                        }
                        rre rreVar26 = this.c0;
                        String M010 = rf6.M0(2131752262, null);
                        Integer valueOf = Integer.valueOf(i2);
                        Integer valueOf2 = Integer.valueOf(i3);
                        Object[] objArr3 = new Object[2];
                        objArr3[i] = valueOf;
                        objArr3[1] = valueOf2;
                        rreVar26.u(M010, String.format("%d/%d", objArr3), z2, R.drawable.msg_permissions, true);
                        z3 = z2;
                    } else {
                        rre rreVar27 = this.c0;
                        CharSequence M011 = rf6.M0(2131752389, null);
                        lqb lqbVar5 = this.C0;
                        Object[] objArr4 = new Object[1];
                        objArr4[i] = Integer.valueOf(Math.max(lqbVar5.banned_count, lqbVar5.kicked_count));
                        CharSequence format = String.format("%d", objArr4);
                        rre rreVar28 = this.d0;
                        rreVar27.u(M011, format, false, R.drawable.msg_user_remove, (rreVar28 == null || rreVar28.getVisibility() != 0) ? i : 1);
                        z3 = z2;
                    }
                    rre rreVar29 = this.Z;
                    if (rreVar29 != null) {
                        CharSequence M012 = rf6.M0(2131748241, "MemberRequests");
                        Object[] objArr5 = new Object[1];
                        objArr5[i] = Integer.valueOf(this.C0.requests_pending);
                        CharSequence format2 = String.format("%d", objArr5);
                        rre rreVar30 = this.d0;
                        rreVar29.u(M012, format2, false, R.drawable.msg_requests, (rreVar30 == null || rreVar30.getVisibility() != 0) ? i : 1);
                    }
                } else {
                    rre rreVar31 = this.Y;
                    String M013 = rf6.M0(2131752214, "ChannelSubscribers");
                    Object[] objArr6 = new Object[1];
                    objArr6[i] = Integer.valueOf(this.C0.participants_count);
                    rreVar31.u(M013, String.format("%d", objArr6), false, R.drawable.msg_groups, true);
                    rre rreVar32 = this.c0;
                    CharSequence M014 = rf6.M0(2131752389, null);
                    lqb lqbVar6 = this.C0;
                    Object[] objArr7 = new Object[1];
                    objArr7[i] = Integer.valueOf(Math.max(lqbVar6.banned_count, lqbVar6.kicked_count));
                    CharSequence format3 = String.format("%d", objArr7);
                    rre rreVar33 = this.d0;
                    rreVar32.u(M014, format3, false, R.drawable.msg_user_remove, (rreVar33 == null || rreVar33.getVisibility() != 0) ? i : 1);
                    z3 = z2;
                }
                rre rreVar34 = this.b0;
                String M015 = rf6.M0(2131752454, "ChannelAdministrators");
                boolean T2 = gd2.T(this.B0);
                lqb lqbVar7 = this.C0;
                if (T2) {
                    i4 = lqbVar7.admins_count;
                } else if (lqbVar7 == null) {
                    i4 = 1;
                } else {
                    int size = lqbVar7.participants.participants.size();
                    int i15 = i;
                    int i16 = i15;
                    while (i15 < size) {
                        ksb ksbVar = this.C0.participants.participants.get(i15);
                        if ((ksbVar instanceof msb) || (ksbVar instanceof osb)) {
                            i16++;
                        }
                        i15++;
                    }
                    i4 = i16;
                }
                Object[] objArr8 = new Object[1];
                objArr8[i] = Integer.valueOf(i4);
                rreVar34.u(M015, String.format("%d", objArr8), false, R.drawable.msg_admins, true);
            } else {
                z3 = z2;
                i = 0;
                if (!this.N0 || gd2.Y(this.B0)) {
                    rre rreVar35 = this.Y;
                    String M016 = rf6.M0(2131752308, "ChannelMembers");
                    rre rreVar36 = this.d0;
                    rreVar35.o(R.drawable.msg_groups, M016, rreVar36 != null && rreVar36.getVisibility() == 0);
                    boolean z10 = this.B0.gigagroup;
                    rre rreVar37 = this.c0;
                    if (z10) {
                        String M017 = rf6.M0(2131752389, null);
                        rre rreVar38 = this.d0;
                        rreVar37.o(R.drawable.msg_chats_remove, M017, rreVar38 != null && rreVar38.getVisibility() == 0);
                    } else {
                        rreVar37.o(R.drawable.msg_permissions, rf6.M0(2131752262, null), true);
                    }
                } else {
                    this.Y.o(R.drawable.msg_groups, rf6.M0(2131752214, "ChannelSubscribers"), true);
                    rre rreVar39 = this.c0;
                    String M018 = rf6.M0(2131752389, null);
                    rre rreVar40 = this.d0;
                    rreVar39.o(R.drawable.msg_chats_remove, M018, rreVar40 != null && rreVar40.getVisibility() == 0);
                }
                this.b0.o(R.drawable.msg_admins, rf6.M0(2131752454, "ChannelAdministrators"), true);
            }
            this.T.setVisibility(gd2.w(1, this.B0) ? i : 8);
            E0(z3);
            if (this.C0 == null || !gd2.y(3, this.B0) || (t0 && this.B0.creator)) {
                this.a0.setVisibility(8);
            } else {
                int i17 = this.C0.invitesCount;
                rre rreVar41 = this.a0;
                if (i17 > 0) {
                    rreVar41.u(rf6.M0(2131748782, "InviteLinks"), Integer.toString(this.C0.invitesCount), false, R.drawable.msg_link2, true);
                } else {
                    rreVar41.u(rf6.M0(2131748782, "InviteLinks"), "1", false, R.drawable.msg_link2, true);
                }
            }
        }
        if (this.P != null) {
            F0(null);
        }
    }

    public final void C0(boolean z) {
        jl3 jl3Var;
        ek3 ek3Var;
        if (getParentLayout() != null) {
            List fragmentStack = getParentLayout().getFragmentStack();
            int i = 0;
            while (i < fragmentStack.size()) {
                if (fragmentStack.get(i) instanceof wu1) {
                    wu1 wu1Var = (wu1) fragmentStack.get(i);
                    if (wu1Var.getArguments().getLong("chat_id") == this.A0) {
                        ((ActionBarLayout) getParentLayout()).c0(wu1Var, false);
                        wu1Var.clearViews();
                        if (((ActionBarLayout) getParentLayout()).b(i, wu1Var)) {
                            ws7.e().j(wu1Var.pa);
                        }
                        if (z && !this.L0) {
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", this.A0);
                            ((ActionBarLayout) getParentLayout()).b(i, new l6f(bundle));
                            i++;
                        }
                    }
                } else if (z && this.L0 && (fragmentStack.get(i) instanceof l6f)) {
                    l6f l6fVar = (l6f) fragmentStack.get(i);
                    if (l6fVar.g() != null && l6fVar.g().id == this.A0) {
                        ((ActionBarLayout) getParentLayout()).c0(l6fVar, false);
                        i--;
                    }
                } else if (z && this.L0 && (fragmentStack.get(i) instanceof jl3) && (jl3Var = (jl3) fragmentStack.get(i)) != null && (ek3Var = jl3Var.K3) != null && ek3Var.c()) {
                    jl3Var.K3.a();
                }
                i++;
            }
        }
    }

    @Override // gr5
    public final void D(k1c k1cVar, k1c k1cVar2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, dbd dbdVar) {
        pm.h3(new ui1(this, photoSize2, k1cVar, k1cVar2, dbdVar, photoSize, d, str));
    }

    public final void D0() {
        if (this.p0 == null) {
            return;
        }
        if (this.H0.usernames.size() <= 1) {
            this.p0.u(rf6.M0(2131752948, null), "t.me/" + this.H0.username, false, R.drawable.msg_link2, true);
            return;
        }
        ArrayList<sad> arrayList = this.H0.usernames;
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            sad sadVar = arrayList.get(i2);
            i2++;
            if (sadVar.active) {
                i++;
            }
        }
        this.p0.u(rf6.M0(2131752947, null), rf6.a0(null, null, 2131752946, Integer.valueOf(i), Integer.valueOf(this.H0.usernames.size())), false, R.drawable.msg_link2, true);
    }

    public final void E0(boolean z) {
        String str;
        String str2;
        int i;
        lqb P0 = getMessagesController().P0(this.A0);
        boolean V = gd2.V(this.B0);
        zsb zsbVar = this.P0;
        if (zsbVar == null || (zsbVar instanceof btb)) {
            String M0 = rf6.M0(2131745910, null);
            if (P0 == null || !P0.paid_reactions_available) {
                str = M0;
                this.T.u(rf6.M0(2131745918, null), str, z, R.drawable.msg_reactions2, true);
            }
            str2 = "1";
        } else if (zsbVar instanceof ctb) {
            ctb ctbVar = (ctb) zsbVar;
            int i2 = 0;
            for (0; i < ctbVar.reactions.size(); i + 1) {
                qqc qqcVar = ctbVar.reactions.get(i);
                if (qqcVar instanceof vqc) {
                    blb blbVar = (blb) getMediaDataController().r.get(((vqc) qqcVar).emoticon);
                    if (blbVar != null) {
                        if (blbVar.inactive) {
                        }
                        i2++;
                    }
                } else {
                    i = qqcVar instanceof uqc ? 0 : i + 1;
                    i2++;
                }
            }
            if (V) {
                if (P0 != null && P0.paid_reactions_available) {
                    i2++;
                }
                str2 = i2 == 0 ? rf6.M0(2131745910, null) : String.valueOf(i2);
            } else {
                int min = Math.min(getMediaDataController().n.size(), i2);
                str2 = min == 0 ? rf6.M0(2131745910, null) : rf6.a0(null, null, 2131745915, Integer.valueOf(min), Integer.valueOf(getMediaDataController().n.size()));
            }
        } else {
            str2 = rf6.M0(2131745917, null);
        }
        str = str2;
        this.T.u(rf6.M0(2131745918, null), str, z, R.drawable.msg_reactions2, true);
    }

    public final void F0(Long l) {
        iqb iqbVar = this.B0;
        if (iqbVar == null || this.P == null) {
            return;
        }
        long j = 0;
        if (!(l != null ? l.longValue() >= 0 : iqbVar.broadcast_messages_allowed)) {
            this.P.u(rf6.M0(2131746627, null), rf6.M0(2131746617, null), false, R.drawable.msg_markunread, true);
            return;
        }
        iqb O0 = getMessagesController().O0(Long.valueOf(this.B0.linked_monoforum_id));
        if (l != null) {
            j = l.longValue();
        } else if (O0 != null) {
            j = O0.send_paid_messages_stars;
        }
        this.P.u(rf6.M0(2131746627, null), n2b.j1(false, rf6.a0(null, null, 2131746601, Long.valueOf(j)), 0.66f, null), false, R.drawable.msg_markunread, true);
    }

    @Override // gr5
    public final void M(float f) {
        RadialProgressView radialProgressView = this.n;
        if (radialProgressView == null) {
            return;
        }
        radialProgressView.setProgress(f);
    }

    @Override // gr5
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
        hashSet.add(Integer.valueOf(ave.g6));
        hashSet.add(Integer.valueOf(ave.qj));
        hashSet.add(Integer.valueOf(ave.pj));
        hashSet.add(Integer.valueOf(ave.oj));
        hashSet.add(Integer.valueOf(ave.O7));
        hashSet.add(Integer.valueOf(ave.N7));
        hashSet.add(Integer.valueOf(ave.M7));
        hashSet.add(Integer.valueOf(ave.L7));
        hashSet.add(Integer.valueOf(ave.K7));
        hashSet.add(Integer.valueOf(ave.J7));
        hashSet.add(Integer.valueOf(ave.I7));
        hashSet.add(Integer.valueOf(ave.D7));
        hashSet.add(Integer.valueOf(ave.v6));
        hashSet.add(Integer.valueOf(ave.V6));
        hashSet.add(Integer.valueOf(ave.t6));
        hashSet.add(Integer.valueOf(ave.n8));
        hashSet.add(Integer.valueOf(ave.u8));
        hashSet.add(Integer.valueOf(ave.p8));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:149:0x084c  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x08b0  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0947  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0987  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x09a9  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x09e3  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0a0a  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0a17  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0a24  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x0a51  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x107f  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x108c  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x10ee  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x111a  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x1122  */
    /* JADX WARN: Removed duplicated region for block: B:278:0x10f3  */
    /* JADX WARN: Type inference failed for: r23v21 */
    /* JADX WARN: Type inference failed for: r23v4 */
    /* JADX WARN: Type inference failed for: r23v5 */
    /* JADX WARN: Type inference failed for: r23v6, types: [boolean] */
    @Override // org.telegram.ui.ActionBar.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View createView(Context context) {
        ?? r23;
        int i;
        Context context2;
        Integer num;
        oz0 oz0Var;
        int i2;
        final u92 u92Var;
        xve xveVar;
        int i3;
        Integer num2;
        int i4;
        boolean z;
        qlb qlbVar;
        qlb qlbVar2;
        iqb iqbVar;
        s8d s8dVar;
        final u92 u92Var2;
        float f;
        iqb iqbVar2;
        lqb lqbVar;
        long j;
        long j2;
        boolean z2;
        String format;
        int i5;
        rre rreVar;
        rre rreVar2;
        int i6;
        rre rreVar3;
        rre rreVar4;
        rre rreVar5;
        rre rreVar6;
        lqb lqbVar2;
        int i7;
        boolean z3;
        Context context3;
        FrameLayout frameLayout;
        lqb lqbVar3;
        setHasOwnBackground(true);
        jw3 jw3Var = this.w;
        if (jw3Var != null) {
            jw3Var.q();
        }
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setActionBarMenuOnItemClick(new u8(this, (byte) 25));
        final byte b = 2;
        oz0 oz0Var2 = new oz0(this, context, b);
        oz0Var2.setOnTouchListener(new n42((byte) 1));
        this.fragmentView = oz0Var2;
        t1 t1Var = new t1(context, (byte) 12);
        this.x = t1Var;
        l2a l2aVar = new l2a(context, this.x, this.resourceProvider, false);
        this.y = l2aVar;
        l2aVar.setFillViewport(true);
        this.y.setDrawBackground(true);
        oz0Var2.addView(this.y, g2i.c(-1.0f, -1));
        this.y.addView(t1Var, new FrameLayout.LayoutParams(-1, -2));
        t1Var.setOrientation(1);
        this.simpleActionBar.setTitle(rf6.L0(2131752346));
        LinearLayout linearLayout = new LinearLayout(context);
        this.d = linearLayout;
        linearLayout.setOrientation(1);
        LinearLayout linearLayout2 = this.d;
        int i8 = ave.X5;
        bwe.h(i8, null, linearLayout2);
        t1Var.addView(this.d, g2i.o(-1, -2));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.d.addView(frameLayout2, g2i.o(-1, -2));
        byte b2 = 3;
        jd0 jd0Var = new jd0(b2, context, this);
        this.e = jd0Var;
        jd0Var.setRoundRadius(this.J0 ? pm.M(16.0f) : pm.M(32.0f));
        if (this.H0 != null || gd2.d(this.B0)) {
            jd0 jd0Var2 = this.e;
            boolean z4 = rf6.a0;
            frameLayout2.addView(jd0Var2, g2i.d(64, 64.0f, (z4 ? 5 : 3) | 48, z4 ? 0.0f : 16.0f, 12.0f, z4 ? 16.0f : 0.0f, 8.0f));
            Paint paint = new Paint(1);
            paint.setColor(1426063360);
            i91 i91Var = new i91(this, context, paint, b2);
            this.f = i91Var;
            boolean z5 = rf6.a0;
            frameLayout2.addView(i91Var, g2i.d(64, 64.0f, (z5 ? 5 : 3) | 48, z5 ? 0.0f : 16.0f, 12.0f, z5 ? 16.0f : 0.0f, 8.0f));
            RadialProgressView radialProgressView = new RadialProgressView(context);
            this.n = radialProgressView;
            radialProgressView.setSize(pm.M(30.0f));
            this.n.setProgressColor(-1);
            this.n.setNoProgress(false);
            RadialProgressView radialProgressView2 = this.n;
            boolean z6 = rf6.a0;
            frameLayout2.addView(radialProgressView2, g2i.d(64, 64.0f, (z6 ? 5 : 3) | 48, z6 ? 0.0f : 16.0f, 12.0f, z6 ? 16.0f : 0.0f, 8.0f));
            z0(false, false);
            this.d.setOnClickListener(new View.OnClickListener(this) { // from class: g92
                public final /* synthetic */ u92 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b3 = b;
                    tq5 tq5Var = null;
                    byte b4 = 4;
                    u92 u92Var3 = this.b;
                    switch (b3) {
                        case 0:
                            if (!gd2.V(u92Var3.B0)) {
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", u92Var3.A0);
                                qd2 qd2Var = new qd2(bundle);
                                lqb lqbVar4 = u92Var3.C0;
                                qd2Var.b = lqbVar4;
                                if (lqbVar4 != null) {
                                    if (qd2Var.a == null) {
                                        qd2Var.a = qd2Var.getMessagesController().O0(Long.valueOf(qd2Var.c));
                                    }
                                    qd2Var.d = new ArrayList();
                                    zsb zsbVar = lqbVar4.available_reactions;
                                    if (zsbVar instanceof atb) {
                                        qd2Var.w = (byte) 0;
                                    } else if (zsbVar instanceof btb) {
                                        qd2Var.w = (byte) 2;
                                    } else if (zsbVar instanceof ctb) {
                                        ctb ctbVar = (ctb) zsbVar;
                                        while (r9 < ctbVar.reactions.size()) {
                                            if (ctbVar.reactions.get(r9) instanceof vqc) {
                                                qd2Var.d.add(((vqc) ctbVar.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        qd2Var.w = (byte) 1;
                                    }
                                }
                                u92Var3.presentFragment(qd2Var);
                                break;
                            } else {
                                u92Var3.presentFragment(new f92(u92Var3.A0, u92Var3.C0));
                                break;
                            }
                        case 1:
                            Bundle h = dd8.h(9, "chatMode");
                            h.putLong("chat_id", u92Var3.A0);
                            h.putLong("welcome_messages_chat_id", u92Var3.A0);
                            u92Var3.presentFragment(new wu1(h));
                            break;
                        case 2:
                            q92 q92Var = u92Var3.V0;
                            long j3 = u92Var3.G0;
                            if (!u92Var3.s.g()) {
                                s8d b22 = j3 == 0 ? null : u92Var3.getMessagesController().b2(Long.valueOf(j3));
                                if (b22 == null) {
                                    iqb O0 = u92Var3.getMessagesController().O0(Long.valueOf(u92Var3.A0));
                                    wsb wsbVar = O0.photo;
                                    if (wsbVar != null && wsbVar.photo_big != null) {
                                        PhotoViewer.q0().U1(null, u92Var3, null);
                                        wsb wsbVar2 = O0.photo;
                                        int i9 = wsbVar2.dc_id;
                                        if (i9 != 0) {
                                            wsbVar2.photo_big.dc_id = i9;
                                        }
                                        lqb lqbVar5 = u92Var3.C0;
                                        if (lqbVar5 != null) {
                                            TLRPC.Photo photo = lqbVar5.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                tq5Var = tq5.h(u92Var3.C0.chat_photo.video_sizes.get(0), u92Var3.C0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.q0().n1(null, O0.photo.photo_big, null, tq5Var, null, null, null, 0, q92Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    q9d q9dVar = b22.photo;
                                    if (q9dVar != null && q9dVar.photo_big != null) {
                                        PhotoViewer.q0().U1(null, u92Var3, null);
                                        q9d q9dVar2 = b22.photo;
                                        int i10 = q9dVar2.dc_id;
                                        if (i10 != 0) {
                                            q9dVar2.photo_big.dc_id = i10;
                                        }
                                        PhotoViewer.q0().n1(null, b22.photo.photo_big, null, null, null, null, null, 0, q92Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 3:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", u92Var3.A0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            ig2 ig2Var = new ig2(bundle2);
                            ig2Var.J0(u92Var3.C0);
                            u92Var3.presentFragment(ig2Var);
                            break;
                        case 4:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("chat_id", u92Var3.A0);
                            bundle3.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            ig2 ig2Var2 = new ig2(bundle3);
                            ig2Var2.J0(u92Var3.C0);
                            u92Var3.presentFragment(ig2Var2);
                            break;
                        case 5:
                            u92Var3.presentFragment(new wv0(u92Var3.A0));
                            break;
                        case 6:
                            u92Var3.presentFragment(new mh1(-u92Var3.A0));
                            break;
                        case 7:
                            u92Var3.presentFragment(new vg1(u92Var3.B0));
                            break;
                        case 8:
                            u92Var3.presentFragment(t4b.l0(false, u92Var3.B0));
                            break;
                        case 9:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("bot_id", u92Var3.G0);
                            u92Var3.presentFragment(new yf1(bundle4));
                            break;
                        case 10:
                            u92Var3.presentFragment(new fc(u92Var3.G0));
                            break;
                        case 11:
                            j4h.u(view.getContext(), "https://t.me/BotFather?start=" + u92.l0(u92Var3.H0) + "-intro");
                            break;
                        case 12:
                            j4h.u(view.getContext(), "https://t.me/BotFather?start=" + u92.l0(u92Var3.H0) + "-commands");
                            break;
                        case 13:
                            u92Var3.u0();
                            break;
                        case 14:
                            j4h.u(view.getContext(), "https://t.me/BotFather?start=" + u92.l0(u92Var3.H0));
                            break;
                        case 15:
                            u92Var3.p0();
                            break;
                        case 16:
                            u92 u92Var4 = this.b;
                            sk.r(u92Var4, false, u92Var4.B0, null, false, true, true, false, new m92(u92Var4, (byte) 5));
                            break;
                        case 17:
                            if (pm.L1(u92Var3)) {
                                vg6 vg6Var = new vg6(4);
                                vg6Var.p0 = -u92Var3.A0;
                                lqb lqbVar6 = u92Var3.C0;
                                if (lqbVar6 != null) {
                                    xpb xpbVar = lqbVar6.location;
                                    if (xpbVar instanceof ypb) {
                                        vg6Var.L0 = (ypb) xpbVar;
                                    }
                                }
                                vg6Var.P0 = new m92(u92Var3, (byte) 7);
                                u92Var3.presentFragment(vg6Var);
                                break;
                            }
                            break;
                        case 18:
                            long j4 = u92Var3.A0;
                            rre rreVar7 = u92Var3.L;
                            ga2 ga2Var = new ga2(j4, rreVar7 != null && rreVar7.getVisibility() == 0);
                            lqb lqbVar7 = u92Var3.C0;
                            ga2Var.c0 = lqbVar7;
                            if (lqbVar7 != null) {
                                kxb kxbVar = lqbVar7.exported_invite;
                                if (kxbVar != null) {
                                    ga2Var.p0 = kxbVar;
                                } else {
                                    ga2Var.k0(false);
                                }
                            }
                            u92Var3.presentFragment(ga2Var);
                            break;
                        case 19:
                            ga2 ga2Var2 = new ga2(u92Var3.A0, false);
                            ga2Var2.u0 = true;
                            u92Var3.presentFragment(ga2Var2);
                            break;
                        case 20:
                            long j5 = u92Var3.A0;
                            wa2 wa2Var = new wa2(null);
                            wa2Var.w = new ArrayList();
                            wa2Var.S = false;
                            wa2Var.T = false;
                            wa2Var.I = j5;
                            iqb O02 = wa2Var.getMessagesController().O0(Long.valueOf(j5));
                            wa2Var.f = O02;
                            wa2Var.s = gd2.T(O02) && !wa2Var.f.megagroup;
                            wa2Var.h = u92Var3.C0;
                            u92Var3.presentFragment(wa2Var);
                            break;
                        case 21:
                            qo8 qo8Var = new qo8(u92Var3.A0);
                            qo8Var.s = new m92(u92Var3, b4);
                            u92Var3.presentFragment(qo8Var);
                            break;
                        case 22:
                            u92Var3.m0();
                            break;
                        case 23:
                            zf5 zf5Var = new zf5(-u92Var3.B0.id);
                            zf5Var.c = u92Var3.Q0;
                            zf5Var.p0 = u92Var3;
                            u92Var3.presentFragment(zf5Var);
                            break;
                        case 24:
                            Bundle bundle5 = new Bundle();
                            bundle5.putLong("chat_id", u92Var3.A0);
                            bundle5.putInt(TeXSymbolParser.TYPE_ATTR, (!(u92Var3.N0 || u92Var3.B0.gigagroup) || gd2.Y(u92Var3.B0)) ? 3 : 0);
                            ig2 ig2Var3 = new ig2(bundle5);
                            ig2Var3.J0(u92Var3.C0);
                            u92Var3.presentFragment(ig2Var3);
                            break;
                        default:
                            zn6 zn6Var = new zn6(u92Var3.A0, 0, 0L);
                            lqb lqbVar8 = u92Var3.C0;
                            zn6Var.t0(lqbVar8, lqbVar8.exported_invite);
                            u92Var3.presentFragment(zn6Var);
                            break;
                    }
                }
            });
        } else {
            jd0 jd0Var3 = this.e;
            boolean z7 = rf6.a0;
            frameLayout2.addView(jd0Var3, g2i.d(64, 64.0f, (z7 ? 5 : 3) | 48, z7 ? 0.0f : 16.0f, 12.0f, z7 ? 16.0f : 0.0f, 12.0f));
        }
        jw3 jw3Var2 = new jw3(context, oz0Var2, this);
        this.w = jw3Var2;
        long j3 = this.G0;
        if (j3 != 0) {
            jw3Var2.setHint(rf6.L0(2131752967));
            r23 = 0;
        } else if (this.N0) {
            r23 = 0;
            jw3Var2.setHint(rf6.M0(2131751047, "EnterChannelName"));
        } else {
            r23 = 0;
            jw3Var2.setHint(rf6.M0(2131749064, "GroupName"));
        }
        jw3 jw3Var3 = this.w;
        iqb iqbVar3 = this.B0;
        jw3Var3.setEnabled((iqbVar3 != null || gd2.d(iqbVar3)) ? true : r23);
        jw3 jw3Var4 = this.w;
        jw3Var4.setFocusable(jw3Var4.isEnabled());
        this.w.getEditText().addTextChangedListener(new u(this, (byte) 14));
        InputFilter[] inputFilterArr = new InputFilter[1];
        inputFilterArr[r23] = new InputFilter.LengthFilter(128);
        this.w.setFilters(inputFilterArr);
        jw3 jw3Var5 = this.w;
        boolean z8 = rf6.a0;
        frameLayout2.addView(jw3Var5, g2i.d(-1, -2.0f, 16, z8 ? 5.0f : 96.0f, 0.0f, z8 ? 96.0f : 5.0f, 0.0f));
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.H = linearLayout3;
        linearLayout3.setOrientation(1);
        t1Var.addView(this.H, g2i.o(-1, -2));
        if (this.H0 != null || gd2.d(this.B0)) {
            r92 r92Var = new r92(context);
            this.g0 = r92Var;
            bwe.Q(r92Var, ave.L0(r23), null, bwe.M(ave.c6));
            this.g0.g(ave.p6, ave.o6);
            final byte b3 = 13;
            this.g0.setOnClickListener(new View.OnClickListener(this) { // from class: g92
                public final /* synthetic */ u92 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b32 = b3;
                    tq5 tq5Var = null;
                    byte b4 = 4;
                    u92 u92Var3 = this.b;
                    switch (b32) {
                        case 0:
                            if (!gd2.V(u92Var3.B0)) {
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", u92Var3.A0);
                                qd2 qd2Var = new qd2(bundle);
                                lqb lqbVar4 = u92Var3.C0;
                                qd2Var.b = lqbVar4;
                                if (lqbVar4 != null) {
                                    if (qd2Var.a == null) {
                                        qd2Var.a = qd2Var.getMessagesController().O0(Long.valueOf(qd2Var.c));
                                    }
                                    qd2Var.d = new ArrayList();
                                    zsb zsbVar = lqbVar4.available_reactions;
                                    if (zsbVar instanceof atb) {
                                        qd2Var.w = (byte) 0;
                                    } else if (zsbVar instanceof btb) {
                                        qd2Var.w = (byte) 2;
                                    } else if (zsbVar instanceof ctb) {
                                        ctb ctbVar = (ctb) zsbVar;
                                        while (r9 < ctbVar.reactions.size()) {
                                            if (ctbVar.reactions.get(r9) instanceof vqc) {
                                                qd2Var.d.add(((vqc) ctbVar.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        qd2Var.w = (byte) 1;
                                    }
                                }
                                u92Var3.presentFragment(qd2Var);
                                break;
                            } else {
                                u92Var3.presentFragment(new f92(u92Var3.A0, u92Var3.C0));
                                break;
                            }
                        case 1:
                            Bundle h = dd8.h(9, "chatMode");
                            h.putLong("chat_id", u92Var3.A0);
                            h.putLong("welcome_messages_chat_id", u92Var3.A0);
                            u92Var3.presentFragment(new wu1(h));
                            break;
                        case 2:
                            q92 q92Var = u92Var3.V0;
                            long j32 = u92Var3.G0;
                            if (!u92Var3.s.g()) {
                                s8d b22 = j32 == 0 ? null : u92Var3.getMessagesController().b2(Long.valueOf(j32));
                                if (b22 == null) {
                                    iqb O0 = u92Var3.getMessagesController().O0(Long.valueOf(u92Var3.A0));
                                    wsb wsbVar = O0.photo;
                                    if (wsbVar != null && wsbVar.photo_big != null) {
                                        PhotoViewer.q0().U1(null, u92Var3, null);
                                        wsb wsbVar2 = O0.photo;
                                        int i9 = wsbVar2.dc_id;
                                        if (i9 != 0) {
                                            wsbVar2.photo_big.dc_id = i9;
                                        }
                                        lqb lqbVar5 = u92Var3.C0;
                                        if (lqbVar5 != null) {
                                            TLRPC.Photo photo = lqbVar5.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                tq5Var = tq5.h(u92Var3.C0.chat_photo.video_sizes.get(0), u92Var3.C0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.q0().n1(null, O0.photo.photo_big, null, tq5Var, null, null, null, 0, q92Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    q9d q9dVar = b22.photo;
                                    if (q9dVar != null && q9dVar.photo_big != null) {
                                        PhotoViewer.q0().U1(null, u92Var3, null);
                                        q9d q9dVar2 = b22.photo;
                                        int i10 = q9dVar2.dc_id;
                                        if (i10 != 0) {
                                            q9dVar2.photo_big.dc_id = i10;
                                        }
                                        PhotoViewer.q0().n1(null, b22.photo.photo_big, null, null, null, null, null, 0, q92Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 3:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", u92Var3.A0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            ig2 ig2Var = new ig2(bundle2);
                            ig2Var.J0(u92Var3.C0);
                            u92Var3.presentFragment(ig2Var);
                            break;
                        case 4:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("chat_id", u92Var3.A0);
                            bundle3.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            ig2 ig2Var2 = new ig2(bundle3);
                            ig2Var2.J0(u92Var3.C0);
                            u92Var3.presentFragment(ig2Var2);
                            break;
                        case 5:
                            u92Var3.presentFragment(new wv0(u92Var3.A0));
                            break;
                        case 6:
                            u92Var3.presentFragment(new mh1(-u92Var3.A0));
                            break;
                        case 7:
                            u92Var3.presentFragment(new vg1(u92Var3.B0));
                            break;
                        case 8:
                            u92Var3.presentFragment(t4b.l0(false, u92Var3.B0));
                            break;
                        case 9:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("bot_id", u92Var3.G0);
                            u92Var3.presentFragment(new yf1(bundle4));
                            break;
                        case 10:
                            u92Var3.presentFragment(new fc(u92Var3.G0));
                            break;
                        case 11:
                            j4h.u(view.getContext(), "https://t.me/BotFather?start=" + u92.l0(u92Var3.H0) + "-intro");
                            break;
                        case 12:
                            j4h.u(view.getContext(), "https://t.me/BotFather?start=" + u92.l0(u92Var3.H0) + "-commands");
                            break;
                        case 13:
                            u92Var3.u0();
                            break;
                        case 14:
                            j4h.u(view.getContext(), "https://t.me/BotFather?start=" + u92.l0(u92Var3.H0));
                            break;
                        case 15:
                            u92Var3.p0();
                            break;
                        case 16:
                            u92 u92Var4 = this.b;
                            sk.r(u92Var4, false, u92Var4.B0, null, false, true, true, false, new m92(u92Var4, (byte) 5));
                            break;
                        case 17:
                            if (pm.L1(u92Var3)) {
                                vg6 vg6Var = new vg6(4);
                                vg6Var.p0 = -u92Var3.A0;
                                lqb lqbVar6 = u92Var3.C0;
                                if (lqbVar6 != null) {
                                    xpb xpbVar = lqbVar6.location;
                                    if (xpbVar instanceof ypb) {
                                        vg6Var.L0 = (ypb) xpbVar;
                                    }
                                }
                                vg6Var.P0 = new m92(u92Var3, (byte) 7);
                                u92Var3.presentFragment(vg6Var);
                                break;
                            }
                            break;
                        case 18:
                            long j4 = u92Var3.A0;
                            rre rreVar7 = u92Var3.L;
                            ga2 ga2Var = new ga2(j4, rreVar7 != null && rreVar7.getVisibility() == 0);
                            lqb lqbVar7 = u92Var3.C0;
                            ga2Var.c0 = lqbVar7;
                            if (lqbVar7 != null) {
                                kxb kxbVar = lqbVar7.exported_invite;
                                if (kxbVar != null) {
                                    ga2Var.p0 = kxbVar;
                                } else {
                                    ga2Var.k0(false);
                                }
                            }
                            u92Var3.presentFragment(ga2Var);
                            break;
                        case 19:
                            ga2 ga2Var2 = new ga2(u92Var3.A0, false);
                            ga2Var2.u0 = true;
                            u92Var3.presentFragment(ga2Var2);
                            break;
                        case 20:
                            long j5 = u92Var3.A0;
                            wa2 wa2Var = new wa2(null);
                            wa2Var.w = new ArrayList();
                            wa2Var.S = false;
                            wa2Var.T = false;
                            wa2Var.I = j5;
                            iqb O02 = wa2Var.getMessagesController().O0(Long.valueOf(j5));
                            wa2Var.f = O02;
                            wa2Var.s = gd2.T(O02) && !wa2Var.f.megagroup;
                            wa2Var.h = u92Var3.C0;
                            u92Var3.presentFragment(wa2Var);
                            break;
                        case 21:
                            qo8 qo8Var = new qo8(u92Var3.A0);
                            qo8Var.s = new m92(u92Var3, b4);
                            u92Var3.presentFragment(qo8Var);
                            break;
                        case 22:
                            u92Var3.m0();
                            break;
                        case 23:
                            zf5 zf5Var = new zf5(-u92Var3.B0.id);
                            zf5Var.c = u92Var3.Q0;
                            zf5Var.p0 = u92Var3;
                            u92Var3.presentFragment(zf5Var);
                            break;
                        case 24:
                            Bundle bundle5 = new Bundle();
                            bundle5.putLong("chat_id", u92Var3.A0);
                            bundle5.putInt(TeXSymbolParser.TYPE_ATTR, (!(u92Var3.N0 || u92Var3.B0.gigagroup) || gd2.Y(u92Var3.B0)) ? 3 : 0);
                            ig2 ig2Var3 = new ig2(bundle5);
                            ig2Var3.J0(u92Var3.C0);
                            u92Var3.presentFragment(ig2Var3);
                            break;
                        default:
                            zn6 zn6Var = new zn6(u92Var3.A0, 0, 0L);
                            lqb lqbVar8 = u92Var3.C0;
                            zn6Var.t0(lqbVar8, lqbVar8.exported_invite);
                            u92Var3.presentFragment(zn6Var);
                            break;
                    }
                }
            });
            this.H.addView(this.g0, g2i.o(-1, -2));
        }
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.I = editTextBoldCursor;
        editTextBoldCursor.setTextSize(1, 16.0f);
        bwe.E(this.I, ave.B6);
        EditTextBoldCursor editTextBoldCursor2 = this.I;
        int i9 = ave.A6;
        bwe.X(editTextBoldCursor2, i9, null);
        int i10 = r23;
        this.I.setPadding(i10, i10, i10, pm.M(6.0f));
        this.I.setBackgroundDrawable(null);
        this.I.setGravity(rf6.a0 ? 5 : 3);
        this.I.setInputType(180225);
        this.I.setImeOptions(6);
        this.I.setEnabled(this.H0 != null || gd2.d(this.B0));
        EditTextBoldCursor editTextBoldCursor3 = this.I;
        editTextBoldCursor3.setFocusable(editTextBoldCursor3.isEnabled());
        this.I.setFilters(new InputFilter[]{new InputFilter.LengthFilter(ws7.d4)});
        this.I.setHint(rf6.M0(2131751383, "DescriptionOptionalPlaceholder"));
        bwe.u(this.I, i9);
        this.I.setCursorSize(pm.M(20.0f));
        this.I.setCursorWidth(1.5f);
        boolean isEnabled = this.I.isEnabled();
        LinearLayout linearLayout4 = this.H;
        EditTextBoldCursor editTextBoldCursor4 = this.I;
        if (isEnabled) {
            linearLayout4.addView(editTextBoldCursor4, g2i.k(23.0f, 15.0f, 23.0f, 9.0f, -1, -2));
        } else {
            linearLayout4.addView(editTextBoldCursor4, g2i.k(23.0f, 12.0f, 23.0f, 6.0f, -1, -2));
        }
        this.I.setOnEditorActionListener(new u6(this, (byte) 8));
        this.I.addTextChangedListener(new s92());
        iga igaVar = new iga(context);
        this.K = igaVar;
        t1Var.addView(igaVar, g2i.o(-1, -2));
        LinearLayout linearLayout5 = new LinearLayout(context);
        this.J = linearLayout5;
        linearLayout5.setOrientation(1);
        t1Var.addView(this.J, g2i.o(-1, -2));
        iqb iqbVar4 = this.B0;
        CharSequence charSequence = "";
        if (iqbVar4 != null) {
            if (iqbVar4.megagroup && ((lqbVar3 = this.C0) == null || lqbVar3.can_set_location)) {
                rre rreVar7 = new rre(context);
                this.L = rreVar7;
                bwe.Q(rreVar7, ave.L0(true), bwe.M(i8), bwe.M(ave.c6));
                this.J.addView(this.L, g2i.o(-1, -2));
                final byte b4 = 17;
                this.L.setOnClickListener(new View.OnClickListener(this) { // from class: g92
                    public final /* synthetic */ u92 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b32 = b4;
                        tq5 tq5Var = null;
                        byte b42 = 4;
                        u92 u92Var3 = this.b;
                        switch (b32) {
                            case 0:
                                if (!gd2.V(u92Var3.B0)) {
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("chat_id", u92Var3.A0);
                                    qd2 qd2Var = new qd2(bundle);
                                    lqb lqbVar4 = u92Var3.C0;
                                    qd2Var.b = lqbVar4;
                                    if (lqbVar4 != null) {
                                        if (qd2Var.a == null) {
                                            qd2Var.a = qd2Var.getMessagesController().O0(Long.valueOf(qd2Var.c));
                                        }
                                        qd2Var.d = new ArrayList();
                                        zsb zsbVar = lqbVar4.available_reactions;
                                        if (zsbVar instanceof atb) {
                                            qd2Var.w = (byte) 0;
                                        } else if (zsbVar instanceof btb) {
                                            qd2Var.w = (byte) 2;
                                        } else if (zsbVar instanceof ctb) {
                                            ctb ctbVar = (ctb) zsbVar;
                                            while (r9 < ctbVar.reactions.size()) {
                                                if (ctbVar.reactions.get(r9) instanceof vqc) {
                                                    qd2Var.d.add(((vqc) ctbVar.reactions.get(r9)).emoticon);
                                                }
                                                r9++;
                                            }
                                            qd2Var.w = (byte) 1;
                                        }
                                    }
                                    u92Var3.presentFragment(qd2Var);
                                    break;
                                } else {
                                    u92Var3.presentFragment(new f92(u92Var3.A0, u92Var3.C0));
                                    break;
                                }
                            case 1:
                                Bundle h = dd8.h(9, "chatMode");
                                h.putLong("chat_id", u92Var3.A0);
                                h.putLong("welcome_messages_chat_id", u92Var3.A0);
                                u92Var3.presentFragment(new wu1(h));
                                break;
                            case 2:
                                q92 q92Var = u92Var3.V0;
                                long j32 = u92Var3.G0;
                                if (!u92Var3.s.g()) {
                                    s8d b22 = j32 == 0 ? null : u92Var3.getMessagesController().b2(Long.valueOf(j32));
                                    if (b22 == null) {
                                        iqb O0 = u92Var3.getMessagesController().O0(Long.valueOf(u92Var3.A0));
                                        wsb wsbVar = O0.photo;
                                        if (wsbVar != null && wsbVar.photo_big != null) {
                                            PhotoViewer.q0().U1(null, u92Var3, null);
                                            wsb wsbVar2 = O0.photo;
                                            int i92 = wsbVar2.dc_id;
                                            if (i92 != 0) {
                                                wsbVar2.photo_big.dc_id = i92;
                                            }
                                            lqb lqbVar5 = u92Var3.C0;
                                            if (lqbVar5 != null) {
                                                TLRPC.Photo photo = lqbVar5.chat_photo;
                                                if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                    tq5Var = tq5.h(u92Var3.C0.chat_photo.video_sizes.get(0), u92Var3.C0.chat_photo);
                                                }
                                            }
                                            PhotoViewer.q0().n1(null, O0.photo.photo_big, null, tq5Var, null, null, null, 0, q92Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    } else {
                                        q9d q9dVar = b22.photo;
                                        if (q9dVar != null && q9dVar.photo_big != null) {
                                            PhotoViewer.q0().U1(null, u92Var3, null);
                                            q9d q9dVar2 = b22.photo;
                                            int i102 = q9dVar2.dc_id;
                                            if (i102 != 0) {
                                                q9dVar2.photo_big.dc_id = i102;
                                            }
                                            PhotoViewer.q0().n1(null, b22.photo.photo_big, null, null, null, null, null, 0, q92Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    }
                                }
                                break;
                            case 3:
                                Bundle bundle2 = new Bundle();
                                bundle2.putLong("chat_id", u92Var3.A0);
                                bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                ig2 ig2Var = new ig2(bundle2);
                                ig2Var.J0(u92Var3.C0);
                                u92Var3.presentFragment(ig2Var);
                                break;
                            case 4:
                                Bundle bundle3 = new Bundle();
                                bundle3.putLong("chat_id", u92Var3.A0);
                                bundle3.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                ig2 ig2Var2 = new ig2(bundle3);
                                ig2Var2.J0(u92Var3.C0);
                                u92Var3.presentFragment(ig2Var2);
                                break;
                            case 5:
                                u92Var3.presentFragment(new wv0(u92Var3.A0));
                                break;
                            case 6:
                                u92Var3.presentFragment(new mh1(-u92Var3.A0));
                                break;
                            case 7:
                                u92Var3.presentFragment(new vg1(u92Var3.B0));
                                break;
                            case 8:
                                u92Var3.presentFragment(t4b.l0(false, u92Var3.B0));
                                break;
                            case 9:
                                Bundle bundle4 = new Bundle();
                                bundle4.putLong("bot_id", u92Var3.G0);
                                u92Var3.presentFragment(new yf1(bundle4));
                                break;
                            case 10:
                                u92Var3.presentFragment(new fc(u92Var3.G0));
                                break;
                            case 11:
                                j4h.u(view.getContext(), "https://t.me/BotFather?start=" + u92.l0(u92Var3.H0) + "-intro");
                                break;
                            case 12:
                                j4h.u(view.getContext(), "https://t.me/BotFather?start=" + u92.l0(u92Var3.H0) + "-commands");
                                break;
                            case 13:
                                u92Var3.u0();
                                break;
                            case 14:
                                j4h.u(view.getContext(), "https://t.me/BotFather?start=" + u92.l0(u92Var3.H0));
                                break;
                            case 15:
                                u92Var3.p0();
                                break;
                            case 16:
                                u92 u92Var4 = this.b;
                                sk.r(u92Var4, false, u92Var4.B0, null, false, true, true, false, new m92(u92Var4, (byte) 5));
                                break;
                            case 17:
                                if (pm.L1(u92Var3)) {
                                    vg6 vg6Var = new vg6(4);
                                    vg6Var.p0 = -u92Var3.A0;
                                    lqb lqbVar6 = u92Var3.C0;
                                    if (lqbVar6 != null) {
                                        xpb xpbVar = lqbVar6.location;
                                        if (xpbVar instanceof ypb) {
                                            vg6Var.L0 = (ypb) xpbVar;
                                        }
                                    }
                                    vg6Var.P0 = new m92(u92Var3, (byte) 7);
                                    u92Var3.presentFragment(vg6Var);
                                    break;
                                }
                                break;
                            case 18:
                                long j4 = u92Var3.A0;
                                rre rreVar72 = u92Var3.L;
                                ga2 ga2Var = new ga2(j4, rreVar72 != null && rreVar72.getVisibility() == 0);
                                lqb lqbVar7 = u92Var3.C0;
                                ga2Var.c0 = lqbVar7;
                                if (lqbVar7 != null) {
                                    kxb kxbVar = lqbVar7.exported_invite;
                                    if (kxbVar != null) {
                                        ga2Var.p0 = kxbVar;
                                    } else {
                                        ga2Var.k0(false);
                                    }
                                }
                                u92Var3.presentFragment(ga2Var);
                                break;
                            case 19:
                                ga2 ga2Var2 = new ga2(u92Var3.A0, false);
                                ga2Var2.u0 = true;
                                u92Var3.presentFragment(ga2Var2);
                                break;
                            case 20:
                                long j5 = u92Var3.A0;
                                wa2 wa2Var = new wa2(null);
                                wa2Var.w = new ArrayList();
                                wa2Var.S = false;
                                wa2Var.T = false;
                                wa2Var.I = j5;
                                iqb O02 = wa2Var.getMessagesController().O0(Long.valueOf(j5));
                                wa2Var.f = O02;
                                wa2Var.s = gd2.T(O02) && !wa2Var.f.megagroup;
                                wa2Var.h = u92Var3.C0;
                                u92Var3.presentFragment(wa2Var);
                                break;
                            case 21:
                                qo8 qo8Var = new qo8(u92Var3.A0);
                                qo8Var.s = new m92(u92Var3, b42);
                                u92Var3.presentFragment(qo8Var);
                                break;
                            case 22:
                                u92Var3.m0();
                                break;
                            case 23:
                                zf5 zf5Var = new zf5(-u92Var3.B0.id);
                                zf5Var.c = u92Var3.Q0;
                                zf5Var.p0 = u92Var3;
                                u92Var3.presentFragment(zf5Var);
                                break;
                            case 24:
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", u92Var3.A0);
                                bundle5.putInt(TeXSymbolParser.TYPE_ATTR, (!(u92Var3.N0 || u92Var3.B0.gigagroup) || gd2.Y(u92Var3.B0)) ? 3 : 0);
                                ig2 ig2Var3 = new ig2(bundle5);
                                ig2Var3.J0(u92Var3.C0);
                                u92Var3.presentFragment(ig2Var3);
                                break;
                            default:
                                zn6 zn6Var = new zn6(u92Var3.A0, 0, 0L);
                                lqb lqbVar8 = u92Var3.C0;
                                zn6Var.t0(lqbVar8, lqbVar8.exported_invite);
                                u92Var3.presentFragment(zn6Var);
                                break;
                        }
                    }
                });
            }
            iqb iqbVar5 = this.B0;
            if (iqbVar5.creator) {
                lqb lqbVar4 = this.C0;
                if (lqbVar4 == null || lqbVar4.can_set_username) {
                    rre rreVar8 = new rre(context);
                    this.M = rreVar8;
                    bwe.Q(rreVar8, ave.L0(true), bwe.M(i8), bwe.M(ave.c6));
                    this.J.addView(this.M, g2i.o(-1, -2));
                    final byte b5 = 18;
                    this.M.setOnClickListener(new View.OnClickListener(this) { // from class: g92
                        public final /* synthetic */ u92 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b32 = b5;
                            tq5 tq5Var = null;
                            byte b42 = 4;
                            u92 u92Var3 = this.b;
                            switch (b32) {
                                case 0:
                                    if (!gd2.V(u92Var3.B0)) {
                                        Bundle bundle = new Bundle();
                                        bundle.putLong("chat_id", u92Var3.A0);
                                        qd2 qd2Var = new qd2(bundle);
                                        lqb lqbVar42 = u92Var3.C0;
                                        qd2Var.b = lqbVar42;
                                        if (lqbVar42 != null) {
                                            if (qd2Var.a == null) {
                                                qd2Var.a = qd2Var.getMessagesController().O0(Long.valueOf(qd2Var.c));
                                            }
                                            qd2Var.d = new ArrayList();
                                            zsb zsbVar = lqbVar42.available_reactions;
                                            if (zsbVar instanceof atb) {
                                                qd2Var.w = (byte) 0;
                                            } else if (zsbVar instanceof btb) {
                                                qd2Var.w = (byte) 2;
                                            } else if (zsbVar instanceof ctb) {
                                                ctb ctbVar = (ctb) zsbVar;
                                                while (r9 < ctbVar.reactions.size()) {
                                                    if (ctbVar.reactions.get(r9) instanceof vqc) {
                                                        qd2Var.d.add(((vqc) ctbVar.reactions.get(r9)).emoticon);
                                                    }
                                                    r9++;
                                                }
                                                qd2Var.w = (byte) 1;
                                            }
                                        }
                                        u92Var3.presentFragment(qd2Var);
                                        break;
                                    } else {
                                        u92Var3.presentFragment(new f92(u92Var3.A0, u92Var3.C0));
                                        break;
                                    }
                                case 1:
                                    Bundle h = dd8.h(9, "chatMode");
                                    h.putLong("chat_id", u92Var3.A0);
                                    h.putLong("welcome_messages_chat_id", u92Var3.A0);
                                    u92Var3.presentFragment(new wu1(h));
                                    break;
                                case 2:
                                    q92 q92Var = u92Var3.V0;
                                    long j32 = u92Var3.G0;
                                    if (!u92Var3.s.g()) {
                                        s8d b22 = j32 == 0 ? null : u92Var3.getMessagesController().b2(Long.valueOf(j32));
                                        if (b22 == null) {
                                            iqb O0 = u92Var3.getMessagesController().O0(Long.valueOf(u92Var3.A0));
                                            wsb wsbVar = O0.photo;
                                            if (wsbVar != null && wsbVar.photo_big != null) {
                                                PhotoViewer.q0().U1(null, u92Var3, null);
                                                wsb wsbVar2 = O0.photo;
                                                int i92 = wsbVar2.dc_id;
                                                if (i92 != 0) {
                                                    wsbVar2.photo_big.dc_id = i92;
                                                }
                                                lqb lqbVar5 = u92Var3.C0;
                                                if (lqbVar5 != null) {
                                                    TLRPC.Photo photo = lqbVar5.chat_photo;
                                                    if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                        tq5Var = tq5.h(u92Var3.C0.chat_photo.video_sizes.get(0), u92Var3.C0.chat_photo);
                                                    }
                                                }
                                                PhotoViewer.q0().n1(null, O0.photo.photo_big, null, tq5Var, null, null, null, 0, q92Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        } else {
                                            q9d q9dVar = b22.photo;
                                            if (q9dVar != null && q9dVar.photo_big != null) {
                                                PhotoViewer.q0().U1(null, u92Var3, null);
                                                q9d q9dVar2 = b22.photo;
                                                int i102 = q9dVar2.dc_id;
                                                if (i102 != 0) {
                                                    q9dVar2.photo_big.dc_id = i102;
                                                }
                                                PhotoViewer.q0().n1(null, b22.photo.photo_big, null, null, null, null, null, 0, q92Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        }
                                    }
                                    break;
                                case 3:
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putLong("chat_id", u92Var3.A0);
                                    bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                    ig2 ig2Var = new ig2(bundle2);
                                    ig2Var.J0(u92Var3.C0);
                                    u92Var3.presentFragment(ig2Var);
                                    break;
                                case 4:
                                    Bundle bundle3 = new Bundle();
                                    bundle3.putLong("chat_id", u92Var3.A0);
                                    bundle3.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                    ig2 ig2Var2 = new ig2(bundle3);
                                    ig2Var2.J0(u92Var3.C0);
                                    u92Var3.presentFragment(ig2Var2);
                                    break;
                                case 5:
                                    u92Var3.presentFragment(new wv0(u92Var3.A0));
                                    break;
                                case 6:
                                    u92Var3.presentFragment(new mh1(-u92Var3.A0));
                                    break;
                                case 7:
                                    u92Var3.presentFragment(new vg1(u92Var3.B0));
                                    break;
                                case 8:
                                    u92Var3.presentFragment(t4b.l0(false, u92Var3.B0));
                                    break;
                                case 9:
                                    Bundle bundle4 = new Bundle();
                                    bundle4.putLong("bot_id", u92Var3.G0);
                                    u92Var3.presentFragment(new yf1(bundle4));
                                    break;
                                case 10:
                                    u92Var3.presentFragment(new fc(u92Var3.G0));
                                    break;
                                case 11:
                                    j4h.u(view.getContext(), "https://t.me/BotFather?start=" + u92.l0(u92Var3.H0) + "-intro");
                                    break;
                                case 12:
                                    j4h.u(view.getContext(), "https://t.me/BotFather?start=" + u92.l0(u92Var3.H0) + "-commands");
                                    break;
                                case 13:
                                    u92Var3.u0();
                                    break;
                                case 14:
                                    j4h.u(view.getContext(), "https://t.me/BotFather?start=" + u92.l0(u92Var3.H0));
                                    break;
                                case 15:
                                    u92Var3.p0();
                                    break;
                                case 16:
                                    u92 u92Var4 = this.b;
                                    sk.r(u92Var4, false, u92Var4.B0, null, false, true, true, false, new m92(u92Var4, (byte) 5));
                                    break;
                                case 17:
                                    if (pm.L1(u92Var3)) {
                                        vg6 vg6Var = new vg6(4);
                                        vg6Var.p0 = -u92Var3.A0;
                                        lqb lqbVar6 = u92Var3.C0;
                                        if (lqbVar6 != null) {
                                            xpb xpbVar = lqbVar6.location;
                                            if (xpbVar instanceof ypb) {
                                                vg6Var.L0 = (ypb) xpbVar;
                                            }
                                        }
                                        vg6Var.P0 = new m92(u92Var3, (byte) 7);
                                        u92Var3.presentFragment(vg6Var);
                                        break;
                                    }
                                    break;
                                case 18:
                                    long j4 = u92Var3.A0;
                                    rre rreVar72 = u92Var3.L;
                                    ga2 ga2Var = new ga2(j4, rreVar72 != null && rreVar72.getVisibility() == 0);
                                    lqb lqbVar7 = u92Var3.C0;
                                    ga2Var.c0 = lqbVar7;
                                    if (lqbVar7 != null) {
                                        kxb kxbVar = lqbVar7.exported_invite;
                                        if (kxbVar != null) {
                                            ga2Var.p0 = kxbVar;
                                        } else {
                                            ga2Var.k0(false);
                                        }
                                    }
                                    u92Var3.presentFragment(ga2Var);
                                    break;
                                case 19:
                                    ga2 ga2Var2 = new ga2(u92Var3.A0, false);
                                    ga2Var2.u0 = true;
                                    u92Var3.presentFragment(ga2Var2);
                                    break;
                                case 20:
                                    long j5 = u92Var3.A0;
                                    wa2 wa2Var = new wa2(null);
                                    wa2Var.w = new ArrayList();
                                    wa2Var.S = false;
                                    wa2Var.T = false;
                                    wa2Var.I = j5;
                                    iqb O02 = wa2Var.getMessagesController().O0(Long.valueOf(j5));
                                    wa2Var.f = O02;
                                    wa2Var.s = gd2.T(O02) && !wa2Var.f.megagroup;
                                    wa2Var.h = u92Var3.C0;
                                    u92Var3.presentFragment(wa2Var);
                                    break;
                                case 21:
                                    qo8 qo8Var = new qo8(u92Var3.A0);
                                    qo8Var.s = new m92(u92Var3, b42);
                                    u92Var3.presentFragment(qo8Var);
                                    break;
                                case 22:
                                    u92Var3.m0();
                                    break;
                                case 23:
                                    zf5 zf5Var = new zf5(-u92Var3.B0.id);
                                    zf5Var.c = u92Var3.Q0;
                                    zf5Var.p0 = u92Var3;
                                    u92Var3.presentFragment(zf5Var);
                                    break;
                                case 24:
                                    Bundle bundle5 = new Bundle();
                                    bundle5.putLong("chat_id", u92Var3.A0);
                                    bundle5.putInt(TeXSymbolParser.TYPE_ATTR, (!(u92Var3.N0 || u92Var3.B0.gigagroup) || gd2.Y(u92Var3.B0)) ? 3 : 0);
                                    ig2 ig2Var3 = new ig2(bundle5);
                                    ig2Var3.J0(u92Var3.C0);
                                    u92Var3.presentFragment(ig2Var3);
                                    break;
                                default:
                                    zn6 zn6Var = new zn6(u92Var3.A0, 0, 0L);
                                    lqb lqbVar8 = u92Var3.C0;
                                    zn6Var.t0(lqbVar8, lqbVar8.exported_invite);
                                    u92Var3.presentFragment(zn6Var);
                                    break;
                            }
                        }
                    });
                }
            } else if (gd2.T(iqbVar5) && gd2.N(this.B0) && ga2.l0(this.B0)) {
                rre rreVar9 = new rre(context);
                this.N = rreVar9;
                bwe.Q(rreVar9, ave.L0(true), bwe.M(i8), bwe.M(ave.c6));
                this.N.o(R.drawable.msg_link2, rf6.L0(2131752372), true);
                this.J.addView(this.N, g2i.o(-1, -2));
                final byte b6 = 19;
                this.N.setOnClickListener(new View.OnClickListener(this) { // from class: g92
                    public final /* synthetic */ u92 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b32 = b6;
                        tq5 tq5Var = null;
                        byte b42 = 4;
                        u92 u92Var3 = this.b;
                        switch (b32) {
                            case 0:
                                if (!gd2.V(u92Var3.B0)) {
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("chat_id", u92Var3.A0);
                                    qd2 qd2Var = new qd2(bundle);
                                    lqb lqbVar42 = u92Var3.C0;
                                    qd2Var.b = lqbVar42;
                                    if (lqbVar42 != null) {
                                        if (qd2Var.a == null) {
                                            qd2Var.a = qd2Var.getMessagesController().O0(Long.valueOf(qd2Var.c));
                                        }
                                        qd2Var.d = new ArrayList();
                                        zsb zsbVar = lqbVar42.available_reactions;
                                        if (zsbVar instanceof atb) {
                                            qd2Var.w = (byte) 0;
                                        } else if (zsbVar instanceof btb) {
                                            qd2Var.w = (byte) 2;
                                        } else if (zsbVar instanceof ctb) {
                                            ctb ctbVar = (ctb) zsbVar;
                                            while (r9 < ctbVar.reactions.size()) {
                                                if (ctbVar.reactions.get(r9) instanceof vqc) {
                                                    qd2Var.d.add(((vqc) ctbVar.reactions.get(r9)).emoticon);
                                                }
                                                r9++;
                                            }
                                            qd2Var.w = (byte) 1;
                                        }
                                    }
                                    u92Var3.presentFragment(qd2Var);
                                    break;
                                } else {
                                    u92Var3.presentFragment(new f92(u92Var3.A0, u92Var3.C0));
                                    break;
                                }
                            case 1:
                                Bundle h = dd8.h(9, "chatMode");
                                h.putLong("chat_id", u92Var3.A0);
                                h.putLong("welcome_messages_chat_id", u92Var3.A0);
                                u92Var3.presentFragment(new wu1(h));
                                break;
                            case 2:
                                q92 q92Var = u92Var3.V0;
                                long j32 = u92Var3.G0;
                                if (!u92Var3.s.g()) {
                                    s8d b22 = j32 == 0 ? null : u92Var3.getMessagesController().b2(Long.valueOf(j32));
                                    if (b22 == null) {
                                        iqb O0 = u92Var3.getMessagesController().O0(Long.valueOf(u92Var3.A0));
                                        wsb wsbVar = O0.photo;
                                        if (wsbVar != null && wsbVar.photo_big != null) {
                                            PhotoViewer.q0().U1(null, u92Var3, null);
                                            wsb wsbVar2 = O0.photo;
                                            int i92 = wsbVar2.dc_id;
                                            if (i92 != 0) {
                                                wsbVar2.photo_big.dc_id = i92;
                                            }
                                            lqb lqbVar5 = u92Var3.C0;
                                            if (lqbVar5 != null) {
                                                TLRPC.Photo photo = lqbVar5.chat_photo;
                                                if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                    tq5Var = tq5.h(u92Var3.C0.chat_photo.video_sizes.get(0), u92Var3.C0.chat_photo);
                                                }
                                            }
                                            PhotoViewer.q0().n1(null, O0.photo.photo_big, null, tq5Var, null, null, null, 0, q92Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    } else {
                                        q9d q9dVar = b22.photo;
                                        if (q9dVar != null && q9dVar.photo_big != null) {
                                            PhotoViewer.q0().U1(null, u92Var3, null);
                                            q9d q9dVar2 = b22.photo;
                                            int i102 = q9dVar2.dc_id;
                                            if (i102 != 0) {
                                                q9dVar2.photo_big.dc_id = i102;
                                            }
                                            PhotoViewer.q0().n1(null, b22.photo.photo_big, null, null, null, null, null, 0, q92Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    }
                                }
                                break;
                            case 3:
                                Bundle bundle2 = new Bundle();
                                bundle2.putLong("chat_id", u92Var3.A0);
                                bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                ig2 ig2Var = new ig2(bundle2);
                                ig2Var.J0(u92Var3.C0);
                                u92Var3.presentFragment(ig2Var);
                                break;
                            case 4:
                                Bundle bundle3 = new Bundle();
                                bundle3.putLong("chat_id", u92Var3.A0);
                                bundle3.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                ig2 ig2Var2 = new ig2(bundle3);
                                ig2Var2.J0(u92Var3.C0);
                                u92Var3.presentFragment(ig2Var2);
                                break;
                            case 5:
                                u92Var3.presentFragment(new wv0(u92Var3.A0));
                                break;
                            case 6:
                                u92Var3.presentFragment(new mh1(-u92Var3.A0));
                                break;
                            case 7:
                                u92Var3.presentFragment(new vg1(u92Var3.B0));
                                break;
                            case 8:
                                u92Var3.presentFragment(t4b.l0(false, u92Var3.B0));
                                break;
                            case 9:
                                Bundle bundle4 = new Bundle();
                                bundle4.putLong("bot_id", u92Var3.G0);
                                u92Var3.presentFragment(new yf1(bundle4));
                                break;
                            case 10:
                                u92Var3.presentFragment(new fc(u92Var3.G0));
                                break;
                            case 11:
                                j4h.u(view.getContext(), "https://t.me/BotFather?start=" + u92.l0(u92Var3.H0) + "-intro");
                                break;
                            case 12:
                                j4h.u(view.getContext(), "https://t.me/BotFather?start=" + u92.l0(u92Var3.H0) + "-commands");
                                break;
                            case 13:
                                u92Var3.u0();
                                break;
                            case 14:
                                j4h.u(view.getContext(), "https://t.me/BotFather?start=" + u92.l0(u92Var3.H0));
                                break;
                            case 15:
                                u92Var3.p0();
                                break;
                            case 16:
                                u92 u92Var4 = this.b;
                                sk.r(u92Var4, false, u92Var4.B0, null, false, true, true, false, new m92(u92Var4, (byte) 5));
                                break;
                            case 17:
                                if (pm.L1(u92Var3)) {
                                    vg6 vg6Var = new vg6(4);
                                    vg6Var.p0 = -u92Var3.A0;
                                    lqb lqbVar6 = u92Var3.C0;
                                    if (lqbVar6 != null) {
                                        xpb xpbVar = lqbVar6.location;
                                        if (xpbVar instanceof ypb) {
                                            vg6Var.L0 = (ypb) xpbVar;
                                        }
                                    }
                                    vg6Var.P0 = new m92(u92Var3, (byte) 7);
                                    u92Var3.presentFragment(vg6Var);
                                    break;
                                }
                                break;
                            case 18:
                                long j4 = u92Var3.A0;
                                rre rreVar72 = u92Var3.L;
                                ga2 ga2Var = new ga2(j4, rreVar72 != null && rreVar72.getVisibility() == 0);
                                lqb lqbVar7 = u92Var3.C0;
                                ga2Var.c0 = lqbVar7;
                                if (lqbVar7 != null) {
                                    kxb kxbVar = lqbVar7.exported_invite;
                                    if (kxbVar != null) {
                                        ga2Var.p0 = kxbVar;
                                    } else {
                                        ga2Var.k0(false);
                                    }
                                }
                                u92Var3.presentFragment(ga2Var);
                                break;
                            case 19:
                                ga2 ga2Var2 = new ga2(u92Var3.A0, false);
                                ga2Var2.u0 = true;
                                u92Var3.presentFragment(ga2Var2);
                                break;
                            case 20:
                                long j5 = u92Var3.A0;
                                wa2 wa2Var = new wa2(null);
                                wa2Var.w = new ArrayList();
                                wa2Var.S = false;
                                wa2Var.T = false;
                                wa2Var.I = j5;
                                iqb O02 = wa2Var.getMessagesController().O0(Long.valueOf(j5));
                                wa2Var.f = O02;
                                wa2Var.s = gd2.T(O02) && !wa2Var.f.megagroup;
                                wa2Var.h = u92Var3.C0;
                                u92Var3.presentFragment(wa2Var);
                                break;
                            case 21:
                                qo8 qo8Var = new qo8(u92Var3.A0);
                                qo8Var.s = new m92(u92Var3, b42);
                                u92Var3.presentFragment(qo8Var);
                                break;
                            case 22:
                                u92Var3.m0();
                                break;
                            case 23:
                                zf5 zf5Var = new zf5(-u92Var3.B0.id);
                                zf5Var.c = u92Var3.Q0;
                                zf5Var.p0 = u92Var3;
                                u92Var3.presentFragment(zf5Var);
                                break;
                            case 24:
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", u92Var3.A0);
                                bundle5.putInt(TeXSymbolParser.TYPE_ATTR, (!(u92Var3.N0 || u92Var3.B0.gigagroup) || gd2.Y(u92Var3.B0)) ? 3 : 0);
                                ig2 ig2Var3 = new ig2(bundle5);
                                ig2Var3.J0(u92Var3.C0);
                                u92Var3.presentFragment(ig2Var3);
                                break;
                            default:
                                zn6 zn6Var = new zn6(u92Var3.A0, 0, 0L);
                                lqb lqbVar8 = u92Var3.C0;
                                zn6Var.t0(lqbVar8, lqbVar8.exported_invite);
                                u92Var3.presentFragment(zn6Var);
                                break;
                        }
                    }
                });
            }
            if (gd2.T(this.B0) && ((this.N0 && gd2.y(1, this.B0)) || (!this.N0 && gd2.y(0, this.B0)))) {
                rre rreVar10 = new rre(context);
                this.O = rreVar10;
                bwe.Q(rreVar10, ave.L0(true), bwe.M(i8), bwe.M(ave.c6));
                this.J.addView(this.O, g2i.o(-1, -2));
                final byte b7 = 20;
                this.O.setOnClickListener(new View.OnClickListener(this) { // from class: g92
                    public final /* synthetic */ u92 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b32 = b7;
                        tq5 tq5Var = null;
                        byte b42 = 4;
                        u92 u92Var3 = this.b;
                        switch (b32) {
                            case 0:
                                if (!gd2.V(u92Var3.B0)) {
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("chat_id", u92Var3.A0);
                                    qd2 qd2Var = new qd2(bundle);
                                    lqb lqbVar42 = u92Var3.C0;
                                    qd2Var.b = lqbVar42;
                                    if (lqbVar42 != null) {
                                        if (qd2Var.a == null) {
                                            qd2Var.a = qd2Var.getMessagesController().O0(Long.valueOf(qd2Var.c));
                                        }
                                        qd2Var.d = new ArrayList();
                                        zsb zsbVar = lqbVar42.available_reactions;
                                        if (zsbVar instanceof atb) {
                                            qd2Var.w = (byte) 0;
                                        } else if (zsbVar instanceof btb) {
                                            qd2Var.w = (byte) 2;
                                        } else if (zsbVar instanceof ctb) {
                                            ctb ctbVar = (ctb) zsbVar;
                                            while (r9 < ctbVar.reactions.size()) {
                                                if (ctbVar.reactions.get(r9) instanceof vqc) {
                                                    qd2Var.d.add(((vqc) ctbVar.reactions.get(r9)).emoticon);
                                                }
                                                r9++;
                                            }
                                            qd2Var.w = (byte) 1;
                                        }
                                    }
                                    u92Var3.presentFragment(qd2Var);
                                    break;
                                } else {
                                    u92Var3.presentFragment(new f92(u92Var3.A0, u92Var3.C0));
                                    break;
                                }
                            case 1:
                                Bundle h = dd8.h(9, "chatMode");
                                h.putLong("chat_id", u92Var3.A0);
                                h.putLong("welcome_messages_chat_id", u92Var3.A0);
                                u92Var3.presentFragment(new wu1(h));
                                break;
                            case 2:
                                q92 q92Var = u92Var3.V0;
                                long j32 = u92Var3.G0;
                                if (!u92Var3.s.g()) {
                                    s8d b22 = j32 == 0 ? null : u92Var3.getMessagesController().b2(Long.valueOf(j32));
                                    if (b22 == null) {
                                        iqb O0 = u92Var3.getMessagesController().O0(Long.valueOf(u92Var3.A0));
                                        wsb wsbVar = O0.photo;
                                        if (wsbVar != null && wsbVar.photo_big != null) {
                                            PhotoViewer.q0().U1(null, u92Var3, null);
                                            wsb wsbVar2 = O0.photo;
                                            int i92 = wsbVar2.dc_id;
                                            if (i92 != 0) {
                                                wsbVar2.photo_big.dc_id = i92;
                                            }
                                            lqb lqbVar5 = u92Var3.C0;
                                            if (lqbVar5 != null) {
                                                TLRPC.Photo photo = lqbVar5.chat_photo;
                                                if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                    tq5Var = tq5.h(u92Var3.C0.chat_photo.video_sizes.get(0), u92Var3.C0.chat_photo);
                                                }
                                            }
                                            PhotoViewer.q0().n1(null, O0.photo.photo_big, null, tq5Var, null, null, null, 0, q92Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    } else {
                                        q9d q9dVar = b22.photo;
                                        if (q9dVar != null && q9dVar.photo_big != null) {
                                            PhotoViewer.q0().U1(null, u92Var3, null);
                                            q9d q9dVar2 = b22.photo;
                                            int i102 = q9dVar2.dc_id;
                                            if (i102 != 0) {
                                                q9dVar2.photo_big.dc_id = i102;
                                            }
                                            PhotoViewer.q0().n1(null, b22.photo.photo_big, null, null, null, null, null, 0, q92Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    }
                                }
                                break;
                            case 3:
                                Bundle bundle2 = new Bundle();
                                bundle2.putLong("chat_id", u92Var3.A0);
                                bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                ig2 ig2Var = new ig2(bundle2);
                                ig2Var.J0(u92Var3.C0);
                                u92Var3.presentFragment(ig2Var);
                                break;
                            case 4:
                                Bundle bundle3 = new Bundle();
                                bundle3.putLong("chat_id", u92Var3.A0);
                                bundle3.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                ig2 ig2Var2 = new ig2(bundle3);
                                ig2Var2.J0(u92Var3.C0);
                                u92Var3.presentFragment(ig2Var2);
                                break;
                            case 5:
                                u92Var3.presentFragment(new wv0(u92Var3.A0));
                                break;
                            case 6:
                                u92Var3.presentFragment(new mh1(-u92Var3.A0));
                                break;
                            case 7:
                                u92Var3.presentFragment(new vg1(u92Var3.B0));
                                break;
                            case 8:
                                u92Var3.presentFragment(t4b.l0(false, u92Var3.B0));
                                break;
                            case 9:
                                Bundle bundle4 = new Bundle();
                                bundle4.putLong("bot_id", u92Var3.G0);
                                u92Var3.presentFragment(new yf1(bundle4));
                                break;
                            case 10:
                                u92Var3.presentFragment(new fc(u92Var3.G0));
                                break;
                            case 11:
                                j4h.u(view.getContext(), "https://t.me/BotFather?start=" + u92.l0(u92Var3.H0) + "-intro");
                                break;
                            case 12:
                                j4h.u(view.getContext(), "https://t.me/BotFather?start=" + u92.l0(u92Var3.H0) + "-commands");
                                break;
                            case 13:
                                u92Var3.u0();
                                break;
                            case 14:
                                j4h.u(view.getContext(), "https://t.me/BotFather?start=" + u92.l0(u92Var3.H0));
                                break;
                            case 15:
                                u92Var3.p0();
                                break;
                            case 16:
                                u92 u92Var4 = this.b;
                                sk.r(u92Var4, false, u92Var4.B0, null, false, true, true, false, new m92(u92Var4, (byte) 5));
                                break;
                            case 17:
                                if (pm.L1(u92Var3)) {
                                    vg6 vg6Var = new vg6(4);
                                    vg6Var.p0 = -u92Var3.A0;
                                    lqb lqbVar6 = u92Var3.C0;
                                    if (lqbVar6 != null) {
                                        xpb xpbVar = lqbVar6.location;
                                        if (xpbVar instanceof ypb) {
                                            vg6Var.L0 = (ypb) xpbVar;
                                        }
                                    }
                                    vg6Var.P0 = new m92(u92Var3, (byte) 7);
                                    u92Var3.presentFragment(vg6Var);
                                    break;
                                }
                                break;
                            case 18:
                                long j4 = u92Var3.A0;
                                rre rreVar72 = u92Var3.L;
                                ga2 ga2Var = new ga2(j4, rreVar72 != null && rreVar72.getVisibility() == 0);
                                lqb lqbVar7 = u92Var3.C0;
                                ga2Var.c0 = lqbVar7;
                                if (lqbVar7 != null) {
                                    kxb kxbVar = lqbVar7.exported_invite;
                                    if (kxbVar != null) {
                                        ga2Var.p0 = kxbVar;
                                    } else {
                                        ga2Var.k0(false);
                                    }
                                }
                                u92Var3.presentFragment(ga2Var);
                                break;
                            case 19:
                                ga2 ga2Var2 = new ga2(u92Var3.A0, false);
                                ga2Var2.u0 = true;
                                u92Var3.presentFragment(ga2Var2);
                                break;
                            case 20:
                                long j5 = u92Var3.A0;
                                wa2 wa2Var = new wa2(null);
                                wa2Var.w = new ArrayList();
                                wa2Var.S = false;
                                wa2Var.T = false;
                                wa2Var.I = j5;
                                iqb O02 = wa2Var.getMessagesController().O0(Long.valueOf(j5));
                                wa2Var.f = O02;
                                wa2Var.s = gd2.T(O02) && !wa2Var.f.megagroup;
                                wa2Var.h = u92Var3.C0;
                                u92Var3.presentFragment(wa2Var);
                                break;
                            case 21:
                                qo8 qo8Var = new qo8(u92Var3.A0);
                                qo8Var.s = new m92(u92Var3, b42);
                                u92Var3.presentFragment(qo8Var);
                                break;
                            case 22:
                                u92Var3.m0();
                                break;
                            case 23:
                                zf5 zf5Var = new zf5(-u92Var3.B0.id);
                                zf5Var.c = u92Var3.Q0;
                                zf5Var.p0 = u92Var3;
                                u92Var3.presentFragment(zf5Var);
                                break;
                            case 24:
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", u92Var3.A0);
                                bundle5.putInt(TeXSymbolParser.TYPE_ATTR, (!(u92Var3.N0 || u92Var3.B0.gigagroup) || gd2.Y(u92Var3.B0)) ? 3 : 0);
                                ig2 ig2Var3 = new ig2(bundle5);
                                ig2Var3.J0(u92Var3.C0);
                                u92Var3.presentFragment(ig2Var3);
                                break;
                            default:
                                zn6 zn6Var = new zn6(u92Var3.A0, 0, 0L);
                                lqb lqbVar8 = u92Var3.C0;
                                zn6Var.t0(lqbVar8, lqbVar8.exported_invite);
                                u92Var3.presentFragment(zn6Var);
                                break;
                        }
                    }
                });
            }
            if (gd2.V(this.B0) && this.N0 && gd2.y(1, this.B0)) {
                rre rreVar11 = new rre(context);
                this.P = rreVar11;
                bwe.Q(rreVar11, ave.L0(true), bwe.M(i8), bwe.M(ave.c6));
                this.P.s(rf6.L0(2131746627), "", R.drawable.msg_markunread, true);
                i7 = -1;
                this.J.addView(this.P, g2i.o(-1, -2));
                final byte b8 = 21;
                this.P.setOnClickListener(new View.OnClickListener(this) { // from class: g92
                    public final /* synthetic */ u92 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b32 = b8;
                        tq5 tq5Var = null;
                        byte b42 = 4;
                        u92 u92Var3 = this.b;
                        switch (b32) {
                            case 0:
                                if (!gd2.V(u92Var3.B0)) {
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("chat_id", u92Var3.A0);
                                    qd2 qd2Var = new qd2(bundle);
                                    lqb lqbVar42 = u92Var3.C0;
                                    qd2Var.b = lqbVar42;
                                    if (lqbVar42 != null) {
                                        if (qd2Var.a == null) {
                                            qd2Var.a = qd2Var.getMessagesController().O0(Long.valueOf(qd2Var.c));
                                        }
                                        qd2Var.d = new ArrayList();
                                        zsb zsbVar = lqbVar42.available_reactions;
                                        if (zsbVar instanceof atb) {
                                            qd2Var.w = (byte) 0;
                                        } else if (zsbVar instanceof btb) {
                                            qd2Var.w = (byte) 2;
                                        } else if (zsbVar instanceof ctb) {
                                            ctb ctbVar = (ctb) zsbVar;
                                            while (r9 < ctbVar.reactions.size()) {
                                                if (ctbVar.reactions.get(r9) instanceof vqc) {
                                                    qd2Var.d.add(((vqc) ctbVar.reactions.get(r9)).emoticon);
                                                }
                                                r9++;
                                            }
                                            qd2Var.w = (byte) 1;
                                        }
                                    }
                                    u92Var3.presentFragment(qd2Var);
                                    break;
                                } else {
                                    u92Var3.presentFragment(new f92(u92Var3.A0, u92Var3.C0));
                                    break;
                                }
                            case 1:
                                Bundle h = dd8.h(9, "chatMode");
                                h.putLong("chat_id", u92Var3.A0);
                                h.putLong("welcome_messages_chat_id", u92Var3.A0);
                                u92Var3.presentFragment(new wu1(h));
                                break;
                            case 2:
                                q92 q92Var = u92Var3.V0;
                                long j32 = u92Var3.G0;
                                if (!u92Var3.s.g()) {
                                    s8d b22 = j32 == 0 ? null : u92Var3.getMessagesController().b2(Long.valueOf(j32));
                                    if (b22 == null) {
                                        iqb O0 = u92Var3.getMessagesController().O0(Long.valueOf(u92Var3.A0));
                                        wsb wsbVar = O0.photo;
                                        if (wsbVar != null && wsbVar.photo_big != null) {
                                            PhotoViewer.q0().U1(null, u92Var3, null);
                                            wsb wsbVar2 = O0.photo;
                                            int i92 = wsbVar2.dc_id;
                                            if (i92 != 0) {
                                                wsbVar2.photo_big.dc_id = i92;
                                            }
                                            lqb lqbVar5 = u92Var3.C0;
                                            if (lqbVar5 != null) {
                                                TLRPC.Photo photo = lqbVar5.chat_photo;
                                                if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                    tq5Var = tq5.h(u92Var3.C0.chat_photo.video_sizes.get(0), u92Var3.C0.chat_photo);
                                                }
                                            }
                                            PhotoViewer.q0().n1(null, O0.photo.photo_big, null, tq5Var, null, null, null, 0, q92Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    } else {
                                        q9d q9dVar = b22.photo;
                                        if (q9dVar != null && q9dVar.photo_big != null) {
                                            PhotoViewer.q0().U1(null, u92Var3, null);
                                            q9d q9dVar2 = b22.photo;
                                            int i102 = q9dVar2.dc_id;
                                            if (i102 != 0) {
                                                q9dVar2.photo_big.dc_id = i102;
                                            }
                                            PhotoViewer.q0().n1(null, b22.photo.photo_big, null, null, null, null, null, 0, q92Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    }
                                }
                                break;
                            case 3:
                                Bundle bundle2 = new Bundle();
                                bundle2.putLong("chat_id", u92Var3.A0);
                                bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                ig2 ig2Var = new ig2(bundle2);
                                ig2Var.J0(u92Var3.C0);
                                u92Var3.presentFragment(ig2Var);
                                break;
                            case 4:
                                Bundle bundle3 = new Bundle();
                                bundle3.putLong("chat_id", u92Var3.A0);
                                bundle3.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                ig2 ig2Var2 = new ig2(bundle3);
                                ig2Var2.J0(u92Var3.C0);
                                u92Var3.presentFragment(ig2Var2);
                                break;
                            case 5:
                                u92Var3.presentFragment(new wv0(u92Var3.A0));
                                break;
                            case 6:
                                u92Var3.presentFragment(new mh1(-u92Var3.A0));
                                break;
                            case 7:
                                u92Var3.presentFragment(new vg1(u92Var3.B0));
                                break;
                            case 8:
                                u92Var3.presentFragment(t4b.l0(false, u92Var3.B0));
                                break;
                            case 9:
                                Bundle bundle4 = new Bundle();
                                bundle4.putLong("bot_id", u92Var3.G0);
                                u92Var3.presentFragment(new yf1(bundle4));
                                break;
                            case 10:
                                u92Var3.presentFragment(new fc(u92Var3.G0));
                                break;
                            case 11:
                                j4h.u(view.getContext(), "https://t.me/BotFather?start=" + u92.l0(u92Var3.H0) + "-intro");
                                break;
                            case 12:
                                j4h.u(view.getContext(), "https://t.me/BotFather?start=" + u92.l0(u92Var3.H0) + "-commands");
                                break;
                            case 13:
                                u92Var3.u0();
                                break;
                            case 14:
                                j4h.u(view.getContext(), "https://t.me/BotFather?start=" + u92.l0(u92Var3.H0));
                                break;
                            case 15:
                                u92Var3.p0();
                                break;
                            case 16:
                                u92 u92Var4 = this.b;
                                sk.r(u92Var4, false, u92Var4.B0, null, false, true, true, false, new m92(u92Var4, (byte) 5));
                                break;
                            case 17:
                                if (pm.L1(u92Var3)) {
                                    vg6 vg6Var = new vg6(4);
                                    vg6Var.p0 = -u92Var3.A0;
                                    lqb lqbVar6 = u92Var3.C0;
                                    if (lqbVar6 != null) {
                                        xpb xpbVar = lqbVar6.location;
                                        if (xpbVar instanceof ypb) {
                                            vg6Var.L0 = (ypb) xpbVar;
                                        }
                                    }
                                    vg6Var.P0 = new m92(u92Var3, (byte) 7);
                                    u92Var3.presentFragment(vg6Var);
                                    break;
                                }
                                break;
                            case 18:
                                long j4 = u92Var3.A0;
                                rre rreVar72 = u92Var3.L;
                                ga2 ga2Var = new ga2(j4, rreVar72 != null && rreVar72.getVisibility() == 0);
                                lqb lqbVar7 = u92Var3.C0;
                                ga2Var.c0 = lqbVar7;
                                if (lqbVar7 != null) {
                                    kxb kxbVar = lqbVar7.exported_invite;
                                    if (kxbVar != null) {
                                        ga2Var.p0 = kxbVar;
                                    } else {
                                        ga2Var.k0(false);
                                    }
                                }
                                u92Var3.presentFragment(ga2Var);
                                break;
                            case 19:
                                ga2 ga2Var2 = new ga2(u92Var3.A0, false);
                                ga2Var2.u0 = true;
                                u92Var3.presentFragment(ga2Var2);
                                break;
                            case 20:
                                long j5 = u92Var3.A0;
                                wa2 wa2Var = new wa2(null);
                                wa2Var.w = new ArrayList();
                                wa2Var.S = false;
                                wa2Var.T = false;
                                wa2Var.I = j5;
                                iqb O02 = wa2Var.getMessagesController().O0(Long.valueOf(j5));
                                wa2Var.f = O02;
                                wa2Var.s = gd2.T(O02) && !wa2Var.f.megagroup;
                                wa2Var.h = u92Var3.C0;
                                u92Var3.presentFragment(wa2Var);
                                break;
                            case 21:
                                qo8 qo8Var = new qo8(u92Var3.A0);
                                qo8Var.s = new m92(u92Var3, b42);
                                u92Var3.presentFragment(qo8Var);
                                break;
                            case 22:
                                u92Var3.m0();
                                break;
                            case 23:
                                zf5 zf5Var = new zf5(-u92Var3.B0.id);
                                zf5Var.c = u92Var3.Q0;
                                zf5Var.p0 = u92Var3;
                                u92Var3.presentFragment(zf5Var);
                                break;
                            case 24:
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", u92Var3.A0);
                                bundle5.putInt(TeXSymbolParser.TYPE_ATTR, (!(u92Var3.N0 || u92Var3.B0.gigagroup) || gd2.Y(u92Var3.B0)) ? 3 : 0);
                                ig2 ig2Var3 = new ig2(bundle5);
                                ig2Var3.J0(u92Var3.C0);
                                u92Var3.presentFragment(ig2Var3);
                                break;
                            default:
                                zn6 zn6Var = new zn6(u92Var3.A0, 0, 0L);
                                lqb lqbVar8 = u92Var3.C0;
                                zn6Var.t0(lqbVar8, lqbVar8.exported_invite);
                                u92Var3.presentFragment(zn6Var);
                                break;
                        }
                    }
                });
            } else {
                i7 = -1;
            }
            if (gd2.V(this.B0) && gd2.d(this.B0)) {
                i = i8;
                z3 = 1;
                oz0Var = oz0Var2;
                i2 = i7;
                b98 b98Var = new b98(this.currentAccount, -this.B0.id, getResourceProvider(), context);
                this.Q = b98Var;
                bwe.Q(b98Var, ave.L0(true), bwe.M(i), bwe.M(ave.c6));
                this.J.addView(this.Q, g2i.o(i2, -2));
                final byte b9 = 22;
                this.Q.setOnClickListener(new View.OnClickListener(this) { // from class: g92
                    public final /* synthetic */ u92 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b32 = b9;
                        tq5 tq5Var = null;
                        byte b42 = 4;
                        u92 u92Var3 = this.b;
                        switch (b32) {
                            case 0:
                                if (!gd2.V(u92Var3.B0)) {
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("chat_id", u92Var3.A0);
                                    qd2 qd2Var = new qd2(bundle);
                                    lqb lqbVar42 = u92Var3.C0;
                                    qd2Var.b = lqbVar42;
                                    if (lqbVar42 != null) {
                                        if (qd2Var.a == null) {
                                            qd2Var.a = qd2Var.getMessagesController().O0(Long.valueOf(qd2Var.c));
                                        }
                                        qd2Var.d = new ArrayList();
                                        zsb zsbVar = lqbVar42.available_reactions;
                                        if (zsbVar instanceof atb) {
                                            qd2Var.w = (byte) 0;
                                        } else if (zsbVar instanceof btb) {
                                            qd2Var.w = (byte) 2;
                                        } else if (zsbVar instanceof ctb) {
                                            ctb ctbVar = (ctb) zsbVar;
                                            while (r9 < ctbVar.reactions.size()) {
                                                if (ctbVar.reactions.get(r9) instanceof vqc) {
                                                    qd2Var.d.add(((vqc) ctbVar.reactions.get(r9)).emoticon);
                                                }
                                                r9++;
                                            }
                                            qd2Var.w = (byte) 1;
                                        }
                                    }
                                    u92Var3.presentFragment(qd2Var);
                                    break;
                                } else {
                                    u92Var3.presentFragment(new f92(u92Var3.A0, u92Var3.C0));
                                    break;
                                }
                            case 1:
                                Bundle h = dd8.h(9, "chatMode");
                                h.putLong("chat_id", u92Var3.A0);
                                h.putLong("welcome_messages_chat_id", u92Var3.A0);
                                u92Var3.presentFragment(new wu1(h));
                                break;
                            case 2:
                                q92 q92Var = u92Var3.V0;
                                long j32 = u92Var3.G0;
                                if (!u92Var3.s.g()) {
                                    s8d b22 = j32 == 0 ? null : u92Var3.getMessagesController().b2(Long.valueOf(j32));
                                    if (b22 == null) {
                                        iqb O0 = u92Var3.getMessagesController().O0(Long.valueOf(u92Var3.A0));
                                        wsb wsbVar = O0.photo;
                                        if (wsbVar != null && wsbVar.photo_big != null) {
                                            PhotoViewer.q0().U1(null, u92Var3, null);
                                            wsb wsbVar2 = O0.photo;
                                            int i92 = wsbVar2.dc_id;
                                            if (i92 != 0) {
                                                wsbVar2.photo_big.dc_id = i92;
                                            }
                                            lqb lqbVar5 = u92Var3.C0;
                                            if (lqbVar5 != null) {
                                                TLRPC.Photo photo = lqbVar5.chat_photo;
                                                if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                    tq5Var = tq5.h(u92Var3.C0.chat_photo.video_sizes.get(0), u92Var3.C0.chat_photo);
                                                }
                                            }
                                            PhotoViewer.q0().n1(null, O0.photo.photo_big, null, tq5Var, null, null, null, 0, q92Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    } else {
                                        q9d q9dVar = b22.photo;
                                        if (q9dVar != null && q9dVar.photo_big != null) {
                                            PhotoViewer.q0().U1(null, u92Var3, null);
                                            q9d q9dVar2 = b22.photo;
                                            int i102 = q9dVar2.dc_id;
                                            if (i102 != 0) {
                                                q9dVar2.photo_big.dc_id = i102;
                                            }
                                            PhotoViewer.q0().n1(null, b22.photo.photo_big, null, null, null, null, null, 0, q92Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    }
                                }
                                break;
                            case 3:
                                Bundle bundle2 = new Bundle();
                                bundle2.putLong("chat_id", u92Var3.A0);
                                bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                ig2 ig2Var = new ig2(bundle2);
                                ig2Var.J0(u92Var3.C0);
                                u92Var3.presentFragment(ig2Var);
                                break;
                            case 4:
                                Bundle bundle3 = new Bundle();
                                bundle3.putLong("chat_id", u92Var3.A0);
                                bundle3.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                ig2 ig2Var2 = new ig2(bundle3);
                                ig2Var2.J0(u92Var3.C0);
                                u92Var3.presentFragment(ig2Var2);
                                break;
                            case 5:
                                u92Var3.presentFragment(new wv0(u92Var3.A0));
                                break;
                            case 6:
                                u92Var3.presentFragment(new mh1(-u92Var3.A0));
                                break;
                            case 7:
                                u92Var3.presentFragment(new vg1(u92Var3.B0));
                                break;
                            case 8:
                                u92Var3.presentFragment(t4b.l0(false, u92Var3.B0));
                                break;
                            case 9:
                                Bundle bundle4 = new Bundle();
                                bundle4.putLong("bot_id", u92Var3.G0);
                                u92Var3.presentFragment(new yf1(bundle4));
                                break;
                            case 10:
                                u92Var3.presentFragment(new fc(u92Var3.G0));
                                break;
                            case 11:
                                j4h.u(view.getContext(), "https://t.me/BotFather?start=" + u92.l0(u92Var3.H0) + "-intro");
                                break;
                            case 12:
                                j4h.u(view.getContext(), "https://t.me/BotFather?start=" + u92.l0(u92Var3.H0) + "-commands");
                                break;
                            case 13:
                                u92Var3.u0();
                                break;
                            case 14:
                                j4h.u(view.getContext(), "https://t.me/BotFather?start=" + u92.l0(u92Var3.H0));
                                break;
                            case 15:
                                u92Var3.p0();
                                break;
                            case 16:
                                u92 u92Var4 = this.b;
                                sk.r(u92Var4, false, u92Var4.B0, null, false, true, true, false, new m92(u92Var4, (byte) 5));
                                break;
                            case 17:
                                if (pm.L1(u92Var3)) {
                                    vg6 vg6Var = new vg6(4);
                                    vg6Var.p0 = -u92Var3.A0;
                                    lqb lqbVar6 = u92Var3.C0;
                                    if (lqbVar6 != null) {
                                        xpb xpbVar = lqbVar6.location;
                                        if (xpbVar instanceof ypb) {
                                            vg6Var.L0 = (ypb) xpbVar;
                                        }
                                    }
                                    vg6Var.P0 = new m92(u92Var3, (byte) 7);
                                    u92Var3.presentFragment(vg6Var);
                                    break;
                                }
                                break;
                            case 18:
                                long j4 = u92Var3.A0;
                                rre rreVar72 = u92Var3.L;
                                ga2 ga2Var = new ga2(j4, rreVar72 != null && rreVar72.getVisibility() == 0);
                                lqb lqbVar7 = u92Var3.C0;
                                ga2Var.c0 = lqbVar7;
                                if (lqbVar7 != null) {
                                    kxb kxbVar = lqbVar7.exported_invite;
                                    if (kxbVar != null) {
                                        ga2Var.p0 = kxbVar;
                                    } else {
                                        ga2Var.k0(false);
                                    }
                                }
                                u92Var3.presentFragment(ga2Var);
                                break;
                            case 19:
                                ga2 ga2Var2 = new ga2(u92Var3.A0, false);
                                ga2Var2.u0 = true;
                                u92Var3.presentFragment(ga2Var2);
                                break;
                            case 20:
                                long j5 = u92Var3.A0;
                                wa2 wa2Var = new wa2(null);
                                wa2Var.w = new ArrayList();
                                wa2Var.S = false;
                                wa2Var.T = false;
                                wa2Var.I = j5;
                                iqb O02 = wa2Var.getMessagesController().O0(Long.valueOf(j5));
                                wa2Var.f = O02;
                                wa2Var.s = gd2.T(O02) && !wa2Var.f.megagroup;
                                wa2Var.h = u92Var3.C0;
                                u92Var3.presentFragment(wa2Var);
                                break;
                            case 21:
                                qo8 qo8Var = new qo8(u92Var3.A0);
                                qo8Var.s = new m92(u92Var3, b42);
                                u92Var3.presentFragment(qo8Var);
                                break;
                            case 22:
                                u92Var3.m0();
                                break;
                            case 23:
                                zf5 zf5Var = new zf5(-u92Var3.B0.id);
                                zf5Var.c = u92Var3.Q0;
                                zf5Var.p0 = u92Var3;
                                u92Var3.presentFragment(zf5Var);
                                break;
                            case 24:
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", u92Var3.A0);
                                bundle5.putInt(TeXSymbolParser.TYPE_ATTR, (!(u92Var3.N0 || u92Var3.B0.gigagroup) || gd2.Y(u92Var3.B0)) ? 3 : 0);
                                ig2 ig2Var3 = new ig2(bundle5);
                                ig2Var3.J0(u92Var3.C0);
                                u92Var3.presentFragment(ig2Var3);
                                break;
                            default:
                                zn6 zn6Var = new zn6(u92Var3.A0, 0, 0L);
                                lqb lqbVar8 = u92Var3.C0;
                                zn6Var.t0(lqbVar8, lqbVar8.exported_invite);
                                u92Var3.presentFragment(zn6Var);
                                break;
                        }
                    }
                });
            } else {
                i = i8;
                z3 = 1;
                oz0Var = oz0Var2;
                i2 = i7;
            }
            if (!gd2.V(this.B0) || gd2.Y(this.B0)) {
                context3 = context;
                frameLayout = frameLayout2;
                num = 1;
                u92Var = this;
            } else {
                long j4 = -this.B0.id;
                num = 1;
                rre rreVar12 = new rre(23, this.resourceProvider, context, false, true);
                context3 = context;
                this.R = rreVar12;
                bwe.Q(rreVar12, ave.L0(z3), bwe.M(i), bwe.M(ave.c6));
                this.R.n(R.drawable.msg_translate, rf6.L0(2131752394), this.B0.autotranslation);
                final byte b10 = 0;
                getMessagesController().I0().j(j4, new yjf(this) { // from class: k92
                    public final /* synthetic */ u92 b;

                    {
                        this.b = this;
                    }

                    @Override // yjf
                    public final void a(Object obj) {
                        byte b11 = b10;
                        u92 u92Var3 = this.b;
                        osd osdVar = (osd) obj;
                        switch (b11) {
                            case 0:
                                if (osdVar != null) {
                                    u92Var3.R.getCheckBox().setIcon(osdVar.level < u92Var3.getMessagesController().r4.m2.f() ? R.drawable.permission_locked : 0);
                                    break;
                                }
                                break;
                            default:
                                u92Var3.Q0 = osdVar;
                                break;
                        }
                    }
                });
                this.J.addView(this.R, g2i.o(i2, -2));
                boolean[] zArr = new boolean[z3];
                zArr[0] = false;
                frameLayout = frameLayout2;
                u92Var = this;
                this.R.setOnClickListener(new wh(this, zArr, j4, (byte) 2));
            }
            if (!u92Var.N0 && gd2.w(2, u92Var.B0) && (gd2.T(u92Var.B0) || u92Var.B0.creator)) {
                rre rreVar13 = new rre(context3);
                u92Var.S = rreVar13;
                bwe.Q(rreVar13, ave.L0(true), bwe.M(i), bwe.M(ave.c6));
                u92Var.J.addView(u92Var.S, g2i.o(i2, -2));
                u92Var.S.setOnClickListener(new sc1((Object) u92Var, (Object) context3, (byte) 14));
            }
            if (gd2.n0(u92Var.B0) && gd2.N(u92Var.B0) && !gd2.Y(u92Var.B0)) {
                final byte b11 = 1;
                gg7.w1(u92Var.currentAccount).I0().j(-u92Var.B0.id, new yjf(u92Var) { // from class: k92
                    public final /* synthetic */ u92 b;

                    {
                        this.b = u92Var;
                    }

                    @Override // yjf
                    public final void a(Object obj) {
                        byte b112 = b11;
                        u92 u92Var3 = this.b;
                        osd osdVar = (osd) obj;
                        switch (b112) {
                            case 0:
                                if (osdVar != null) {
                                    u92Var3.R.getCheckBox().setIcon(osdVar.level < u92Var3.getMessagesController().r4.m2.f() ? R.drawable.permission_locked : 0);
                                    break;
                                }
                                break;
                            default:
                                u92Var3.Q0 = osdVar;
                                break;
                        }
                    }
                });
                b98 b98Var2 = new b98(u92Var.currentAccount, -u92Var.B0.id, u92Var.getResourceProvider(), context3);
                u92Var.Q = b98Var2;
                bwe.Q(b98Var2, ave.L0(true), bwe.M(i), bwe.M(ave.c6));
                u92Var.J.addView(u92Var.Q, g2i.o(i2, -2));
                final byte b12 = 23;
                u92Var.Q.setOnClickListener(new View.OnClickListener(u92Var) { // from class: g92
                    public final /* synthetic */ u92 b;

                    {
                        this.b = u92Var;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b32 = b12;
                        tq5 tq5Var = null;
                        byte b42 = 4;
                        u92 u92Var3 = this.b;
                        switch (b32) {
                            case 0:
                                if (!gd2.V(u92Var3.B0)) {
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("chat_id", u92Var3.A0);
                                    qd2 qd2Var = new qd2(bundle);
                                    lqb lqbVar42 = u92Var3.C0;
                                    qd2Var.b = lqbVar42;
                                    if (lqbVar42 != null) {
                                        if (qd2Var.a == null) {
                                            qd2Var.a = qd2Var.getMessagesController().O0(Long.valueOf(qd2Var.c));
                                        }
                                        qd2Var.d = new ArrayList();
                                        zsb zsbVar = lqbVar42.available_reactions;
                                        if (zsbVar instanceof atb) {
                                            qd2Var.w = (byte) 0;
                                        } else if (zsbVar instanceof btb) {
                                            qd2Var.w = (byte) 2;
                                        } else if (zsbVar instanceof ctb) {
                                            ctb ctbVar = (ctb) zsbVar;
                                            while (r9 < ctbVar.reactions.size()) {
                                                if (ctbVar.reactions.get(r9) instanceof vqc) {
                                                    qd2Var.d.add(((vqc) ctbVar.reactions.get(r9)).emoticon);
                                                }
                                                r9++;
                                            }
                                            qd2Var.w = (byte) 1;
                                        }
                                    }
                                    u92Var3.presentFragment(qd2Var);
                                    break;
                                } else {
                                    u92Var3.presentFragment(new f92(u92Var3.A0, u92Var3.C0));
                                    break;
                                }
                            case 1:
                                Bundle h = dd8.h(9, "chatMode");
                                h.putLong("chat_id", u92Var3.A0);
                                h.putLong("welcome_messages_chat_id", u92Var3.A0);
                                u92Var3.presentFragment(new wu1(h));
                                break;
                            case 2:
                                q92 q92Var = u92Var3.V0;
                                long j32 = u92Var3.G0;
                                if (!u92Var3.s.g()) {
                                    s8d b22 = j32 == 0 ? null : u92Var3.getMessagesController().b2(Long.valueOf(j32));
                                    if (b22 == null) {
                                        iqb O0 = u92Var3.getMessagesController().O0(Long.valueOf(u92Var3.A0));
                                        wsb wsbVar = O0.photo;
                                        if (wsbVar != null && wsbVar.photo_big != null) {
                                            PhotoViewer.q0().U1(null, u92Var3, null);
                                            wsb wsbVar2 = O0.photo;
                                            int i92 = wsbVar2.dc_id;
                                            if (i92 != 0) {
                                                wsbVar2.photo_big.dc_id = i92;
                                            }
                                            lqb lqbVar5 = u92Var3.C0;
                                            if (lqbVar5 != null) {
                                                TLRPC.Photo photo = lqbVar5.chat_photo;
                                                if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                    tq5Var = tq5.h(u92Var3.C0.chat_photo.video_sizes.get(0), u92Var3.C0.chat_photo);
                                                }
                                            }
                                            PhotoViewer.q0().n1(null, O0.photo.photo_big, null, tq5Var, null, null, null, 0, q92Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    } else {
                                        q9d q9dVar = b22.photo;
                                        if (q9dVar != null && q9dVar.photo_big != null) {
                                            PhotoViewer.q0().U1(null, u92Var3, null);
                                            q9d q9dVar2 = b22.photo;
                                            int i102 = q9dVar2.dc_id;
                                            if (i102 != 0) {
                                                q9dVar2.photo_big.dc_id = i102;
                                            }
                                            PhotoViewer.q0().n1(null, b22.photo.photo_big, null, null, null, null, null, 0, q92Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    }
                                }
                                break;
                            case 3:
                                Bundle bundle2 = new Bundle();
                                bundle2.putLong("chat_id", u92Var3.A0);
                                bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                ig2 ig2Var = new ig2(bundle2);
                                ig2Var.J0(u92Var3.C0);
                                u92Var3.presentFragment(ig2Var);
                                break;
                            case 4:
                                Bundle bundle3 = new Bundle();
                                bundle3.putLong("chat_id", u92Var3.A0);
                                bundle3.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                ig2 ig2Var2 = new ig2(bundle3);
                                ig2Var2.J0(u92Var3.C0);
                                u92Var3.presentFragment(ig2Var2);
                                break;
                            case 5:
                                u92Var3.presentFragment(new wv0(u92Var3.A0));
                                break;
                            case 6:
                                u92Var3.presentFragment(new mh1(-u92Var3.A0));
                                break;
                            case 7:
                                u92Var3.presentFragment(new vg1(u92Var3.B0));
                                break;
                            case 8:
                                u92Var3.presentFragment(t4b.l0(false, u92Var3.B0));
                                break;
                            case 9:
                                Bundle bundle4 = new Bundle();
                                bundle4.putLong("bot_id", u92Var3.G0);
                                u92Var3.presentFragment(new yf1(bundle4));
                                break;
                            case 10:
                                u92Var3.presentFragment(new fc(u92Var3.G0));
                                break;
                            case 11:
                                j4h.u(view.getContext(), "https://t.me/BotFather?start=" + u92.l0(u92Var3.H0) + "-intro");
                                break;
                            case 12:
                                j4h.u(view.getContext(), "https://t.me/BotFather?start=" + u92.l0(u92Var3.H0) + "-commands");
                                break;
                            case 13:
                                u92Var3.u0();
                                break;
                            case 14:
                                j4h.u(view.getContext(), "https://t.me/BotFather?start=" + u92.l0(u92Var3.H0));
                                break;
                            case 15:
                                u92Var3.p0();
                                break;
                            case 16:
                                u92 u92Var4 = this.b;
                                sk.r(u92Var4, false, u92Var4.B0, null, false, true, true, false, new m92(u92Var4, (byte) 5));
                                break;
                            case 17:
                                if (pm.L1(u92Var3)) {
                                    vg6 vg6Var = new vg6(4);
                                    vg6Var.p0 = -u92Var3.A0;
                                    lqb lqbVar6 = u92Var3.C0;
                                    if (lqbVar6 != null) {
                                        xpb xpbVar = lqbVar6.location;
                                        if (xpbVar instanceof ypb) {
                                            vg6Var.L0 = (ypb) xpbVar;
                                        }
                                    }
                                    vg6Var.P0 = new m92(u92Var3, (byte) 7);
                                    u92Var3.presentFragment(vg6Var);
                                    break;
                                }
                                break;
                            case 18:
                                long j42 = u92Var3.A0;
                                rre rreVar72 = u92Var3.L;
                                ga2 ga2Var = new ga2(j42, rreVar72 != null && rreVar72.getVisibility() == 0);
                                lqb lqbVar7 = u92Var3.C0;
                                ga2Var.c0 = lqbVar7;
                                if (lqbVar7 != null) {
                                    kxb kxbVar = lqbVar7.exported_invite;
                                    if (kxbVar != null) {
                                        ga2Var.p0 = kxbVar;
                                    } else {
                                        ga2Var.k0(false);
                                    }
                                }
                                u92Var3.presentFragment(ga2Var);
                                break;
                            case 19:
                                ga2 ga2Var2 = new ga2(u92Var3.A0, false);
                                ga2Var2.u0 = true;
                                u92Var3.presentFragment(ga2Var2);
                                break;
                            case 20:
                                long j5 = u92Var3.A0;
                                wa2 wa2Var = new wa2(null);
                                wa2Var.w = new ArrayList();
                                wa2Var.S = false;
                                wa2Var.T = false;
                                wa2Var.I = j5;
                                iqb O02 = wa2Var.getMessagesController().O0(Long.valueOf(j5));
                                wa2Var.f = O02;
                                wa2Var.s = gd2.T(O02) && !wa2Var.f.megagroup;
                                wa2Var.h = u92Var3.C0;
                                u92Var3.presentFragment(wa2Var);
                                break;
                            case 21:
                                qo8 qo8Var = new qo8(u92Var3.A0);
                                qo8Var.s = new m92(u92Var3, b42);
                                u92Var3.presentFragment(qo8Var);
                                break;
                            case 22:
                                u92Var3.m0();
                                break;
                            case 23:
                                zf5 zf5Var = new zf5(-u92Var3.B0.id);
                                zf5Var.c = u92Var3.Q0;
                                zf5Var.p0 = u92Var3;
                                u92Var3.presentFragment(zf5Var);
                                break;
                            case 24:
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", u92Var3.A0);
                                bundle5.putInt(TeXSymbolParser.TYPE_ATTR, (!(u92Var3.N0 || u92Var3.B0.gigagroup) || gd2.Y(u92Var3.B0)) ? 3 : 0);
                                ig2 ig2Var3 = new ig2(bundle5);
                                ig2Var3.J0(u92Var3.C0);
                                u92Var3.presentFragment(ig2Var3);
                                break;
                            default:
                                zn6 zn6Var = new zn6(u92Var3.A0, 0, 0L);
                                lqb lqbVar8 = u92Var3.C0;
                                zn6Var.t0(lqbVar8, lqbVar8.exported_invite);
                                u92Var3.presentFragment(zn6Var);
                                break;
                        }
                    }
                });
            }
            if (u92Var.N0 || !u92Var.B0.creator) {
                context2 = context;
            } else {
                rre rreVar14 = new rre(23, null, context, false, true);
                context2 = context;
                u92Var.V = rreVar14;
                bwe.Q(rreVar14, ave.L0(true), bwe.M(i), bwe.M(ave.c6));
                u92Var.V.n(R.drawable.msg_topics, rf6.L0(2131752206), u92Var.J0);
                u92Var.V.getCheckBox().setIcon(u92Var.K0 ? 0 : R.drawable.permission_locked);
                u92Var.J.addView(u92Var.V, g2i.c(-2.0f, i2));
                u92Var.V.setOnClickListener(new sc1((Object) u92Var, (Object) frameLayout, (byte) 15));
            }
            u92Var.A0();
        } else {
            i = i8;
            context2 = context;
            num = 1;
            oz0Var = oz0Var2;
            i2 = -1;
            u92Var = this;
        }
        u92Var.simpleActionBar.E();
        if (u92Var.H0 == null && !gd2.d(u92Var.B0) && u92Var.S == null) {
            xveVar = null;
        } else {
            xveVar = null;
            u92Var.a = u92Var.simpleActionBar.D(1, rf6.L0(2131745475), null, null);
        }
        if (u92Var.L == null && u92Var.S == null && u92Var.M == null && u92Var.N == null && u92Var.O == null && u92Var.V == null) {
            i3 = -2;
        } else {
            hse hseVar = new hse(12, u92Var.resourceProvider, context2);
            u92Var.U = hseVar;
            if (u92Var.V != null) {
                hseVar.setText(rf6.L0(2131750506));
            } else {
                hseVar.setFixedSize(12);
            }
            i3 = -2;
            t1Var.addView(u92Var.U, g2i.o(i2, -2));
        }
        LinearLayout linearLayout6 = new LinearLayout(context2);
        u92Var.W = linearLayout6;
        linearLayout6.setOrientation(1);
        t1Var.addView(u92Var.W, g2i.o(i2, i3));
        if (u92Var.B0 != null) {
            rre rreVar15 = new rre(context2);
            u92Var.c0 = rreVar15;
            rq9 L0 = ave.L0(false);
            int i11 = ave.c6;
            bwe.Q(rreVar15, L0, xveVar, bwe.M(i11));
            rre rreVar16 = u92Var.c0;
            if (!gd2.T(u92Var.B0)) {
                iqb iqbVar6 = u92Var.B0;
                if (!iqbVar6.creator && (!gd2.N(iqbVar6) || !gd2.d(u92Var.B0))) {
                    i5 = 8;
                    rreVar16.setVisibility(i5);
                    final byte b13 = 24;
                    u92Var.c0.setOnClickListener(new View.OnClickListener(u92Var) { // from class: g92
                        public final /* synthetic */ u92 b;

                        {
                            this.b = u92Var;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b32 = b13;
                            tq5 tq5Var = null;
                            byte b42 = 4;
                            u92 u92Var3 = this.b;
                            switch (b32) {
                                case 0:
                                    if (!gd2.V(u92Var3.B0)) {
                                        Bundle bundle = new Bundle();
                                        bundle.putLong("chat_id", u92Var3.A0);
                                        qd2 qd2Var = new qd2(bundle);
                                        lqb lqbVar42 = u92Var3.C0;
                                        qd2Var.b = lqbVar42;
                                        if (lqbVar42 != null) {
                                            if (qd2Var.a == null) {
                                                qd2Var.a = qd2Var.getMessagesController().O0(Long.valueOf(qd2Var.c));
                                            }
                                            qd2Var.d = new ArrayList();
                                            zsb zsbVar = lqbVar42.available_reactions;
                                            if (zsbVar instanceof atb) {
                                                qd2Var.w = (byte) 0;
                                            } else if (zsbVar instanceof btb) {
                                                qd2Var.w = (byte) 2;
                                            } else if (zsbVar instanceof ctb) {
                                                ctb ctbVar = (ctb) zsbVar;
                                                while (r9 < ctbVar.reactions.size()) {
                                                    if (ctbVar.reactions.get(r9) instanceof vqc) {
                                                        qd2Var.d.add(((vqc) ctbVar.reactions.get(r9)).emoticon);
                                                    }
                                                    r9++;
                                                }
                                                qd2Var.w = (byte) 1;
                                            }
                                        }
                                        u92Var3.presentFragment(qd2Var);
                                        break;
                                    } else {
                                        u92Var3.presentFragment(new f92(u92Var3.A0, u92Var3.C0));
                                        break;
                                    }
                                case 1:
                                    Bundle h = dd8.h(9, "chatMode");
                                    h.putLong("chat_id", u92Var3.A0);
                                    h.putLong("welcome_messages_chat_id", u92Var3.A0);
                                    u92Var3.presentFragment(new wu1(h));
                                    break;
                                case 2:
                                    q92 q92Var = u92Var3.V0;
                                    long j32 = u92Var3.G0;
                                    if (!u92Var3.s.g()) {
                                        s8d b22 = j32 == 0 ? null : u92Var3.getMessagesController().b2(Long.valueOf(j32));
                                        if (b22 == null) {
                                            iqb O0 = u92Var3.getMessagesController().O0(Long.valueOf(u92Var3.A0));
                                            wsb wsbVar = O0.photo;
                                            if (wsbVar != null && wsbVar.photo_big != null) {
                                                PhotoViewer.q0().U1(null, u92Var3, null);
                                                wsb wsbVar2 = O0.photo;
                                                int i92 = wsbVar2.dc_id;
                                                if (i92 != 0) {
                                                    wsbVar2.photo_big.dc_id = i92;
                                                }
                                                lqb lqbVar5 = u92Var3.C0;
                                                if (lqbVar5 != null) {
                                                    TLRPC.Photo photo = lqbVar5.chat_photo;
                                                    if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                        tq5Var = tq5.h(u92Var3.C0.chat_photo.video_sizes.get(0), u92Var3.C0.chat_photo);
                                                    }
                                                }
                                                PhotoViewer.q0().n1(null, O0.photo.photo_big, null, tq5Var, null, null, null, 0, q92Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        } else {
                                            q9d q9dVar = b22.photo;
                                            if (q9dVar != null && q9dVar.photo_big != null) {
                                                PhotoViewer.q0().U1(null, u92Var3, null);
                                                q9d q9dVar2 = b22.photo;
                                                int i102 = q9dVar2.dc_id;
                                                if (i102 != 0) {
                                                    q9dVar2.photo_big.dc_id = i102;
                                                }
                                                PhotoViewer.q0().n1(null, b22.photo.photo_big, null, null, null, null, null, 0, q92Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        }
                                    }
                                    break;
                                case 3:
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putLong("chat_id", u92Var3.A0);
                                    bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                    ig2 ig2Var = new ig2(bundle2);
                                    ig2Var.J0(u92Var3.C0);
                                    u92Var3.presentFragment(ig2Var);
                                    break;
                                case 4:
                                    Bundle bundle3 = new Bundle();
                                    bundle3.putLong("chat_id", u92Var3.A0);
                                    bundle3.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                    ig2 ig2Var2 = new ig2(bundle3);
                                    ig2Var2.J0(u92Var3.C0);
                                    u92Var3.presentFragment(ig2Var2);
                                    break;
                                case 5:
                                    u92Var3.presentFragment(new wv0(u92Var3.A0));
                                    break;
                                case 6:
                                    u92Var3.presentFragment(new mh1(-u92Var3.A0));
                                    break;
                                case 7:
                                    u92Var3.presentFragment(new vg1(u92Var3.B0));
                                    break;
                                case 8:
                                    u92Var3.presentFragment(t4b.l0(false, u92Var3.B0));
                                    break;
                                case 9:
                                    Bundle bundle4 = new Bundle();
                                    bundle4.putLong("bot_id", u92Var3.G0);
                                    u92Var3.presentFragment(new yf1(bundle4));
                                    break;
                                case 10:
                                    u92Var3.presentFragment(new fc(u92Var3.G0));
                                    break;
                                case 11:
                                    j4h.u(view.getContext(), "https://t.me/BotFather?start=" + u92.l0(u92Var3.H0) + "-intro");
                                    break;
                                case 12:
                                    j4h.u(view.getContext(), "https://t.me/BotFather?start=" + u92.l0(u92Var3.H0) + "-commands");
                                    break;
                                case 13:
                                    u92Var3.u0();
                                    break;
                                case 14:
                                    j4h.u(view.getContext(), "https://t.me/BotFather?start=" + u92.l0(u92Var3.H0));
                                    break;
                                case 15:
                                    u92Var3.p0();
                                    break;
                                case 16:
                                    u92 u92Var4 = this.b;
                                    sk.r(u92Var4, false, u92Var4.B0, null, false, true, true, false, new m92(u92Var4, (byte) 5));
                                    break;
                                case 17:
                                    if (pm.L1(u92Var3)) {
                                        vg6 vg6Var = new vg6(4);
                                        vg6Var.p0 = -u92Var3.A0;
                                        lqb lqbVar6 = u92Var3.C0;
                                        if (lqbVar6 != null) {
                                            xpb xpbVar = lqbVar6.location;
                                            if (xpbVar instanceof ypb) {
                                                vg6Var.L0 = (ypb) xpbVar;
                                            }
                                        }
                                        vg6Var.P0 = new m92(u92Var3, (byte) 7);
                                        u92Var3.presentFragment(vg6Var);
                                        break;
                                    }
                                    break;
                                case 18:
                                    long j42 = u92Var3.A0;
                                    rre rreVar72 = u92Var3.L;
                                    ga2 ga2Var = new ga2(j42, rreVar72 != null && rreVar72.getVisibility() == 0);
                                    lqb lqbVar7 = u92Var3.C0;
                                    ga2Var.c0 = lqbVar7;
                                    if (lqbVar7 != null) {
                                        kxb kxbVar = lqbVar7.exported_invite;
                                        if (kxbVar != null) {
                                            ga2Var.p0 = kxbVar;
                                        } else {
                                            ga2Var.k0(false);
                                        }
                                    }
                                    u92Var3.presentFragment(ga2Var);
                                    break;
                                case 19:
                                    ga2 ga2Var2 = new ga2(u92Var3.A0, false);
                                    ga2Var2.u0 = true;
                                    u92Var3.presentFragment(ga2Var2);
                                    break;
                                case 20:
                                    long j5 = u92Var3.A0;
                                    wa2 wa2Var = new wa2(null);
                                    wa2Var.w = new ArrayList();
                                    wa2Var.S = false;
                                    wa2Var.T = false;
                                    wa2Var.I = j5;
                                    iqb O02 = wa2Var.getMessagesController().O0(Long.valueOf(j5));
                                    wa2Var.f = O02;
                                    wa2Var.s = gd2.T(O02) && !wa2Var.f.megagroup;
                                    wa2Var.h = u92Var3.C0;
                                    u92Var3.presentFragment(wa2Var);
                                    break;
                                case 21:
                                    qo8 qo8Var = new qo8(u92Var3.A0);
                                    qo8Var.s = new m92(u92Var3, b42);
                                    u92Var3.presentFragment(qo8Var);
                                    break;
                                case 22:
                                    u92Var3.m0();
                                    break;
                                case 23:
                                    zf5 zf5Var = new zf5(-u92Var3.B0.id);
                                    zf5Var.c = u92Var3.Q0;
                                    zf5Var.p0 = u92Var3;
                                    u92Var3.presentFragment(zf5Var);
                                    break;
                                case 24:
                                    Bundle bundle5 = new Bundle();
                                    bundle5.putLong("chat_id", u92Var3.A0);
                                    bundle5.putInt(TeXSymbolParser.TYPE_ATTR, (!(u92Var3.N0 || u92Var3.B0.gigagroup) || gd2.Y(u92Var3.B0)) ? 3 : 0);
                                    ig2 ig2Var3 = new ig2(bundle5);
                                    ig2Var3.J0(u92Var3.C0);
                                    u92Var3.presentFragment(ig2Var3);
                                    break;
                                default:
                                    zn6 zn6Var = new zn6(u92Var3.A0, 0, 0L);
                                    lqb lqbVar8 = u92Var3.C0;
                                    zn6Var.t0(lqbVar8, lqbVar8.exported_invite);
                                    u92Var3.presentFragment(zn6Var);
                                    break;
                            }
                        }
                    });
                    rre rreVar17 = new rre(context2);
                    u92Var.a0 = rreVar17;
                    final byte b14 = 0;
                    bwe.Q(rreVar17, ave.L0(false), xveVar, bwe.M(i11));
                    final byte b15 = 25;
                    u92Var.a0.setOnClickListener(new View.OnClickListener(u92Var) { // from class: g92
                        public final /* synthetic */ u92 b;

                        {
                            this.b = u92Var;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b32 = b15;
                            tq5 tq5Var = null;
                            byte b42 = 4;
                            u92 u92Var3 = this.b;
                            switch (b32) {
                                case 0:
                                    if (!gd2.V(u92Var3.B0)) {
                                        Bundle bundle = new Bundle();
                                        bundle.putLong("chat_id", u92Var3.A0);
                                        qd2 qd2Var = new qd2(bundle);
                                        lqb lqbVar42 = u92Var3.C0;
                                        qd2Var.b = lqbVar42;
                                        if (lqbVar42 != null) {
                                            if (qd2Var.a == null) {
                                                qd2Var.a = qd2Var.getMessagesController().O0(Long.valueOf(qd2Var.c));
                                            }
                                            qd2Var.d = new ArrayList();
                                            zsb zsbVar = lqbVar42.available_reactions;
                                            if (zsbVar instanceof atb) {
                                                qd2Var.w = (byte) 0;
                                            } else if (zsbVar instanceof btb) {
                                                qd2Var.w = (byte) 2;
                                            } else if (zsbVar instanceof ctb) {
                                                ctb ctbVar = (ctb) zsbVar;
                                                while (r9 < ctbVar.reactions.size()) {
                                                    if (ctbVar.reactions.get(r9) instanceof vqc) {
                                                        qd2Var.d.add(((vqc) ctbVar.reactions.get(r9)).emoticon);
                                                    }
                                                    r9++;
                                                }
                                                qd2Var.w = (byte) 1;
                                            }
                                        }
                                        u92Var3.presentFragment(qd2Var);
                                        break;
                                    } else {
                                        u92Var3.presentFragment(new f92(u92Var3.A0, u92Var3.C0));
                                        break;
                                    }
                                case 1:
                                    Bundle h = dd8.h(9, "chatMode");
                                    h.putLong("chat_id", u92Var3.A0);
                                    h.putLong("welcome_messages_chat_id", u92Var3.A0);
                                    u92Var3.presentFragment(new wu1(h));
                                    break;
                                case 2:
                                    q92 q92Var = u92Var3.V0;
                                    long j32 = u92Var3.G0;
                                    if (!u92Var3.s.g()) {
                                        s8d b22 = j32 == 0 ? null : u92Var3.getMessagesController().b2(Long.valueOf(j32));
                                        if (b22 == null) {
                                            iqb O0 = u92Var3.getMessagesController().O0(Long.valueOf(u92Var3.A0));
                                            wsb wsbVar = O0.photo;
                                            if (wsbVar != null && wsbVar.photo_big != null) {
                                                PhotoViewer.q0().U1(null, u92Var3, null);
                                                wsb wsbVar2 = O0.photo;
                                                int i92 = wsbVar2.dc_id;
                                                if (i92 != 0) {
                                                    wsbVar2.photo_big.dc_id = i92;
                                                }
                                                lqb lqbVar5 = u92Var3.C0;
                                                if (lqbVar5 != null) {
                                                    TLRPC.Photo photo = lqbVar5.chat_photo;
                                                    if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                        tq5Var = tq5.h(u92Var3.C0.chat_photo.video_sizes.get(0), u92Var3.C0.chat_photo);
                                                    }
                                                }
                                                PhotoViewer.q0().n1(null, O0.photo.photo_big, null, tq5Var, null, null, null, 0, q92Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        } else {
                                            q9d q9dVar = b22.photo;
                                            if (q9dVar != null && q9dVar.photo_big != null) {
                                                PhotoViewer.q0().U1(null, u92Var3, null);
                                                q9d q9dVar2 = b22.photo;
                                                int i102 = q9dVar2.dc_id;
                                                if (i102 != 0) {
                                                    q9dVar2.photo_big.dc_id = i102;
                                                }
                                                PhotoViewer.q0().n1(null, b22.photo.photo_big, null, null, null, null, null, 0, q92Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        }
                                    }
                                    break;
                                case 3:
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putLong("chat_id", u92Var3.A0);
                                    bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                    ig2 ig2Var = new ig2(bundle2);
                                    ig2Var.J0(u92Var3.C0);
                                    u92Var3.presentFragment(ig2Var);
                                    break;
                                case 4:
                                    Bundle bundle3 = new Bundle();
                                    bundle3.putLong("chat_id", u92Var3.A0);
                                    bundle3.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                    ig2 ig2Var2 = new ig2(bundle3);
                                    ig2Var2.J0(u92Var3.C0);
                                    u92Var3.presentFragment(ig2Var2);
                                    break;
                                case 5:
                                    u92Var3.presentFragment(new wv0(u92Var3.A0));
                                    break;
                                case 6:
                                    u92Var3.presentFragment(new mh1(-u92Var3.A0));
                                    break;
                                case 7:
                                    u92Var3.presentFragment(new vg1(u92Var3.B0));
                                    break;
                                case 8:
                                    u92Var3.presentFragment(t4b.l0(false, u92Var3.B0));
                                    break;
                                case 9:
                                    Bundle bundle4 = new Bundle();
                                    bundle4.putLong("bot_id", u92Var3.G0);
                                    u92Var3.presentFragment(new yf1(bundle4));
                                    break;
                                case 10:
                                    u92Var3.presentFragment(new fc(u92Var3.G0));
                                    break;
                                case 11:
                                    j4h.u(view.getContext(), "https://t.me/BotFather?start=" + u92.l0(u92Var3.H0) + "-intro");
                                    break;
                                case 12:
                                    j4h.u(view.getContext(), "https://t.me/BotFather?start=" + u92.l0(u92Var3.H0) + "-commands");
                                    break;
                                case 13:
                                    u92Var3.u0();
                                    break;
                                case 14:
                                    j4h.u(view.getContext(), "https://t.me/BotFather?start=" + u92.l0(u92Var3.H0));
                                    break;
                                case 15:
                                    u92Var3.p0();
                                    break;
                                case 16:
                                    u92 u92Var4 = this.b;
                                    sk.r(u92Var4, false, u92Var4.B0, null, false, true, true, false, new m92(u92Var4, (byte) 5));
                                    break;
                                case 17:
                                    if (pm.L1(u92Var3)) {
                                        vg6 vg6Var = new vg6(4);
                                        vg6Var.p0 = -u92Var3.A0;
                                        lqb lqbVar6 = u92Var3.C0;
                                        if (lqbVar6 != null) {
                                            xpb xpbVar = lqbVar6.location;
                                            if (xpbVar instanceof ypb) {
                                                vg6Var.L0 = (ypb) xpbVar;
                                            }
                                        }
                                        vg6Var.P0 = new m92(u92Var3, (byte) 7);
                                        u92Var3.presentFragment(vg6Var);
                                        break;
                                    }
                                    break;
                                case 18:
                                    long j42 = u92Var3.A0;
                                    rre rreVar72 = u92Var3.L;
                                    ga2 ga2Var = new ga2(j42, rreVar72 != null && rreVar72.getVisibility() == 0);
                                    lqb lqbVar7 = u92Var3.C0;
                                    ga2Var.c0 = lqbVar7;
                                    if (lqbVar7 != null) {
                                        kxb kxbVar = lqbVar7.exported_invite;
                                        if (kxbVar != null) {
                                            ga2Var.p0 = kxbVar;
                                        } else {
                                            ga2Var.k0(false);
                                        }
                                    }
                                    u92Var3.presentFragment(ga2Var);
                                    break;
                                case 19:
                                    ga2 ga2Var2 = new ga2(u92Var3.A0, false);
                                    ga2Var2.u0 = true;
                                    u92Var3.presentFragment(ga2Var2);
                                    break;
                                case 20:
                                    long j5 = u92Var3.A0;
                                    wa2 wa2Var = new wa2(null);
                                    wa2Var.w = new ArrayList();
                                    wa2Var.S = false;
                                    wa2Var.T = false;
                                    wa2Var.I = j5;
                                    iqb O02 = wa2Var.getMessagesController().O0(Long.valueOf(j5));
                                    wa2Var.f = O02;
                                    wa2Var.s = gd2.T(O02) && !wa2Var.f.megagroup;
                                    wa2Var.h = u92Var3.C0;
                                    u92Var3.presentFragment(wa2Var);
                                    break;
                                case 21:
                                    qo8 qo8Var = new qo8(u92Var3.A0);
                                    qo8Var.s = new m92(u92Var3, b42);
                                    u92Var3.presentFragment(qo8Var);
                                    break;
                                case 22:
                                    u92Var3.m0();
                                    break;
                                case 23:
                                    zf5 zf5Var = new zf5(-u92Var3.B0.id);
                                    zf5Var.c = u92Var3.Q0;
                                    zf5Var.p0 = u92Var3;
                                    u92Var3.presentFragment(zf5Var);
                                    break;
                                case 24:
                                    Bundle bundle5 = new Bundle();
                                    bundle5.putLong("chat_id", u92Var3.A0);
                                    bundle5.putInt(TeXSymbolParser.TYPE_ATTR, (!(u92Var3.N0 || u92Var3.B0.gigagroup) || gd2.Y(u92Var3.B0)) ? 3 : 0);
                                    ig2 ig2Var3 = new ig2(bundle5);
                                    ig2Var3.J0(u92Var3.C0);
                                    u92Var3.presentFragment(ig2Var3);
                                    break;
                                default:
                                    zn6 zn6Var = new zn6(u92Var3.A0, 0, 0L);
                                    lqb lqbVar8 = u92Var3.C0;
                                    zn6Var.t0(lqbVar8, lqbVar8.exported_invite);
                                    u92Var3.presentFragment(zn6Var);
                                    break;
                            }
                        }
                    });
                    rre rreVar18 = new rre(context2);
                    u92Var.T = rreVar18;
                    bwe.Q(rreVar18, ave.L0(false), xveVar, bwe.M(i11));
                    u92Var.T.setOnClickListener(new View.OnClickListener(u92Var) { // from class: g92
                        public final /* synthetic */ u92 b;

                        {
                            this.b = u92Var;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b32 = b14;
                            tq5 tq5Var = null;
                            byte b42 = 4;
                            u92 u92Var3 = this.b;
                            switch (b32) {
                                case 0:
                                    if (!gd2.V(u92Var3.B0)) {
                                        Bundle bundle = new Bundle();
                                        bundle.putLong("chat_id", u92Var3.A0);
                                        qd2 qd2Var = new qd2(bundle);
                                        lqb lqbVar42 = u92Var3.C0;
                                        qd2Var.b = lqbVar42;
                                        if (lqbVar42 != null) {
                                            if (qd2Var.a == null) {
                                                qd2Var.a = qd2Var.getMessagesController().O0(Long.valueOf(qd2Var.c));
                                            }
                                            qd2Var.d = new ArrayList();
                                            zsb zsbVar = lqbVar42.available_reactions;
                                            if (zsbVar instanceof atb) {
                                                qd2Var.w = (byte) 0;
                                            } else if (zsbVar instanceof btb) {
                                                qd2Var.w = (byte) 2;
                                            } else if (zsbVar instanceof ctb) {
                                                ctb ctbVar = (ctb) zsbVar;
                                                while (r9 < ctbVar.reactions.size()) {
                                                    if (ctbVar.reactions.get(r9) instanceof vqc) {
                                                        qd2Var.d.add(((vqc) ctbVar.reactions.get(r9)).emoticon);
                                                    }
                                                    r9++;
                                                }
                                                qd2Var.w = (byte) 1;
                                            }
                                        }
                                        u92Var3.presentFragment(qd2Var);
                                        break;
                                    } else {
                                        u92Var3.presentFragment(new f92(u92Var3.A0, u92Var3.C0));
                                        break;
                                    }
                                case 1:
                                    Bundle h = dd8.h(9, "chatMode");
                                    h.putLong("chat_id", u92Var3.A0);
                                    h.putLong("welcome_messages_chat_id", u92Var3.A0);
                                    u92Var3.presentFragment(new wu1(h));
                                    break;
                                case 2:
                                    q92 q92Var = u92Var3.V0;
                                    long j32 = u92Var3.G0;
                                    if (!u92Var3.s.g()) {
                                        s8d b22 = j32 == 0 ? null : u92Var3.getMessagesController().b2(Long.valueOf(j32));
                                        if (b22 == null) {
                                            iqb O0 = u92Var3.getMessagesController().O0(Long.valueOf(u92Var3.A0));
                                            wsb wsbVar = O0.photo;
                                            if (wsbVar != null && wsbVar.photo_big != null) {
                                                PhotoViewer.q0().U1(null, u92Var3, null);
                                                wsb wsbVar2 = O0.photo;
                                                int i92 = wsbVar2.dc_id;
                                                if (i92 != 0) {
                                                    wsbVar2.photo_big.dc_id = i92;
                                                }
                                                lqb lqbVar5 = u92Var3.C0;
                                                if (lqbVar5 != null) {
                                                    TLRPC.Photo photo = lqbVar5.chat_photo;
                                                    if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                        tq5Var = tq5.h(u92Var3.C0.chat_photo.video_sizes.get(0), u92Var3.C0.chat_photo);
                                                    }
                                                }
                                                PhotoViewer.q0().n1(null, O0.photo.photo_big, null, tq5Var, null, null, null, 0, q92Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        } else {
                                            q9d q9dVar = b22.photo;
                                            if (q9dVar != null && q9dVar.photo_big != null) {
                                                PhotoViewer.q0().U1(null, u92Var3, null);
                                                q9d q9dVar2 = b22.photo;
                                                int i102 = q9dVar2.dc_id;
                                                if (i102 != 0) {
                                                    q9dVar2.photo_big.dc_id = i102;
                                                }
                                                PhotoViewer.q0().n1(null, b22.photo.photo_big, null, null, null, null, null, 0, q92Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        }
                                    }
                                    break;
                                case 3:
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putLong("chat_id", u92Var3.A0);
                                    bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                    ig2 ig2Var = new ig2(bundle2);
                                    ig2Var.J0(u92Var3.C0);
                                    u92Var3.presentFragment(ig2Var);
                                    break;
                                case 4:
                                    Bundle bundle3 = new Bundle();
                                    bundle3.putLong("chat_id", u92Var3.A0);
                                    bundle3.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                    ig2 ig2Var2 = new ig2(bundle3);
                                    ig2Var2.J0(u92Var3.C0);
                                    u92Var3.presentFragment(ig2Var2);
                                    break;
                                case 5:
                                    u92Var3.presentFragment(new wv0(u92Var3.A0));
                                    break;
                                case 6:
                                    u92Var3.presentFragment(new mh1(-u92Var3.A0));
                                    break;
                                case 7:
                                    u92Var3.presentFragment(new vg1(u92Var3.B0));
                                    break;
                                case 8:
                                    u92Var3.presentFragment(t4b.l0(false, u92Var3.B0));
                                    break;
                                case 9:
                                    Bundle bundle4 = new Bundle();
                                    bundle4.putLong("bot_id", u92Var3.G0);
                                    u92Var3.presentFragment(new yf1(bundle4));
                                    break;
                                case 10:
                                    u92Var3.presentFragment(new fc(u92Var3.G0));
                                    break;
                                case 11:
                                    j4h.u(view.getContext(), "https://t.me/BotFather?start=" + u92.l0(u92Var3.H0) + "-intro");
                                    break;
                                case 12:
                                    j4h.u(view.getContext(), "https://t.me/BotFather?start=" + u92.l0(u92Var3.H0) + "-commands");
                                    break;
                                case 13:
                                    u92Var3.u0();
                                    break;
                                case 14:
                                    j4h.u(view.getContext(), "https://t.me/BotFather?start=" + u92.l0(u92Var3.H0));
                                    break;
                                case 15:
                                    u92Var3.p0();
                                    break;
                                case 16:
                                    u92 u92Var4 = this.b;
                                    sk.r(u92Var4, false, u92Var4.B0, null, false, true, true, false, new m92(u92Var4, (byte) 5));
                                    break;
                                case 17:
                                    if (pm.L1(u92Var3)) {
                                        vg6 vg6Var = new vg6(4);
                                        vg6Var.p0 = -u92Var3.A0;
                                        lqb lqbVar6 = u92Var3.C0;
                                        if (lqbVar6 != null) {
                                            xpb xpbVar = lqbVar6.location;
                                            if (xpbVar instanceof ypb) {
                                                vg6Var.L0 = (ypb) xpbVar;
                                            }
                                        }
                                        vg6Var.P0 = new m92(u92Var3, (byte) 7);
                                        u92Var3.presentFragment(vg6Var);
                                        break;
                                    }
                                    break;
                                case 18:
                                    long j42 = u92Var3.A0;
                                    rre rreVar72 = u92Var3.L;
                                    ga2 ga2Var = new ga2(j42, rreVar72 != null && rreVar72.getVisibility() == 0);
                                    lqb lqbVar7 = u92Var3.C0;
                                    ga2Var.c0 = lqbVar7;
                                    if (lqbVar7 != null) {
                                        kxb kxbVar = lqbVar7.exported_invite;
                                        if (kxbVar != null) {
                                            ga2Var.p0 = kxbVar;
                                        } else {
                                            ga2Var.k0(false);
                                        }
                                    }
                                    u92Var3.presentFragment(ga2Var);
                                    break;
                                case 19:
                                    ga2 ga2Var2 = new ga2(u92Var3.A0, false);
                                    ga2Var2.u0 = true;
                                    u92Var3.presentFragment(ga2Var2);
                                    break;
                                case 20:
                                    long j5 = u92Var3.A0;
                                    wa2 wa2Var = new wa2(null);
                                    wa2Var.w = new ArrayList();
                                    wa2Var.S = false;
                                    wa2Var.T = false;
                                    wa2Var.I = j5;
                                    iqb O02 = wa2Var.getMessagesController().O0(Long.valueOf(j5));
                                    wa2Var.f = O02;
                                    wa2Var.s = gd2.T(O02) && !wa2Var.f.megagroup;
                                    wa2Var.h = u92Var3.C0;
                                    u92Var3.presentFragment(wa2Var);
                                    break;
                                case 21:
                                    qo8 qo8Var = new qo8(u92Var3.A0);
                                    qo8Var.s = new m92(u92Var3, b42);
                                    u92Var3.presentFragment(qo8Var);
                                    break;
                                case 22:
                                    u92Var3.m0();
                                    break;
                                case 23:
                                    zf5 zf5Var = new zf5(-u92Var3.B0.id);
                                    zf5Var.c = u92Var3.Q0;
                                    zf5Var.p0 = u92Var3;
                                    u92Var3.presentFragment(zf5Var);
                                    break;
                                case 24:
                                    Bundle bundle5 = new Bundle();
                                    bundle5.putLong("chat_id", u92Var3.A0);
                                    bundle5.putInt(TeXSymbolParser.TYPE_ATTR, (!(u92Var3.N0 || u92Var3.B0.gigagroup) || gd2.Y(u92Var3.B0)) ? 3 : 0);
                                    ig2 ig2Var3 = new ig2(bundle5);
                                    ig2Var3.J0(u92Var3.C0);
                                    u92Var3.presentFragment(ig2Var3);
                                    break;
                                default:
                                    zn6 zn6Var = new zn6(u92Var3.A0, 0, 0L);
                                    lqb lqbVar8 = u92Var3.C0;
                                    zn6Var.t0(lqbVar8, lqbVar8.exported_invite);
                                    u92Var3.presentFragment(zn6Var);
                                    break;
                            }
                        }
                    });
                    if (gd2.y(28, u92Var.B0)) {
                        rre rreVar19 = new rre(context2);
                        u92Var.j0 = rreVar19;
                        bwe.Q(rreVar19, ave.L0(false), xveVar, bwe.M(i11));
                        final byte b16 = 1;
                        u92Var.j0.setOnClickListener(new View.OnClickListener(u92Var) { // from class: g92
                            public final /* synthetic */ u92 b;

                            {
                                this.b = u92Var;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                byte b32 = b16;
                                tq5 tq5Var = null;
                                byte b42 = 4;
                                u92 u92Var3 = this.b;
                                switch (b32) {
                                    case 0:
                                        if (!gd2.V(u92Var3.B0)) {
                                            Bundle bundle = new Bundle();
                                            bundle.putLong("chat_id", u92Var3.A0);
                                            qd2 qd2Var = new qd2(bundle);
                                            lqb lqbVar42 = u92Var3.C0;
                                            qd2Var.b = lqbVar42;
                                            if (lqbVar42 != null) {
                                                if (qd2Var.a == null) {
                                                    qd2Var.a = qd2Var.getMessagesController().O0(Long.valueOf(qd2Var.c));
                                                }
                                                qd2Var.d = new ArrayList();
                                                zsb zsbVar = lqbVar42.available_reactions;
                                                if (zsbVar instanceof atb) {
                                                    qd2Var.w = (byte) 0;
                                                } else if (zsbVar instanceof btb) {
                                                    qd2Var.w = (byte) 2;
                                                } else if (zsbVar instanceof ctb) {
                                                    ctb ctbVar = (ctb) zsbVar;
                                                    while (r9 < ctbVar.reactions.size()) {
                                                        if (ctbVar.reactions.get(r9) instanceof vqc) {
                                                            qd2Var.d.add(((vqc) ctbVar.reactions.get(r9)).emoticon);
                                                        }
                                                        r9++;
                                                    }
                                                    qd2Var.w = (byte) 1;
                                                }
                                            }
                                            u92Var3.presentFragment(qd2Var);
                                            break;
                                        } else {
                                            u92Var3.presentFragment(new f92(u92Var3.A0, u92Var3.C0));
                                            break;
                                        }
                                    case 1:
                                        Bundle h = dd8.h(9, "chatMode");
                                        h.putLong("chat_id", u92Var3.A0);
                                        h.putLong("welcome_messages_chat_id", u92Var3.A0);
                                        u92Var3.presentFragment(new wu1(h));
                                        break;
                                    case 2:
                                        q92 q92Var = u92Var3.V0;
                                        long j32 = u92Var3.G0;
                                        if (!u92Var3.s.g()) {
                                            s8d b22 = j32 == 0 ? null : u92Var3.getMessagesController().b2(Long.valueOf(j32));
                                            if (b22 == null) {
                                                iqb O0 = u92Var3.getMessagesController().O0(Long.valueOf(u92Var3.A0));
                                                wsb wsbVar = O0.photo;
                                                if (wsbVar != null && wsbVar.photo_big != null) {
                                                    PhotoViewer.q0().U1(null, u92Var3, null);
                                                    wsb wsbVar2 = O0.photo;
                                                    int i92 = wsbVar2.dc_id;
                                                    if (i92 != 0) {
                                                        wsbVar2.photo_big.dc_id = i92;
                                                    }
                                                    lqb lqbVar5 = u92Var3.C0;
                                                    if (lqbVar5 != null) {
                                                        TLRPC.Photo photo = lqbVar5.chat_photo;
                                                        if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                            tq5Var = tq5.h(u92Var3.C0.chat_photo.video_sizes.get(0), u92Var3.C0.chat_photo);
                                                        }
                                                    }
                                                    PhotoViewer.q0().n1(null, O0.photo.photo_big, null, tq5Var, null, null, null, 0, q92Var, null, 0L, 0L, 0L, true, null, null);
                                                    break;
                                                }
                                            } else {
                                                q9d q9dVar = b22.photo;
                                                if (q9dVar != null && q9dVar.photo_big != null) {
                                                    PhotoViewer.q0().U1(null, u92Var3, null);
                                                    q9d q9dVar2 = b22.photo;
                                                    int i102 = q9dVar2.dc_id;
                                                    if (i102 != 0) {
                                                        q9dVar2.photo_big.dc_id = i102;
                                                    }
                                                    PhotoViewer.q0().n1(null, b22.photo.photo_big, null, null, null, null, null, 0, q92Var, null, 0L, 0L, 0L, true, null, null);
                                                    break;
                                                }
                                            }
                                        }
                                        break;
                                    case 3:
                                        Bundle bundle2 = new Bundle();
                                        bundle2.putLong("chat_id", u92Var3.A0);
                                        bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                        ig2 ig2Var = new ig2(bundle2);
                                        ig2Var.J0(u92Var3.C0);
                                        u92Var3.presentFragment(ig2Var);
                                        break;
                                    case 4:
                                        Bundle bundle3 = new Bundle();
                                        bundle3.putLong("chat_id", u92Var3.A0);
                                        bundle3.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                        ig2 ig2Var2 = new ig2(bundle3);
                                        ig2Var2.J0(u92Var3.C0);
                                        u92Var3.presentFragment(ig2Var2);
                                        break;
                                    case 5:
                                        u92Var3.presentFragment(new wv0(u92Var3.A0));
                                        break;
                                    case 6:
                                        u92Var3.presentFragment(new mh1(-u92Var3.A0));
                                        break;
                                    case 7:
                                        u92Var3.presentFragment(new vg1(u92Var3.B0));
                                        break;
                                    case 8:
                                        u92Var3.presentFragment(t4b.l0(false, u92Var3.B0));
                                        break;
                                    case 9:
                                        Bundle bundle4 = new Bundle();
                                        bundle4.putLong("bot_id", u92Var3.G0);
                                        u92Var3.presentFragment(new yf1(bundle4));
                                        break;
                                    case 10:
                                        u92Var3.presentFragment(new fc(u92Var3.G0));
                                        break;
                                    case 11:
                                        j4h.u(view.getContext(), "https://t.me/BotFather?start=" + u92.l0(u92Var3.H0) + "-intro");
                                        break;
                                    case 12:
                                        j4h.u(view.getContext(), "https://t.me/BotFather?start=" + u92.l0(u92Var3.H0) + "-commands");
                                        break;
                                    case 13:
                                        u92Var3.u0();
                                        break;
                                    case 14:
                                        j4h.u(view.getContext(), "https://t.me/BotFather?start=" + u92.l0(u92Var3.H0));
                                        break;
                                    case 15:
                                        u92Var3.p0();
                                        break;
                                    case 16:
                                        u92 u92Var4 = this.b;
                                        sk.r(u92Var4, false, u92Var4.B0, null, false, true, true, false, new m92(u92Var4, (byte) 5));
                                        break;
                                    case 17:
                                        if (pm.L1(u92Var3)) {
                                            vg6 vg6Var = new vg6(4);
                                            vg6Var.p0 = -u92Var3.A0;
                                            lqb lqbVar6 = u92Var3.C0;
                                            if (lqbVar6 != null) {
                                                xpb xpbVar = lqbVar6.location;
                                                if (xpbVar instanceof ypb) {
                                                    vg6Var.L0 = (ypb) xpbVar;
                                                }
                                            }
                                            vg6Var.P0 = new m92(u92Var3, (byte) 7);
                                            u92Var3.presentFragment(vg6Var);
                                            break;
                                        }
                                        break;
                                    case 18:
                                        long j42 = u92Var3.A0;
                                        rre rreVar72 = u92Var3.L;
                                        ga2 ga2Var = new ga2(j42, rreVar72 != null && rreVar72.getVisibility() == 0);
                                        lqb lqbVar7 = u92Var3.C0;
                                        ga2Var.c0 = lqbVar7;
                                        if (lqbVar7 != null) {
                                            kxb kxbVar = lqbVar7.exported_invite;
                                            if (kxbVar != null) {
                                                ga2Var.p0 = kxbVar;
                                            } else {
                                                ga2Var.k0(false);
                                            }
                                        }
                                        u92Var3.presentFragment(ga2Var);
                                        break;
                                    case 19:
                                        ga2 ga2Var2 = new ga2(u92Var3.A0, false);
                                        ga2Var2.u0 = true;
                                        u92Var3.presentFragment(ga2Var2);
                                        break;
                                    case 20:
                                        long j5 = u92Var3.A0;
                                        wa2 wa2Var = new wa2(null);
                                        wa2Var.w = new ArrayList();
                                        wa2Var.S = false;
                                        wa2Var.T = false;
                                        wa2Var.I = j5;
                                        iqb O02 = wa2Var.getMessagesController().O0(Long.valueOf(j5));
                                        wa2Var.f = O02;
                                        wa2Var.s = gd2.T(O02) && !wa2Var.f.megagroup;
                                        wa2Var.h = u92Var3.C0;
                                        u92Var3.presentFragment(wa2Var);
                                        break;
                                    case 21:
                                        qo8 qo8Var = new qo8(u92Var3.A0);
                                        qo8Var.s = new m92(u92Var3, b42);
                                        u92Var3.presentFragment(qo8Var);
                                        break;
                                    case 22:
                                        u92Var3.m0();
                                        break;
                                    case 23:
                                        zf5 zf5Var = new zf5(-u92Var3.B0.id);
                                        zf5Var.c = u92Var3.Q0;
                                        zf5Var.p0 = u92Var3;
                                        u92Var3.presentFragment(zf5Var);
                                        break;
                                    case 24:
                                        Bundle bundle5 = new Bundle();
                                        bundle5.putLong("chat_id", u92Var3.A0);
                                        bundle5.putInt(TeXSymbolParser.TYPE_ATTR, (!(u92Var3.N0 || u92Var3.B0.gigagroup) || gd2.Y(u92Var3.B0)) ? 3 : 0);
                                        ig2 ig2Var3 = new ig2(bundle5);
                                        ig2Var3.J0(u92Var3.C0);
                                        u92Var3.presentFragment(ig2Var3);
                                        break;
                                    default:
                                        zn6 zn6Var = new zn6(u92Var3.A0, 0, 0L);
                                        lqb lqbVar8 = u92Var3.C0;
                                        zn6Var.t0(lqbVar8, lqbVar8.exported_invite);
                                        u92Var3.presentFragment(zn6Var);
                                        break;
                                }
                            }
                        });
                        u92Var.k0();
                    }
                    rre rreVar20 = new rre(context2);
                    u92Var.b0 = rreVar20;
                    bwe.Q(rreVar20, ave.L0(false), xveVar, bwe.M(i11));
                    final byte b17 = 3;
                    u92Var.b0.setOnClickListener(new View.OnClickListener(u92Var) { // from class: g92
                        public final /* synthetic */ u92 b;

                        {
                            this.b = u92Var;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b32 = b17;
                            tq5 tq5Var = null;
                            byte b42 = 4;
                            u92 u92Var3 = this.b;
                            switch (b32) {
                                case 0:
                                    if (!gd2.V(u92Var3.B0)) {
                                        Bundle bundle = new Bundle();
                                        bundle.putLong("chat_id", u92Var3.A0);
                                        qd2 qd2Var = new qd2(bundle);
                                        lqb lqbVar42 = u92Var3.C0;
                                        qd2Var.b = lqbVar42;
                                        if (lqbVar42 != null) {
                                            if (qd2Var.a == null) {
                                                qd2Var.a = qd2Var.getMessagesController().O0(Long.valueOf(qd2Var.c));
                                            }
                                            qd2Var.d = new ArrayList();
                                            zsb zsbVar = lqbVar42.available_reactions;
                                            if (zsbVar instanceof atb) {
                                                qd2Var.w = (byte) 0;
                                            } else if (zsbVar instanceof btb) {
                                                qd2Var.w = (byte) 2;
                                            } else if (zsbVar instanceof ctb) {
                                                ctb ctbVar = (ctb) zsbVar;
                                                while (r9 < ctbVar.reactions.size()) {
                                                    if (ctbVar.reactions.get(r9) instanceof vqc) {
                                                        qd2Var.d.add(((vqc) ctbVar.reactions.get(r9)).emoticon);
                                                    }
                                                    r9++;
                                                }
                                                qd2Var.w = (byte) 1;
                                            }
                                        }
                                        u92Var3.presentFragment(qd2Var);
                                        break;
                                    } else {
                                        u92Var3.presentFragment(new f92(u92Var3.A0, u92Var3.C0));
                                        break;
                                    }
                                case 1:
                                    Bundle h = dd8.h(9, "chatMode");
                                    h.putLong("chat_id", u92Var3.A0);
                                    h.putLong("welcome_messages_chat_id", u92Var3.A0);
                                    u92Var3.presentFragment(new wu1(h));
                                    break;
                                case 2:
                                    q92 q92Var = u92Var3.V0;
                                    long j32 = u92Var3.G0;
                                    if (!u92Var3.s.g()) {
                                        s8d b22 = j32 == 0 ? null : u92Var3.getMessagesController().b2(Long.valueOf(j32));
                                        if (b22 == null) {
                                            iqb O0 = u92Var3.getMessagesController().O0(Long.valueOf(u92Var3.A0));
                                            wsb wsbVar = O0.photo;
                                            if (wsbVar != null && wsbVar.photo_big != null) {
                                                PhotoViewer.q0().U1(null, u92Var3, null);
                                                wsb wsbVar2 = O0.photo;
                                                int i92 = wsbVar2.dc_id;
                                                if (i92 != 0) {
                                                    wsbVar2.photo_big.dc_id = i92;
                                                }
                                                lqb lqbVar5 = u92Var3.C0;
                                                if (lqbVar5 != null) {
                                                    TLRPC.Photo photo = lqbVar5.chat_photo;
                                                    if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                        tq5Var = tq5.h(u92Var3.C0.chat_photo.video_sizes.get(0), u92Var3.C0.chat_photo);
                                                    }
                                                }
                                                PhotoViewer.q0().n1(null, O0.photo.photo_big, null, tq5Var, null, null, null, 0, q92Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        } else {
                                            q9d q9dVar = b22.photo;
                                            if (q9dVar != null && q9dVar.photo_big != null) {
                                                PhotoViewer.q0().U1(null, u92Var3, null);
                                                q9d q9dVar2 = b22.photo;
                                                int i102 = q9dVar2.dc_id;
                                                if (i102 != 0) {
                                                    q9dVar2.photo_big.dc_id = i102;
                                                }
                                                PhotoViewer.q0().n1(null, b22.photo.photo_big, null, null, null, null, null, 0, q92Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        }
                                    }
                                    break;
                                case 3:
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putLong("chat_id", u92Var3.A0);
                                    bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                    ig2 ig2Var = new ig2(bundle2);
                                    ig2Var.J0(u92Var3.C0);
                                    u92Var3.presentFragment(ig2Var);
                                    break;
                                case 4:
                                    Bundle bundle3 = new Bundle();
                                    bundle3.putLong("chat_id", u92Var3.A0);
                                    bundle3.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                    ig2 ig2Var2 = new ig2(bundle3);
                                    ig2Var2.J0(u92Var3.C0);
                                    u92Var3.presentFragment(ig2Var2);
                                    break;
                                case 5:
                                    u92Var3.presentFragment(new wv0(u92Var3.A0));
                                    break;
                                case 6:
                                    u92Var3.presentFragment(new mh1(-u92Var3.A0));
                                    break;
                                case 7:
                                    u92Var3.presentFragment(new vg1(u92Var3.B0));
                                    break;
                                case 8:
                                    u92Var3.presentFragment(t4b.l0(false, u92Var3.B0));
                                    break;
                                case 9:
                                    Bundle bundle4 = new Bundle();
                                    bundle4.putLong("bot_id", u92Var3.G0);
                                    u92Var3.presentFragment(new yf1(bundle4));
                                    break;
                                case 10:
                                    u92Var3.presentFragment(new fc(u92Var3.G0));
                                    break;
                                case 11:
                                    j4h.u(view.getContext(), "https://t.me/BotFather?start=" + u92.l0(u92Var3.H0) + "-intro");
                                    break;
                                case 12:
                                    j4h.u(view.getContext(), "https://t.me/BotFather?start=" + u92.l0(u92Var3.H0) + "-commands");
                                    break;
                                case 13:
                                    u92Var3.u0();
                                    break;
                                case 14:
                                    j4h.u(view.getContext(), "https://t.me/BotFather?start=" + u92.l0(u92Var3.H0));
                                    break;
                                case 15:
                                    u92Var3.p0();
                                    break;
                                case 16:
                                    u92 u92Var4 = this.b;
                                    sk.r(u92Var4, false, u92Var4.B0, null, false, true, true, false, new m92(u92Var4, (byte) 5));
                                    break;
                                case 17:
                                    if (pm.L1(u92Var3)) {
                                        vg6 vg6Var = new vg6(4);
                                        vg6Var.p0 = -u92Var3.A0;
                                        lqb lqbVar6 = u92Var3.C0;
                                        if (lqbVar6 != null) {
                                            xpb xpbVar = lqbVar6.location;
                                            if (xpbVar instanceof ypb) {
                                                vg6Var.L0 = (ypb) xpbVar;
                                            }
                                        }
                                        vg6Var.P0 = new m92(u92Var3, (byte) 7);
                                        u92Var3.presentFragment(vg6Var);
                                        break;
                                    }
                                    break;
                                case 18:
                                    long j42 = u92Var3.A0;
                                    rre rreVar72 = u92Var3.L;
                                    ga2 ga2Var = new ga2(j42, rreVar72 != null && rreVar72.getVisibility() == 0);
                                    lqb lqbVar7 = u92Var3.C0;
                                    ga2Var.c0 = lqbVar7;
                                    if (lqbVar7 != null) {
                                        kxb kxbVar = lqbVar7.exported_invite;
                                        if (kxbVar != null) {
                                            ga2Var.p0 = kxbVar;
                                        } else {
                                            ga2Var.k0(false);
                                        }
                                    }
                                    u92Var3.presentFragment(ga2Var);
                                    break;
                                case 19:
                                    ga2 ga2Var2 = new ga2(u92Var3.A0, false);
                                    ga2Var2.u0 = true;
                                    u92Var3.presentFragment(ga2Var2);
                                    break;
                                case 20:
                                    long j5 = u92Var3.A0;
                                    wa2 wa2Var = new wa2(null);
                                    wa2Var.w = new ArrayList();
                                    wa2Var.S = false;
                                    wa2Var.T = false;
                                    wa2Var.I = j5;
                                    iqb O02 = wa2Var.getMessagesController().O0(Long.valueOf(j5));
                                    wa2Var.f = O02;
                                    wa2Var.s = gd2.T(O02) && !wa2Var.f.megagroup;
                                    wa2Var.h = u92Var3.C0;
                                    u92Var3.presentFragment(wa2Var);
                                    break;
                                case 21:
                                    qo8 qo8Var = new qo8(u92Var3.A0);
                                    qo8Var.s = new m92(u92Var3, b42);
                                    u92Var3.presentFragment(qo8Var);
                                    break;
                                case 22:
                                    u92Var3.m0();
                                    break;
                                case 23:
                                    zf5 zf5Var = new zf5(-u92Var3.B0.id);
                                    zf5Var.c = u92Var3.Q0;
                                    zf5Var.p0 = u92Var3;
                                    u92Var3.presentFragment(zf5Var);
                                    break;
                                case 24:
                                    Bundle bundle5 = new Bundle();
                                    bundle5.putLong("chat_id", u92Var3.A0);
                                    bundle5.putInt(TeXSymbolParser.TYPE_ATTR, (!(u92Var3.N0 || u92Var3.B0.gigagroup) || gd2.Y(u92Var3.B0)) ? 3 : 0);
                                    ig2 ig2Var3 = new ig2(bundle5);
                                    ig2Var3.J0(u92Var3.C0);
                                    u92Var3.presentFragment(ig2Var3);
                                    break;
                                default:
                                    zn6 zn6Var = new zn6(u92Var3.A0, 0, 0L);
                                    lqb lqbVar8 = u92Var3.C0;
                                    zn6Var.t0(lqbVar8, lqbVar8.exported_invite);
                                    u92Var3.presentFragment(zn6Var);
                                    break;
                            }
                        }
                    });
                    rre rreVar21 = new rre(context2);
                    u92Var.Y = rreVar21;
                    bwe.Q(rreVar21, ave.L0(false), xveVar, bwe.M(i11));
                    final byte b18 = 4;
                    u92Var.Y.setOnClickListener(new View.OnClickListener(u92Var) { // from class: g92
                        public final /* synthetic */ u92 b;

                        {
                            this.b = u92Var;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b32 = b18;
                            tq5 tq5Var = null;
                            byte b42 = 4;
                            u92 u92Var3 = this.b;
                            switch (b32) {
                                case 0:
                                    if (!gd2.V(u92Var3.B0)) {
                                        Bundle bundle = new Bundle();
                                        bundle.putLong("chat_id", u92Var3.A0);
                                        qd2 qd2Var = new qd2(bundle);
                                        lqb lqbVar42 = u92Var3.C0;
                                        qd2Var.b = lqbVar42;
                                        if (lqbVar42 != null) {
                                            if (qd2Var.a == null) {
                                                qd2Var.a = qd2Var.getMessagesController().O0(Long.valueOf(qd2Var.c));
                                            }
                                            qd2Var.d = new ArrayList();
                                            zsb zsbVar = lqbVar42.available_reactions;
                                            if (zsbVar instanceof atb) {
                                                qd2Var.w = (byte) 0;
                                            } else if (zsbVar instanceof btb) {
                                                qd2Var.w = (byte) 2;
                                            } else if (zsbVar instanceof ctb) {
                                                ctb ctbVar = (ctb) zsbVar;
                                                while (r9 < ctbVar.reactions.size()) {
                                                    if (ctbVar.reactions.get(r9) instanceof vqc) {
                                                        qd2Var.d.add(((vqc) ctbVar.reactions.get(r9)).emoticon);
                                                    }
                                                    r9++;
                                                }
                                                qd2Var.w = (byte) 1;
                                            }
                                        }
                                        u92Var3.presentFragment(qd2Var);
                                        break;
                                    } else {
                                        u92Var3.presentFragment(new f92(u92Var3.A0, u92Var3.C0));
                                        break;
                                    }
                                case 1:
                                    Bundle h = dd8.h(9, "chatMode");
                                    h.putLong("chat_id", u92Var3.A0);
                                    h.putLong("welcome_messages_chat_id", u92Var3.A0);
                                    u92Var3.presentFragment(new wu1(h));
                                    break;
                                case 2:
                                    q92 q92Var = u92Var3.V0;
                                    long j32 = u92Var3.G0;
                                    if (!u92Var3.s.g()) {
                                        s8d b22 = j32 == 0 ? null : u92Var3.getMessagesController().b2(Long.valueOf(j32));
                                        if (b22 == null) {
                                            iqb O0 = u92Var3.getMessagesController().O0(Long.valueOf(u92Var3.A0));
                                            wsb wsbVar = O0.photo;
                                            if (wsbVar != null && wsbVar.photo_big != null) {
                                                PhotoViewer.q0().U1(null, u92Var3, null);
                                                wsb wsbVar2 = O0.photo;
                                                int i92 = wsbVar2.dc_id;
                                                if (i92 != 0) {
                                                    wsbVar2.photo_big.dc_id = i92;
                                                }
                                                lqb lqbVar5 = u92Var3.C0;
                                                if (lqbVar5 != null) {
                                                    TLRPC.Photo photo = lqbVar5.chat_photo;
                                                    if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                        tq5Var = tq5.h(u92Var3.C0.chat_photo.video_sizes.get(0), u92Var3.C0.chat_photo);
                                                    }
                                                }
                                                PhotoViewer.q0().n1(null, O0.photo.photo_big, null, tq5Var, null, null, null, 0, q92Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        } else {
                                            q9d q9dVar = b22.photo;
                                            if (q9dVar != null && q9dVar.photo_big != null) {
                                                PhotoViewer.q0().U1(null, u92Var3, null);
                                                q9d q9dVar2 = b22.photo;
                                                int i102 = q9dVar2.dc_id;
                                                if (i102 != 0) {
                                                    q9dVar2.photo_big.dc_id = i102;
                                                }
                                                PhotoViewer.q0().n1(null, b22.photo.photo_big, null, null, null, null, null, 0, q92Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        }
                                    }
                                    break;
                                case 3:
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putLong("chat_id", u92Var3.A0);
                                    bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                    ig2 ig2Var = new ig2(bundle2);
                                    ig2Var.J0(u92Var3.C0);
                                    u92Var3.presentFragment(ig2Var);
                                    break;
                                case 4:
                                    Bundle bundle3 = new Bundle();
                                    bundle3.putLong("chat_id", u92Var3.A0);
                                    bundle3.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                    ig2 ig2Var2 = new ig2(bundle3);
                                    ig2Var2.J0(u92Var3.C0);
                                    u92Var3.presentFragment(ig2Var2);
                                    break;
                                case 5:
                                    u92Var3.presentFragment(new wv0(u92Var3.A0));
                                    break;
                                case 6:
                                    u92Var3.presentFragment(new mh1(-u92Var3.A0));
                                    break;
                                case 7:
                                    u92Var3.presentFragment(new vg1(u92Var3.B0));
                                    break;
                                case 8:
                                    u92Var3.presentFragment(t4b.l0(false, u92Var3.B0));
                                    break;
                                case 9:
                                    Bundle bundle4 = new Bundle();
                                    bundle4.putLong("bot_id", u92Var3.G0);
                                    u92Var3.presentFragment(new yf1(bundle4));
                                    break;
                                case 10:
                                    u92Var3.presentFragment(new fc(u92Var3.G0));
                                    break;
                                case 11:
                                    j4h.u(view.getContext(), "https://t.me/BotFather?start=" + u92.l0(u92Var3.H0) + "-intro");
                                    break;
                                case 12:
                                    j4h.u(view.getContext(), "https://t.me/BotFather?start=" + u92.l0(u92Var3.H0) + "-commands");
                                    break;
                                case 13:
                                    u92Var3.u0();
                                    break;
                                case 14:
                                    j4h.u(view.getContext(), "https://t.me/BotFather?start=" + u92.l0(u92Var3.H0));
                                    break;
                                case 15:
                                    u92Var3.p0();
                                    break;
                                case 16:
                                    u92 u92Var4 = this.b;
                                    sk.r(u92Var4, false, u92Var4.B0, null, false, true, true, false, new m92(u92Var4, (byte) 5));
                                    break;
                                case 17:
                                    if (pm.L1(u92Var3)) {
                                        vg6 vg6Var = new vg6(4);
                                        vg6Var.p0 = -u92Var3.A0;
                                        lqb lqbVar6 = u92Var3.C0;
                                        if (lqbVar6 != null) {
                                            xpb xpbVar = lqbVar6.location;
                                            if (xpbVar instanceof ypb) {
                                                vg6Var.L0 = (ypb) xpbVar;
                                            }
                                        }
                                        vg6Var.P0 = new m92(u92Var3, (byte) 7);
                                        u92Var3.presentFragment(vg6Var);
                                        break;
                                    }
                                    break;
                                case 18:
                                    long j42 = u92Var3.A0;
                                    rre rreVar72 = u92Var3.L;
                                    ga2 ga2Var = new ga2(j42, rreVar72 != null && rreVar72.getVisibility() == 0);
                                    lqb lqbVar7 = u92Var3.C0;
                                    ga2Var.c0 = lqbVar7;
                                    if (lqbVar7 != null) {
                                        kxb kxbVar = lqbVar7.exported_invite;
                                        if (kxbVar != null) {
                                            ga2Var.p0 = kxbVar;
                                        } else {
                                            ga2Var.k0(false);
                                        }
                                    }
                                    u92Var3.presentFragment(ga2Var);
                                    break;
                                case 19:
                                    ga2 ga2Var2 = new ga2(u92Var3.A0, false);
                                    ga2Var2.u0 = true;
                                    u92Var3.presentFragment(ga2Var2);
                                    break;
                                case 20:
                                    long j5 = u92Var3.A0;
                                    wa2 wa2Var = new wa2(null);
                                    wa2Var.w = new ArrayList();
                                    wa2Var.S = false;
                                    wa2Var.T = false;
                                    wa2Var.I = j5;
                                    iqb O02 = wa2Var.getMessagesController().O0(Long.valueOf(j5));
                                    wa2Var.f = O02;
                                    wa2Var.s = gd2.T(O02) && !wa2Var.f.megagroup;
                                    wa2Var.h = u92Var3.C0;
                                    u92Var3.presentFragment(wa2Var);
                                    break;
                                case 21:
                                    qo8 qo8Var = new qo8(u92Var3.A0);
                                    qo8Var.s = new m92(u92Var3, b42);
                                    u92Var3.presentFragment(qo8Var);
                                    break;
                                case 22:
                                    u92Var3.m0();
                                    break;
                                case 23:
                                    zf5 zf5Var = new zf5(-u92Var3.B0.id);
                                    zf5Var.c = u92Var3.Q0;
                                    zf5Var.p0 = u92Var3;
                                    u92Var3.presentFragment(zf5Var);
                                    break;
                                case 24:
                                    Bundle bundle5 = new Bundle();
                                    bundle5.putLong("chat_id", u92Var3.A0);
                                    bundle5.putInt(TeXSymbolParser.TYPE_ATTR, (!(u92Var3.N0 || u92Var3.B0.gigagroup) || gd2.Y(u92Var3.B0)) ? 3 : 0);
                                    ig2 ig2Var3 = new ig2(bundle5);
                                    ig2Var3.J0(u92Var3.C0);
                                    u92Var3.presentFragment(ig2Var3);
                                    break;
                                default:
                                    zn6 zn6Var = new zn6(u92Var3.A0, 0, 0L);
                                    lqb lqbVar8 = u92Var3.C0;
                                    zn6Var.t0(lqbVar8, lqbVar8.exported_invite);
                                    u92Var3.presentFragment(zn6Var);
                                    break;
                            }
                        }
                    });
                    if (!gd2.V(u92Var.B0)) {
                        rre rreVar22 = new rre(context2);
                        u92Var.Z = rreVar22;
                        bwe.Q(rreVar22, ave.L0(false), xveVar, bwe.M(i11));
                        final byte b19 = 5;
                        u92Var.Z.setOnClickListener(new View.OnClickListener(u92Var) { // from class: g92
                            public final /* synthetic */ u92 b;

                            {
                                this.b = u92Var;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                byte b32 = b19;
                                tq5 tq5Var = null;
                                byte b42 = 4;
                                u92 u92Var3 = this.b;
                                switch (b32) {
                                    case 0:
                                        if (!gd2.V(u92Var3.B0)) {
                                            Bundle bundle = new Bundle();
                                            bundle.putLong("chat_id", u92Var3.A0);
                                            qd2 qd2Var = new qd2(bundle);
                                            lqb lqbVar42 = u92Var3.C0;
                                            qd2Var.b = lqbVar42;
                                            if (lqbVar42 != null) {
                                                if (qd2Var.a == null) {
                                                    qd2Var.a = qd2Var.getMessagesController().O0(Long.valueOf(qd2Var.c));
                                                }
                                                qd2Var.d = new ArrayList();
                                                zsb zsbVar = lqbVar42.available_reactions;
                                                if (zsbVar instanceof atb) {
                                                    qd2Var.w = (byte) 0;
                                                } else if (zsbVar instanceof btb) {
                                                    qd2Var.w = (byte) 2;
                                                } else if (zsbVar instanceof ctb) {
                                                    ctb ctbVar = (ctb) zsbVar;
                                                    while (r9 < ctbVar.reactions.size()) {
                                                        if (ctbVar.reactions.get(r9) instanceof vqc) {
                                                            qd2Var.d.add(((vqc) ctbVar.reactions.get(r9)).emoticon);
                                                        }
                                                        r9++;
                                                    }
                                                    qd2Var.w = (byte) 1;
                                                }
                                            }
                                            u92Var3.presentFragment(qd2Var);
                                            break;
                                        } else {
                                            u92Var3.presentFragment(new f92(u92Var3.A0, u92Var3.C0));
                                            break;
                                        }
                                    case 1:
                                        Bundle h = dd8.h(9, "chatMode");
                                        h.putLong("chat_id", u92Var3.A0);
                                        h.putLong("welcome_messages_chat_id", u92Var3.A0);
                                        u92Var3.presentFragment(new wu1(h));
                                        break;
                                    case 2:
                                        q92 q92Var = u92Var3.V0;
                                        long j32 = u92Var3.G0;
                                        if (!u92Var3.s.g()) {
                                            s8d b22 = j32 == 0 ? null : u92Var3.getMessagesController().b2(Long.valueOf(j32));
                                            if (b22 == null) {
                                                iqb O0 = u92Var3.getMessagesController().O0(Long.valueOf(u92Var3.A0));
                                                wsb wsbVar = O0.photo;
                                                if (wsbVar != null && wsbVar.photo_big != null) {
                                                    PhotoViewer.q0().U1(null, u92Var3, null);
                                                    wsb wsbVar2 = O0.photo;
                                                    int i92 = wsbVar2.dc_id;
                                                    if (i92 != 0) {
                                                        wsbVar2.photo_big.dc_id = i92;
                                                    }
                                                    lqb lqbVar5 = u92Var3.C0;
                                                    if (lqbVar5 != null) {
                                                        TLRPC.Photo photo = lqbVar5.chat_photo;
                                                        if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                            tq5Var = tq5.h(u92Var3.C0.chat_photo.video_sizes.get(0), u92Var3.C0.chat_photo);
                                                        }
                                                    }
                                                    PhotoViewer.q0().n1(null, O0.photo.photo_big, null, tq5Var, null, null, null, 0, q92Var, null, 0L, 0L, 0L, true, null, null);
                                                    break;
                                                }
                                            } else {
                                                q9d q9dVar = b22.photo;
                                                if (q9dVar != null && q9dVar.photo_big != null) {
                                                    PhotoViewer.q0().U1(null, u92Var3, null);
                                                    q9d q9dVar2 = b22.photo;
                                                    int i102 = q9dVar2.dc_id;
                                                    if (i102 != 0) {
                                                        q9dVar2.photo_big.dc_id = i102;
                                                    }
                                                    PhotoViewer.q0().n1(null, b22.photo.photo_big, null, null, null, null, null, 0, q92Var, null, 0L, 0L, 0L, true, null, null);
                                                    break;
                                                }
                                            }
                                        }
                                        break;
                                    case 3:
                                        Bundle bundle2 = new Bundle();
                                        bundle2.putLong("chat_id", u92Var3.A0);
                                        bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                        ig2 ig2Var = new ig2(bundle2);
                                        ig2Var.J0(u92Var3.C0);
                                        u92Var3.presentFragment(ig2Var);
                                        break;
                                    case 4:
                                        Bundle bundle3 = new Bundle();
                                        bundle3.putLong("chat_id", u92Var3.A0);
                                        bundle3.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                        ig2 ig2Var2 = new ig2(bundle3);
                                        ig2Var2.J0(u92Var3.C0);
                                        u92Var3.presentFragment(ig2Var2);
                                        break;
                                    case 5:
                                        u92Var3.presentFragment(new wv0(u92Var3.A0));
                                        break;
                                    case 6:
                                        u92Var3.presentFragment(new mh1(-u92Var3.A0));
                                        break;
                                    case 7:
                                        u92Var3.presentFragment(new vg1(u92Var3.B0));
                                        break;
                                    case 8:
                                        u92Var3.presentFragment(t4b.l0(false, u92Var3.B0));
                                        break;
                                    case 9:
                                        Bundle bundle4 = new Bundle();
                                        bundle4.putLong("bot_id", u92Var3.G0);
                                        u92Var3.presentFragment(new yf1(bundle4));
                                        break;
                                    case 10:
                                        u92Var3.presentFragment(new fc(u92Var3.G0));
                                        break;
                                    case 11:
                                        j4h.u(view.getContext(), "https://t.me/BotFather?start=" + u92.l0(u92Var3.H0) + "-intro");
                                        break;
                                    case 12:
                                        j4h.u(view.getContext(), "https://t.me/BotFather?start=" + u92.l0(u92Var3.H0) + "-commands");
                                        break;
                                    case 13:
                                        u92Var3.u0();
                                        break;
                                    case 14:
                                        j4h.u(view.getContext(), "https://t.me/BotFather?start=" + u92.l0(u92Var3.H0));
                                        break;
                                    case 15:
                                        u92Var3.p0();
                                        break;
                                    case 16:
                                        u92 u92Var4 = this.b;
                                        sk.r(u92Var4, false, u92Var4.B0, null, false, true, true, false, new m92(u92Var4, (byte) 5));
                                        break;
                                    case 17:
                                        if (pm.L1(u92Var3)) {
                                            vg6 vg6Var = new vg6(4);
                                            vg6Var.p0 = -u92Var3.A0;
                                            lqb lqbVar6 = u92Var3.C0;
                                            if (lqbVar6 != null) {
                                                xpb xpbVar = lqbVar6.location;
                                                if (xpbVar instanceof ypb) {
                                                    vg6Var.L0 = (ypb) xpbVar;
                                                }
                                            }
                                            vg6Var.P0 = new m92(u92Var3, (byte) 7);
                                            u92Var3.presentFragment(vg6Var);
                                            break;
                                        }
                                        break;
                                    case 18:
                                        long j42 = u92Var3.A0;
                                        rre rreVar72 = u92Var3.L;
                                        ga2 ga2Var = new ga2(j42, rreVar72 != null && rreVar72.getVisibility() == 0);
                                        lqb lqbVar7 = u92Var3.C0;
                                        ga2Var.c0 = lqbVar7;
                                        if (lqbVar7 != null) {
                                            kxb kxbVar = lqbVar7.exported_invite;
                                            if (kxbVar != null) {
                                                ga2Var.p0 = kxbVar;
                                            } else {
                                                ga2Var.k0(false);
                                            }
                                        }
                                        u92Var3.presentFragment(ga2Var);
                                        break;
                                    case 19:
                                        ga2 ga2Var2 = new ga2(u92Var3.A0, false);
                                        ga2Var2.u0 = true;
                                        u92Var3.presentFragment(ga2Var2);
                                        break;
                                    case 20:
                                        long j5 = u92Var3.A0;
                                        wa2 wa2Var = new wa2(null);
                                        wa2Var.w = new ArrayList();
                                        wa2Var.S = false;
                                        wa2Var.T = false;
                                        wa2Var.I = j5;
                                        iqb O02 = wa2Var.getMessagesController().O0(Long.valueOf(j5));
                                        wa2Var.f = O02;
                                        wa2Var.s = gd2.T(O02) && !wa2Var.f.megagroup;
                                        wa2Var.h = u92Var3.C0;
                                        u92Var3.presentFragment(wa2Var);
                                        break;
                                    case 21:
                                        qo8 qo8Var = new qo8(u92Var3.A0);
                                        qo8Var.s = new m92(u92Var3, b42);
                                        u92Var3.presentFragment(qo8Var);
                                        break;
                                    case 22:
                                        u92Var3.m0();
                                        break;
                                    case 23:
                                        zf5 zf5Var = new zf5(-u92Var3.B0.id);
                                        zf5Var.c = u92Var3.Q0;
                                        zf5Var.p0 = u92Var3;
                                        u92Var3.presentFragment(zf5Var);
                                        break;
                                    case 24:
                                        Bundle bundle5 = new Bundle();
                                        bundle5.putLong("chat_id", u92Var3.A0);
                                        bundle5.putInt(TeXSymbolParser.TYPE_ATTR, (!(u92Var3.N0 || u92Var3.B0.gigagroup) || gd2.Y(u92Var3.B0)) ? 3 : 0);
                                        ig2 ig2Var3 = new ig2(bundle5);
                                        ig2Var3.J0(u92Var3.C0);
                                        u92Var3.presentFragment(ig2Var3);
                                        break;
                                    default:
                                        zn6 zn6Var = new zn6(u92Var3.A0, 0, 0L);
                                        lqb lqbVar8 = u92Var3.C0;
                                        zn6Var.t0(lqbVar8, lqbVar8.exported_invite);
                                        u92Var3.presentFragment(zn6Var);
                                        break;
                                }
                            }
                        });
                    }
                    rre rreVar23 = new rre(context2);
                    u92Var.e0 = rreVar23;
                    rreVar23.o(R.drawable.menu_feature_premium, i0(rf6.L0(2131752408)), false);
                    bwe.Q(u92Var.e0, ave.L0(false), xveVar, bwe.M(i11));
                    final byte b20 = 6;
                    u92Var.e0.setOnClickListener(new View.OnClickListener(u92Var) { // from class: g92
                        public final /* synthetic */ u92 b;

                        {
                            this.b = u92Var;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b32 = b20;
                            tq5 tq5Var = null;
                            byte b42 = 4;
                            u92 u92Var3 = this.b;
                            switch (b32) {
                                case 0:
                                    if (!gd2.V(u92Var3.B0)) {
                                        Bundle bundle = new Bundle();
                                        bundle.putLong("chat_id", u92Var3.A0);
                                        qd2 qd2Var = new qd2(bundle);
                                        lqb lqbVar42 = u92Var3.C0;
                                        qd2Var.b = lqbVar42;
                                        if (lqbVar42 != null) {
                                            if (qd2Var.a == null) {
                                                qd2Var.a = qd2Var.getMessagesController().O0(Long.valueOf(qd2Var.c));
                                            }
                                            qd2Var.d = new ArrayList();
                                            zsb zsbVar = lqbVar42.available_reactions;
                                            if (zsbVar instanceof atb) {
                                                qd2Var.w = (byte) 0;
                                            } else if (zsbVar instanceof btb) {
                                                qd2Var.w = (byte) 2;
                                            } else if (zsbVar instanceof ctb) {
                                                ctb ctbVar = (ctb) zsbVar;
                                                while (r9 < ctbVar.reactions.size()) {
                                                    if (ctbVar.reactions.get(r9) instanceof vqc) {
                                                        qd2Var.d.add(((vqc) ctbVar.reactions.get(r9)).emoticon);
                                                    }
                                                    r9++;
                                                }
                                                qd2Var.w = (byte) 1;
                                            }
                                        }
                                        u92Var3.presentFragment(qd2Var);
                                        break;
                                    } else {
                                        u92Var3.presentFragment(new f92(u92Var3.A0, u92Var3.C0));
                                        break;
                                    }
                                case 1:
                                    Bundle h = dd8.h(9, "chatMode");
                                    h.putLong("chat_id", u92Var3.A0);
                                    h.putLong("welcome_messages_chat_id", u92Var3.A0);
                                    u92Var3.presentFragment(new wu1(h));
                                    break;
                                case 2:
                                    q92 q92Var = u92Var3.V0;
                                    long j32 = u92Var3.G0;
                                    if (!u92Var3.s.g()) {
                                        s8d b22 = j32 == 0 ? null : u92Var3.getMessagesController().b2(Long.valueOf(j32));
                                        if (b22 == null) {
                                            iqb O0 = u92Var3.getMessagesController().O0(Long.valueOf(u92Var3.A0));
                                            wsb wsbVar = O0.photo;
                                            if (wsbVar != null && wsbVar.photo_big != null) {
                                                PhotoViewer.q0().U1(null, u92Var3, null);
                                                wsb wsbVar2 = O0.photo;
                                                int i92 = wsbVar2.dc_id;
                                                if (i92 != 0) {
                                                    wsbVar2.photo_big.dc_id = i92;
                                                }
                                                lqb lqbVar5 = u92Var3.C0;
                                                if (lqbVar5 != null) {
                                                    TLRPC.Photo photo = lqbVar5.chat_photo;
                                                    if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                        tq5Var = tq5.h(u92Var3.C0.chat_photo.video_sizes.get(0), u92Var3.C0.chat_photo);
                                                    }
                                                }
                                                PhotoViewer.q0().n1(null, O0.photo.photo_big, null, tq5Var, null, null, null, 0, q92Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        } else {
                                            q9d q9dVar = b22.photo;
                                            if (q9dVar != null && q9dVar.photo_big != null) {
                                                PhotoViewer.q0().U1(null, u92Var3, null);
                                                q9d q9dVar2 = b22.photo;
                                                int i102 = q9dVar2.dc_id;
                                                if (i102 != 0) {
                                                    q9dVar2.photo_big.dc_id = i102;
                                                }
                                                PhotoViewer.q0().n1(null, b22.photo.photo_big, null, null, null, null, null, 0, q92Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        }
                                    }
                                    break;
                                case 3:
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putLong("chat_id", u92Var3.A0);
                                    bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                    ig2 ig2Var = new ig2(bundle2);
                                    ig2Var.J0(u92Var3.C0);
                                    u92Var3.presentFragment(ig2Var);
                                    break;
                                case 4:
                                    Bundle bundle3 = new Bundle();
                                    bundle3.putLong("chat_id", u92Var3.A0);
                                    bundle3.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                    ig2 ig2Var2 = new ig2(bundle3);
                                    ig2Var2.J0(u92Var3.C0);
                                    u92Var3.presentFragment(ig2Var2);
                                    break;
                                case 5:
                                    u92Var3.presentFragment(new wv0(u92Var3.A0));
                                    break;
                                case 6:
                                    u92Var3.presentFragment(new mh1(-u92Var3.A0));
                                    break;
                                case 7:
                                    u92Var3.presentFragment(new vg1(u92Var3.B0));
                                    break;
                                case 8:
                                    u92Var3.presentFragment(t4b.l0(false, u92Var3.B0));
                                    break;
                                case 9:
                                    Bundle bundle4 = new Bundle();
                                    bundle4.putLong("bot_id", u92Var3.G0);
                                    u92Var3.presentFragment(new yf1(bundle4));
                                    break;
                                case 10:
                                    u92Var3.presentFragment(new fc(u92Var3.G0));
                                    break;
                                case 11:
                                    j4h.u(view.getContext(), "https://t.me/BotFather?start=" + u92.l0(u92Var3.H0) + "-intro");
                                    break;
                                case 12:
                                    j4h.u(view.getContext(), "https://t.me/BotFather?start=" + u92.l0(u92Var3.H0) + "-commands");
                                    break;
                                case 13:
                                    u92Var3.u0();
                                    break;
                                case 14:
                                    j4h.u(view.getContext(), "https://t.me/BotFather?start=" + u92.l0(u92Var3.H0));
                                    break;
                                case 15:
                                    u92Var3.p0();
                                    break;
                                case 16:
                                    u92 u92Var4 = this.b;
                                    sk.r(u92Var4, false, u92Var4.B0, null, false, true, true, false, new m92(u92Var4, (byte) 5));
                                    break;
                                case 17:
                                    if (pm.L1(u92Var3)) {
                                        vg6 vg6Var = new vg6(4);
                                        vg6Var.p0 = -u92Var3.A0;
                                        lqb lqbVar6 = u92Var3.C0;
                                        if (lqbVar6 != null) {
                                            xpb xpbVar = lqbVar6.location;
                                            if (xpbVar instanceof ypb) {
                                                vg6Var.L0 = (ypb) xpbVar;
                                            }
                                        }
                                        vg6Var.P0 = new m92(u92Var3, (byte) 7);
                                        u92Var3.presentFragment(vg6Var);
                                        break;
                                    }
                                    break;
                                case 18:
                                    long j42 = u92Var3.A0;
                                    rre rreVar72 = u92Var3.L;
                                    ga2 ga2Var = new ga2(j42, rreVar72 != null && rreVar72.getVisibility() == 0);
                                    lqb lqbVar7 = u92Var3.C0;
                                    ga2Var.c0 = lqbVar7;
                                    if (lqbVar7 != null) {
                                        kxb kxbVar = lqbVar7.exported_invite;
                                        if (kxbVar != null) {
                                            ga2Var.p0 = kxbVar;
                                        } else {
                                            ga2Var.k0(false);
                                        }
                                    }
                                    u92Var3.presentFragment(ga2Var);
                                    break;
                                case 19:
                                    ga2 ga2Var2 = new ga2(u92Var3.A0, false);
                                    ga2Var2.u0 = true;
                                    u92Var3.presentFragment(ga2Var2);
                                    break;
                                case 20:
                                    long j5 = u92Var3.A0;
                                    wa2 wa2Var = new wa2(null);
                                    wa2Var.w = new ArrayList();
                                    wa2Var.S = false;
                                    wa2Var.T = false;
                                    wa2Var.I = j5;
                                    iqb O02 = wa2Var.getMessagesController().O0(Long.valueOf(j5));
                                    wa2Var.f = O02;
                                    wa2Var.s = gd2.T(O02) && !wa2Var.f.megagroup;
                                    wa2Var.h = u92Var3.C0;
                                    u92Var3.presentFragment(wa2Var);
                                    break;
                                case 21:
                                    qo8 qo8Var = new qo8(u92Var3.A0);
                                    qo8Var.s = new m92(u92Var3, b42);
                                    u92Var3.presentFragment(qo8Var);
                                    break;
                                case 22:
                                    u92Var3.m0();
                                    break;
                                case 23:
                                    zf5 zf5Var = new zf5(-u92Var3.B0.id);
                                    zf5Var.c = u92Var3.Q0;
                                    zf5Var.p0 = u92Var3;
                                    u92Var3.presentFragment(zf5Var);
                                    break;
                                case 24:
                                    Bundle bundle5 = new Bundle();
                                    bundle5.putLong("chat_id", u92Var3.A0);
                                    bundle5.putInt(TeXSymbolParser.TYPE_ATTR, (!(u92Var3.N0 || u92Var3.B0.gigagroup) || gd2.Y(u92Var3.B0)) ? 3 : 0);
                                    ig2 ig2Var3 = new ig2(bundle5);
                                    ig2Var3.J0(u92Var3.C0);
                                    u92Var3.presentFragment(ig2Var3);
                                    break;
                                default:
                                    zn6 zn6Var = new zn6(u92Var3.A0, 0, 0L);
                                    lqb lqbVar8 = u92Var3.C0;
                                    zn6Var.t0(lqbVar8, lqbVar8.exported_invite);
                                    u92Var3.presentFragment(zn6Var);
                                    break;
                            }
                        }
                    });
                    u92Var.e0.setVisibility(8);
                    if (!gd2.T(u92Var.B0) || u92Var.B0.gigagroup) {
                        rre rreVar24 = new rre(context2);
                        u92Var.d0 = rreVar24;
                        rreVar24.o(R.drawable.msg_log, rf6.L0(2131751002), false);
                        bwe.Q(u92Var.d0, ave.L0(false), xveVar, bwe.M(i11));
                        final byte b21 = 7;
                        u92Var.d0.setOnClickListener(new View.OnClickListener(u92Var) { // from class: g92
                            public final /* synthetic */ u92 b;

                            {
                                this.b = u92Var;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                byte b32 = b21;
                                tq5 tq5Var = null;
                                byte b42 = 4;
                                u92 u92Var3 = this.b;
                                switch (b32) {
                                    case 0:
                                        if (!gd2.V(u92Var3.B0)) {
                                            Bundle bundle = new Bundle();
                                            bundle.putLong("chat_id", u92Var3.A0);
                                            qd2 qd2Var = new qd2(bundle);
                                            lqb lqbVar42 = u92Var3.C0;
                                            qd2Var.b = lqbVar42;
                                            if (lqbVar42 != null) {
                                                if (qd2Var.a == null) {
                                                    qd2Var.a = qd2Var.getMessagesController().O0(Long.valueOf(qd2Var.c));
                                                }
                                                qd2Var.d = new ArrayList();
                                                zsb zsbVar = lqbVar42.available_reactions;
                                                if (zsbVar instanceof atb) {
                                                    qd2Var.w = (byte) 0;
                                                } else if (zsbVar instanceof btb) {
                                                    qd2Var.w = (byte) 2;
                                                } else if (zsbVar instanceof ctb) {
                                                    ctb ctbVar = (ctb) zsbVar;
                                                    while (r9 < ctbVar.reactions.size()) {
                                                        if (ctbVar.reactions.get(r9) instanceof vqc) {
                                                            qd2Var.d.add(((vqc) ctbVar.reactions.get(r9)).emoticon);
                                                        }
                                                        r9++;
                                                    }
                                                    qd2Var.w = (byte) 1;
                                                }
                                            }
                                            u92Var3.presentFragment(qd2Var);
                                            break;
                                        } else {
                                            u92Var3.presentFragment(new f92(u92Var3.A0, u92Var3.C0));
                                            break;
                                        }
                                    case 1:
                                        Bundle h = dd8.h(9, "chatMode");
                                        h.putLong("chat_id", u92Var3.A0);
                                        h.putLong("welcome_messages_chat_id", u92Var3.A0);
                                        u92Var3.presentFragment(new wu1(h));
                                        break;
                                    case 2:
                                        q92 q92Var = u92Var3.V0;
                                        long j32 = u92Var3.G0;
                                        if (!u92Var3.s.g()) {
                                            s8d b22 = j32 == 0 ? null : u92Var3.getMessagesController().b2(Long.valueOf(j32));
                                            if (b22 == null) {
                                                iqb O0 = u92Var3.getMessagesController().O0(Long.valueOf(u92Var3.A0));
                                                wsb wsbVar = O0.photo;
                                                if (wsbVar != null && wsbVar.photo_big != null) {
                                                    PhotoViewer.q0().U1(null, u92Var3, null);
                                                    wsb wsbVar2 = O0.photo;
                                                    int i92 = wsbVar2.dc_id;
                                                    if (i92 != 0) {
                                                        wsbVar2.photo_big.dc_id = i92;
                                                    }
                                                    lqb lqbVar5 = u92Var3.C0;
                                                    if (lqbVar5 != null) {
                                                        TLRPC.Photo photo = lqbVar5.chat_photo;
                                                        if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                            tq5Var = tq5.h(u92Var3.C0.chat_photo.video_sizes.get(0), u92Var3.C0.chat_photo);
                                                        }
                                                    }
                                                    PhotoViewer.q0().n1(null, O0.photo.photo_big, null, tq5Var, null, null, null, 0, q92Var, null, 0L, 0L, 0L, true, null, null);
                                                    break;
                                                }
                                            } else {
                                                q9d q9dVar = b22.photo;
                                                if (q9dVar != null && q9dVar.photo_big != null) {
                                                    PhotoViewer.q0().U1(null, u92Var3, null);
                                                    q9d q9dVar2 = b22.photo;
                                                    int i102 = q9dVar2.dc_id;
                                                    if (i102 != 0) {
                                                        q9dVar2.photo_big.dc_id = i102;
                                                    }
                                                    PhotoViewer.q0().n1(null, b22.photo.photo_big, null, null, null, null, null, 0, q92Var, null, 0L, 0L, 0L, true, null, null);
                                                    break;
                                                }
                                            }
                                        }
                                        break;
                                    case 3:
                                        Bundle bundle2 = new Bundle();
                                        bundle2.putLong("chat_id", u92Var3.A0);
                                        bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                        ig2 ig2Var = new ig2(bundle2);
                                        ig2Var.J0(u92Var3.C0);
                                        u92Var3.presentFragment(ig2Var);
                                        break;
                                    case 4:
                                        Bundle bundle3 = new Bundle();
                                        bundle3.putLong("chat_id", u92Var3.A0);
                                        bundle3.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                        ig2 ig2Var2 = new ig2(bundle3);
                                        ig2Var2.J0(u92Var3.C0);
                                        u92Var3.presentFragment(ig2Var2);
                                        break;
                                    case 5:
                                        u92Var3.presentFragment(new wv0(u92Var3.A0));
                                        break;
                                    case 6:
                                        u92Var3.presentFragment(new mh1(-u92Var3.A0));
                                        break;
                                    case 7:
                                        u92Var3.presentFragment(new vg1(u92Var3.B0));
                                        break;
                                    case 8:
                                        u92Var3.presentFragment(t4b.l0(false, u92Var3.B0));
                                        break;
                                    case 9:
                                        Bundle bundle4 = new Bundle();
                                        bundle4.putLong("bot_id", u92Var3.G0);
                                        u92Var3.presentFragment(new yf1(bundle4));
                                        break;
                                    case 10:
                                        u92Var3.presentFragment(new fc(u92Var3.G0));
                                        break;
                                    case 11:
                                        j4h.u(view.getContext(), "https://t.me/BotFather?start=" + u92.l0(u92Var3.H0) + "-intro");
                                        break;
                                    case 12:
                                        j4h.u(view.getContext(), "https://t.me/BotFather?start=" + u92.l0(u92Var3.H0) + "-commands");
                                        break;
                                    case 13:
                                        u92Var3.u0();
                                        break;
                                    case 14:
                                        j4h.u(view.getContext(), "https://t.me/BotFather?start=" + u92.l0(u92Var3.H0));
                                        break;
                                    case 15:
                                        u92Var3.p0();
                                        break;
                                    case 16:
                                        u92 u92Var4 = this.b;
                                        sk.r(u92Var4, false, u92Var4.B0, null, false, true, true, false, new m92(u92Var4, (byte) 5));
                                        break;
                                    case 17:
                                        if (pm.L1(u92Var3)) {
                                            vg6 vg6Var = new vg6(4);
                                            vg6Var.p0 = -u92Var3.A0;
                                            lqb lqbVar6 = u92Var3.C0;
                                            if (lqbVar6 != null) {
                                                xpb xpbVar = lqbVar6.location;
                                                if (xpbVar instanceof ypb) {
                                                    vg6Var.L0 = (ypb) xpbVar;
                                                }
                                            }
                                            vg6Var.P0 = new m92(u92Var3, (byte) 7);
                                            u92Var3.presentFragment(vg6Var);
                                            break;
                                        }
                                        break;
                                    case 18:
                                        long j42 = u92Var3.A0;
                                        rre rreVar72 = u92Var3.L;
                                        ga2 ga2Var = new ga2(j42, rreVar72 != null && rreVar72.getVisibility() == 0);
                                        lqb lqbVar7 = u92Var3.C0;
                                        ga2Var.c0 = lqbVar7;
                                        if (lqbVar7 != null) {
                                            kxb kxbVar = lqbVar7.exported_invite;
                                            if (kxbVar != null) {
                                                ga2Var.p0 = kxbVar;
                                            } else {
                                                ga2Var.k0(false);
                                            }
                                        }
                                        u92Var3.presentFragment(ga2Var);
                                        break;
                                    case 19:
                                        ga2 ga2Var2 = new ga2(u92Var3.A0, false);
                                        ga2Var2.u0 = true;
                                        u92Var3.presentFragment(ga2Var2);
                                        break;
                                    case 20:
                                        long j5 = u92Var3.A0;
                                        wa2 wa2Var = new wa2(null);
                                        wa2Var.w = new ArrayList();
                                        wa2Var.S = false;
                                        wa2Var.T = false;
                                        wa2Var.I = j5;
                                        iqb O02 = wa2Var.getMessagesController().O0(Long.valueOf(j5));
                                        wa2Var.f = O02;
                                        wa2Var.s = gd2.T(O02) && !wa2Var.f.megagroup;
                                        wa2Var.h = u92Var3.C0;
                                        u92Var3.presentFragment(wa2Var);
                                        break;
                                    case 21:
                                        qo8 qo8Var = new qo8(u92Var3.A0);
                                        qo8Var.s = new m92(u92Var3, b42);
                                        u92Var3.presentFragment(qo8Var);
                                        break;
                                    case 22:
                                        u92Var3.m0();
                                        break;
                                    case 23:
                                        zf5 zf5Var = new zf5(-u92Var3.B0.id);
                                        zf5Var.c = u92Var3.Q0;
                                        zf5Var.p0 = u92Var3;
                                        u92Var3.presentFragment(zf5Var);
                                        break;
                                    case 24:
                                        Bundle bundle5 = new Bundle();
                                        bundle5.putLong("chat_id", u92Var3.A0);
                                        bundle5.putInt(TeXSymbolParser.TYPE_ATTR, (!(u92Var3.N0 || u92Var3.B0.gigagroup) || gd2.Y(u92Var3.B0)) ? 3 : 0);
                                        ig2 ig2Var3 = new ig2(bundle5);
                                        ig2Var3.J0(u92Var3.C0);
                                        u92Var3.presentFragment(ig2Var3);
                                        break;
                                    default:
                                        zn6 zn6Var = new zn6(u92Var3.A0, 0, 0L);
                                        lqb lqbVar8 = u92Var3.C0;
                                        zn6Var.t0(lqbVar8, lqbVar8.exported_invite);
                                        u92Var3.presentFragment(zn6Var);
                                        break;
                                }
                            }
                        });
                    }
                    if (gd2.R(u92Var.B0)) {
                        rre rreVar25 = new rre(context2);
                        u92Var.f0 = rreVar25;
                        rreVar25.o(R.drawable.msg_stats, rf6.L0(2131744309), true);
                        bwe.Q(u92Var.f0, ave.L0(false), xveVar, bwe.M(i11));
                        final byte b22 = 8;
                        u92Var.f0.setOnClickListener(new View.OnClickListener(u92Var) { // from class: g92
                            public final /* synthetic */ u92 b;

                            {
                                this.b = u92Var;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                byte b32 = b22;
                                tq5 tq5Var = null;
                                byte b42 = 4;
                                u92 u92Var3 = this.b;
                                switch (b32) {
                                    case 0:
                                        if (!gd2.V(u92Var3.B0)) {
                                            Bundle bundle = new Bundle();
                                            bundle.putLong("chat_id", u92Var3.A0);
                                            qd2 qd2Var = new qd2(bundle);
                                            lqb lqbVar42 = u92Var3.C0;
                                            qd2Var.b = lqbVar42;
                                            if (lqbVar42 != null) {
                                                if (qd2Var.a == null) {
                                                    qd2Var.a = qd2Var.getMessagesController().O0(Long.valueOf(qd2Var.c));
                                                }
                                                qd2Var.d = new ArrayList();
                                                zsb zsbVar = lqbVar42.available_reactions;
                                                if (zsbVar instanceof atb) {
                                                    qd2Var.w = (byte) 0;
                                                } else if (zsbVar instanceof btb) {
                                                    qd2Var.w = (byte) 2;
                                                } else if (zsbVar instanceof ctb) {
                                                    ctb ctbVar = (ctb) zsbVar;
                                                    while (r9 < ctbVar.reactions.size()) {
                                                        if (ctbVar.reactions.get(r9) instanceof vqc) {
                                                            qd2Var.d.add(((vqc) ctbVar.reactions.get(r9)).emoticon);
                                                        }
                                                        r9++;
                                                    }
                                                    qd2Var.w = (byte) 1;
                                                }
                                            }
                                            u92Var3.presentFragment(qd2Var);
                                            break;
                                        } else {
                                            u92Var3.presentFragment(new f92(u92Var3.A0, u92Var3.C0));
                                            break;
                                        }
                                    case 1:
                                        Bundle h = dd8.h(9, "chatMode");
                                        h.putLong("chat_id", u92Var3.A0);
                                        h.putLong("welcome_messages_chat_id", u92Var3.A0);
                                        u92Var3.presentFragment(new wu1(h));
                                        break;
                                    case 2:
                                        q92 q92Var = u92Var3.V0;
                                        long j32 = u92Var3.G0;
                                        if (!u92Var3.s.g()) {
                                            s8d b222 = j32 == 0 ? null : u92Var3.getMessagesController().b2(Long.valueOf(j32));
                                            if (b222 == null) {
                                                iqb O0 = u92Var3.getMessagesController().O0(Long.valueOf(u92Var3.A0));
                                                wsb wsbVar = O0.photo;
                                                if (wsbVar != null && wsbVar.photo_big != null) {
                                                    PhotoViewer.q0().U1(null, u92Var3, null);
                                                    wsb wsbVar2 = O0.photo;
                                                    int i92 = wsbVar2.dc_id;
                                                    if (i92 != 0) {
                                                        wsbVar2.photo_big.dc_id = i92;
                                                    }
                                                    lqb lqbVar5 = u92Var3.C0;
                                                    if (lqbVar5 != null) {
                                                        TLRPC.Photo photo = lqbVar5.chat_photo;
                                                        if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                            tq5Var = tq5.h(u92Var3.C0.chat_photo.video_sizes.get(0), u92Var3.C0.chat_photo);
                                                        }
                                                    }
                                                    PhotoViewer.q0().n1(null, O0.photo.photo_big, null, tq5Var, null, null, null, 0, q92Var, null, 0L, 0L, 0L, true, null, null);
                                                    break;
                                                }
                                            } else {
                                                q9d q9dVar = b222.photo;
                                                if (q9dVar != null && q9dVar.photo_big != null) {
                                                    PhotoViewer.q0().U1(null, u92Var3, null);
                                                    q9d q9dVar2 = b222.photo;
                                                    int i102 = q9dVar2.dc_id;
                                                    if (i102 != 0) {
                                                        q9dVar2.photo_big.dc_id = i102;
                                                    }
                                                    PhotoViewer.q0().n1(null, b222.photo.photo_big, null, null, null, null, null, 0, q92Var, null, 0L, 0L, 0L, true, null, null);
                                                    break;
                                                }
                                            }
                                        }
                                        break;
                                    case 3:
                                        Bundle bundle2 = new Bundle();
                                        bundle2.putLong("chat_id", u92Var3.A0);
                                        bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                        ig2 ig2Var = new ig2(bundle2);
                                        ig2Var.J0(u92Var3.C0);
                                        u92Var3.presentFragment(ig2Var);
                                        break;
                                    case 4:
                                        Bundle bundle3 = new Bundle();
                                        bundle3.putLong("chat_id", u92Var3.A0);
                                        bundle3.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                        ig2 ig2Var2 = new ig2(bundle3);
                                        ig2Var2.J0(u92Var3.C0);
                                        u92Var3.presentFragment(ig2Var2);
                                        break;
                                    case 5:
                                        u92Var3.presentFragment(new wv0(u92Var3.A0));
                                        break;
                                    case 6:
                                        u92Var3.presentFragment(new mh1(-u92Var3.A0));
                                        break;
                                    case 7:
                                        u92Var3.presentFragment(new vg1(u92Var3.B0));
                                        break;
                                    case 8:
                                        u92Var3.presentFragment(t4b.l0(false, u92Var3.B0));
                                        break;
                                    case 9:
                                        Bundle bundle4 = new Bundle();
                                        bundle4.putLong("bot_id", u92Var3.G0);
                                        u92Var3.presentFragment(new yf1(bundle4));
                                        break;
                                    case 10:
                                        u92Var3.presentFragment(new fc(u92Var3.G0));
                                        break;
                                    case 11:
                                        j4h.u(view.getContext(), "https://t.me/BotFather?start=" + u92.l0(u92Var3.H0) + "-intro");
                                        break;
                                    case 12:
                                        j4h.u(view.getContext(), "https://t.me/BotFather?start=" + u92.l0(u92Var3.H0) + "-commands");
                                        break;
                                    case 13:
                                        u92Var3.u0();
                                        break;
                                    case 14:
                                        j4h.u(view.getContext(), "https://t.me/BotFather?start=" + u92.l0(u92Var3.H0));
                                        break;
                                    case 15:
                                        u92Var3.p0();
                                        break;
                                    case 16:
                                        u92 u92Var4 = this.b;
                                        sk.r(u92Var4, false, u92Var4.B0, null, false, true, true, false, new m92(u92Var4, (byte) 5));
                                        break;
                                    case 17:
                                        if (pm.L1(u92Var3)) {
                                            vg6 vg6Var = new vg6(4);
                                            vg6Var.p0 = -u92Var3.A0;
                                            lqb lqbVar6 = u92Var3.C0;
                                            if (lqbVar6 != null) {
                                                xpb xpbVar = lqbVar6.location;
                                                if (xpbVar instanceof ypb) {
                                                    vg6Var.L0 = (ypb) xpbVar;
                                                }
                                            }
                                            vg6Var.P0 = new m92(u92Var3, (byte) 7);
                                            u92Var3.presentFragment(vg6Var);
                                            break;
                                        }
                                        break;
                                    case 18:
                                        long j42 = u92Var3.A0;
                                        rre rreVar72 = u92Var3.L;
                                        ga2 ga2Var = new ga2(j42, rreVar72 != null && rreVar72.getVisibility() == 0);
                                        lqb lqbVar7 = u92Var3.C0;
                                        ga2Var.c0 = lqbVar7;
                                        if (lqbVar7 != null) {
                                            kxb kxbVar = lqbVar7.exported_invite;
                                            if (kxbVar != null) {
                                                ga2Var.p0 = kxbVar;
                                            } else {
                                                ga2Var.k0(false);
                                            }
                                        }
                                        u92Var3.presentFragment(ga2Var);
                                        break;
                                    case 19:
                                        ga2 ga2Var2 = new ga2(u92Var3.A0, false);
                                        ga2Var2.u0 = true;
                                        u92Var3.presentFragment(ga2Var2);
                                        break;
                                    case 20:
                                        long j5 = u92Var3.A0;
                                        wa2 wa2Var = new wa2(null);
                                        wa2Var.w = new ArrayList();
                                        wa2Var.S = false;
                                        wa2Var.T = false;
                                        wa2Var.I = j5;
                                        iqb O02 = wa2Var.getMessagesController().O0(Long.valueOf(j5));
                                        wa2Var.f = O02;
                                        wa2Var.s = gd2.T(O02) && !wa2Var.f.megagroup;
                                        wa2Var.h = u92Var3.C0;
                                        u92Var3.presentFragment(wa2Var);
                                        break;
                                    case 21:
                                        qo8 qo8Var = new qo8(u92Var3.A0);
                                        qo8Var.s = new m92(u92Var3, b42);
                                        u92Var3.presentFragment(qo8Var);
                                        break;
                                    case 22:
                                        u92Var3.m0();
                                        break;
                                    case 23:
                                        zf5 zf5Var = new zf5(-u92Var3.B0.id);
                                        zf5Var.c = u92Var3.Q0;
                                        zf5Var.p0 = u92Var3;
                                        u92Var3.presentFragment(zf5Var);
                                        break;
                                    case 24:
                                        Bundle bundle5 = new Bundle();
                                        bundle5.putLong("chat_id", u92Var3.A0);
                                        bundle5.putInt(TeXSymbolParser.TYPE_ATTR, (!(u92Var3.N0 || u92Var3.B0.gigagroup) || gd2.Y(u92Var3.B0)) ? 3 : 0);
                                        ig2 ig2Var3 = new ig2(bundle5);
                                        ig2Var3.J0(u92Var3.C0);
                                        u92Var3.presentFragment(ig2Var3);
                                        break;
                                    default:
                                        zn6 zn6Var = new zn6(u92Var3.A0, 0, 0L);
                                        lqb lqbVar8 = u92Var3.C0;
                                        zn6Var.t0(lqbVar8, lqbVar8.exported_invite);
                                        u92Var3.presentFragment(zn6Var);
                                        break;
                                }
                            }
                        });
                    }
                    u92Var.W.addView(u92Var.T, g2i.o(i2, -2));
                    rreVar = u92Var.j0;
                    if (rreVar != null) {
                        u92Var.W.addView(rreVar, g2i.o(i2, -2));
                    }
                    if (!u92Var.N0 && !u92Var.B0.gigagroup) {
                        u92Var.W.addView(u92Var.c0, g2i.o(i2, -2));
                    }
                    if (!u92Var.N0) {
                        u92Var.W.addView(u92Var.a0, g2i.o(i2, -2));
                    }
                    u92Var.W.addView(u92Var.b0, g2i.o(i2, -2));
                    u92Var.W.addView(u92Var.Y, g2i.o(i2, -2));
                    rreVar2 = u92Var.Z;
                    if (rreVar2 != null && (lqbVar2 = u92Var.C0) != null && lqbVar2.requests_pending > 0) {
                        u92Var.W.addView(rreVar2, g2i.o(i2, -2));
                    }
                    if (u92Var.N0) {
                        u92Var.W.addView(u92Var.a0, g2i.o(i2, -2));
                    }
                    if (!u92Var.N0 || u92Var.B0.gigagroup) {
                        i6 = -2;
                        u92Var.W.addView(u92Var.c0, g2i.o(i2, -2));
                    } else {
                        i6 = -2;
                    }
                    rreVar3 = u92Var.f0;
                    if (rreVar3 != null) {
                        u92Var.W.addView(rreVar3, g2i.o(i2, i6));
                    }
                    rreVar4 = u92Var.d0;
                    if (rreVar4 != null) {
                        u92Var.W.addView(rreVar4, g2i.o(i2, i6));
                    }
                    rreVar5 = u92Var.e0;
                    if (rreVar5 != null) {
                        u92Var.W.addView(rreVar5, g2i.o(i2, i6));
                    }
                    if (u92Var.e0 != null && u92Var.getMessagesController().r4.U2.f() && gd2.V(u92Var.B0)) {
                        u92Var.e0.setVisibility(0);
                    }
                    rreVar6 = u92Var.d0;
                    if (rreVar6 != null) {
                        rre rreVar26 = u92Var.e0;
                        rreVar6.setNeedDivider(rreVar26 != null && rreVar26.getVisibility() == 0);
                    }
                }
            }
            i5 = 0;
            rreVar16.setVisibility(i5);
            final byte b132 = 24;
            u92Var.c0.setOnClickListener(new View.OnClickListener(u92Var) { // from class: g92
                public final /* synthetic */ u92 b;

                {
                    this.b = u92Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b32 = b132;
                    tq5 tq5Var = null;
                    byte b42 = 4;
                    u92 u92Var3 = this.b;
                    switch (b32) {
                        case 0:
                            if (!gd2.V(u92Var3.B0)) {
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", u92Var3.A0);
                                qd2 qd2Var = new qd2(bundle);
                                lqb lqbVar42 = u92Var3.C0;
                                qd2Var.b = lqbVar42;
                                if (lqbVar42 != null) {
                                    if (qd2Var.a == null) {
                                        qd2Var.a = qd2Var.getMessagesController().O0(Long.valueOf(qd2Var.c));
                                    }
                                    qd2Var.d = new ArrayList();
                                    zsb zsbVar = lqbVar42.available_reactions;
                                    if (zsbVar instanceof atb) {
                                        qd2Var.w = (byte) 0;
                                    } else if (zsbVar instanceof btb) {
                                        qd2Var.w = (byte) 2;
                                    } else if (zsbVar instanceof ctb) {
                                        ctb ctbVar = (ctb) zsbVar;
                                        while (r9 < ctbVar.reactions.size()) {
                                            if (ctbVar.reactions.get(r9) instanceof vqc) {
                                                qd2Var.d.add(((vqc) ctbVar.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        qd2Var.w = (byte) 1;
                                    }
                                }
                                u92Var3.presentFragment(qd2Var);
                                break;
                            } else {
                                u92Var3.presentFragment(new f92(u92Var3.A0, u92Var3.C0));
                                break;
                            }
                        case 1:
                            Bundle h = dd8.h(9, "chatMode");
                            h.putLong("chat_id", u92Var3.A0);
                            h.putLong("welcome_messages_chat_id", u92Var3.A0);
                            u92Var3.presentFragment(new wu1(h));
                            break;
                        case 2:
                            q92 q92Var = u92Var3.V0;
                            long j32 = u92Var3.G0;
                            if (!u92Var3.s.g()) {
                                s8d b222 = j32 == 0 ? null : u92Var3.getMessagesController().b2(Long.valueOf(j32));
                                if (b222 == null) {
                                    iqb O0 = u92Var3.getMessagesController().O0(Long.valueOf(u92Var3.A0));
                                    wsb wsbVar = O0.photo;
                                    if (wsbVar != null && wsbVar.photo_big != null) {
                                        PhotoViewer.q0().U1(null, u92Var3, null);
                                        wsb wsbVar2 = O0.photo;
                                        int i92 = wsbVar2.dc_id;
                                        if (i92 != 0) {
                                            wsbVar2.photo_big.dc_id = i92;
                                        }
                                        lqb lqbVar5 = u92Var3.C0;
                                        if (lqbVar5 != null) {
                                            TLRPC.Photo photo = lqbVar5.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                tq5Var = tq5.h(u92Var3.C0.chat_photo.video_sizes.get(0), u92Var3.C0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.q0().n1(null, O0.photo.photo_big, null, tq5Var, null, null, null, 0, q92Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    q9d q9dVar = b222.photo;
                                    if (q9dVar != null && q9dVar.photo_big != null) {
                                        PhotoViewer.q0().U1(null, u92Var3, null);
                                        q9d q9dVar2 = b222.photo;
                                        int i102 = q9dVar2.dc_id;
                                        if (i102 != 0) {
                                            q9dVar2.photo_big.dc_id = i102;
                                        }
                                        PhotoViewer.q0().n1(null, b222.photo.photo_big, null, null, null, null, null, 0, q92Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 3:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", u92Var3.A0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            ig2 ig2Var = new ig2(bundle2);
                            ig2Var.J0(u92Var3.C0);
                            u92Var3.presentFragment(ig2Var);
                            break;
                        case 4:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("chat_id", u92Var3.A0);
                            bundle3.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            ig2 ig2Var2 = new ig2(bundle3);
                            ig2Var2.J0(u92Var3.C0);
                            u92Var3.presentFragment(ig2Var2);
                            break;
                        case 5:
                            u92Var3.presentFragment(new wv0(u92Var3.A0));
                            break;
                        case 6:
                            u92Var3.presentFragment(new mh1(-u92Var3.A0));
                            break;
                        case 7:
                            u92Var3.presentFragment(new vg1(u92Var3.B0));
                            break;
                        case 8:
                            u92Var3.presentFragment(t4b.l0(false, u92Var3.B0));
                            break;
                        case 9:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("bot_id", u92Var3.G0);
                            u92Var3.presentFragment(new yf1(bundle4));
                            break;
                        case 10:
                            u92Var3.presentFragment(new fc(u92Var3.G0));
                            break;
                        case 11:
                            j4h.u(view.getContext(), "https://t.me/BotFather?start=" + u92.l0(u92Var3.H0) + "-intro");
                            break;
                        case 12:
                            j4h.u(view.getContext(), "https://t.me/BotFather?start=" + u92.l0(u92Var3.H0) + "-commands");
                            break;
                        case 13:
                            u92Var3.u0();
                            break;
                        case 14:
                            j4h.u(view.getContext(), "https://t.me/BotFather?start=" + u92.l0(u92Var3.H0));
                            break;
                        case 15:
                            u92Var3.p0();
                            break;
                        case 16:
                            u92 u92Var4 = this.b;
                            sk.r(u92Var4, false, u92Var4.B0, null, false, true, true, false, new m92(u92Var4, (byte) 5));
                            break;
                        case 17:
                            if (pm.L1(u92Var3)) {
                                vg6 vg6Var = new vg6(4);
                                vg6Var.p0 = -u92Var3.A0;
                                lqb lqbVar6 = u92Var3.C0;
                                if (lqbVar6 != null) {
                                    xpb xpbVar = lqbVar6.location;
                                    if (xpbVar instanceof ypb) {
                                        vg6Var.L0 = (ypb) xpbVar;
                                    }
                                }
                                vg6Var.P0 = new m92(u92Var3, (byte) 7);
                                u92Var3.presentFragment(vg6Var);
                                break;
                            }
                            break;
                        case 18:
                            long j42 = u92Var3.A0;
                            rre rreVar72 = u92Var3.L;
                            ga2 ga2Var = new ga2(j42, rreVar72 != null && rreVar72.getVisibility() == 0);
                            lqb lqbVar7 = u92Var3.C0;
                            ga2Var.c0 = lqbVar7;
                            if (lqbVar7 != null) {
                                kxb kxbVar = lqbVar7.exported_invite;
                                if (kxbVar != null) {
                                    ga2Var.p0 = kxbVar;
                                } else {
                                    ga2Var.k0(false);
                                }
                            }
                            u92Var3.presentFragment(ga2Var);
                            break;
                        case 19:
                            ga2 ga2Var2 = new ga2(u92Var3.A0, false);
                            ga2Var2.u0 = true;
                            u92Var3.presentFragment(ga2Var2);
                            break;
                        case 20:
                            long j5 = u92Var3.A0;
                            wa2 wa2Var = new wa2(null);
                            wa2Var.w = new ArrayList();
                            wa2Var.S = false;
                            wa2Var.T = false;
                            wa2Var.I = j5;
                            iqb O02 = wa2Var.getMessagesController().O0(Long.valueOf(j5));
                            wa2Var.f = O02;
                            wa2Var.s = gd2.T(O02) && !wa2Var.f.megagroup;
                            wa2Var.h = u92Var3.C0;
                            u92Var3.presentFragment(wa2Var);
                            break;
                        case 21:
                            qo8 qo8Var = new qo8(u92Var3.A0);
                            qo8Var.s = new m92(u92Var3, b42);
                            u92Var3.presentFragment(qo8Var);
                            break;
                        case 22:
                            u92Var3.m0();
                            break;
                        case 23:
                            zf5 zf5Var = new zf5(-u92Var3.B0.id);
                            zf5Var.c = u92Var3.Q0;
                            zf5Var.p0 = u92Var3;
                            u92Var3.presentFragment(zf5Var);
                            break;
                        case 24:
                            Bundle bundle5 = new Bundle();
                            bundle5.putLong("chat_id", u92Var3.A0);
                            bundle5.putInt(TeXSymbolParser.TYPE_ATTR, (!(u92Var3.N0 || u92Var3.B0.gigagroup) || gd2.Y(u92Var3.B0)) ? 3 : 0);
                            ig2 ig2Var3 = new ig2(bundle5);
                            ig2Var3.J0(u92Var3.C0);
                            u92Var3.presentFragment(ig2Var3);
                            break;
                        default:
                            zn6 zn6Var = new zn6(u92Var3.A0, 0, 0L);
                            lqb lqbVar8 = u92Var3.C0;
                            zn6Var.t0(lqbVar8, lqbVar8.exported_invite);
                            u92Var3.presentFragment(zn6Var);
                            break;
                    }
                }
            });
            rre rreVar172 = new rre(context2);
            u92Var.a0 = rreVar172;
            final byte b142 = 0;
            bwe.Q(rreVar172, ave.L0(false), xveVar, bwe.M(i11));
            final byte b152 = 25;
            u92Var.a0.setOnClickListener(new View.OnClickListener(u92Var) { // from class: g92
                public final /* synthetic */ u92 b;

                {
                    this.b = u92Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b32 = b152;
                    tq5 tq5Var = null;
                    byte b42 = 4;
                    u92 u92Var3 = this.b;
                    switch (b32) {
                        case 0:
                            if (!gd2.V(u92Var3.B0)) {
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", u92Var3.A0);
                                qd2 qd2Var = new qd2(bundle);
                                lqb lqbVar42 = u92Var3.C0;
                                qd2Var.b = lqbVar42;
                                if (lqbVar42 != null) {
                                    if (qd2Var.a == null) {
                                        qd2Var.a = qd2Var.getMessagesController().O0(Long.valueOf(qd2Var.c));
                                    }
                                    qd2Var.d = new ArrayList();
                                    zsb zsbVar = lqbVar42.available_reactions;
                                    if (zsbVar instanceof atb) {
                                        qd2Var.w = (byte) 0;
                                    } else if (zsbVar instanceof btb) {
                                        qd2Var.w = (byte) 2;
                                    } else if (zsbVar instanceof ctb) {
                                        ctb ctbVar = (ctb) zsbVar;
                                        while (r9 < ctbVar.reactions.size()) {
                                            if (ctbVar.reactions.get(r9) instanceof vqc) {
                                                qd2Var.d.add(((vqc) ctbVar.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        qd2Var.w = (byte) 1;
                                    }
                                }
                                u92Var3.presentFragment(qd2Var);
                                break;
                            } else {
                                u92Var3.presentFragment(new f92(u92Var3.A0, u92Var3.C0));
                                break;
                            }
                        case 1:
                            Bundle h = dd8.h(9, "chatMode");
                            h.putLong("chat_id", u92Var3.A0);
                            h.putLong("welcome_messages_chat_id", u92Var3.A0);
                            u92Var3.presentFragment(new wu1(h));
                            break;
                        case 2:
                            q92 q92Var = u92Var3.V0;
                            long j32 = u92Var3.G0;
                            if (!u92Var3.s.g()) {
                                s8d b222 = j32 == 0 ? null : u92Var3.getMessagesController().b2(Long.valueOf(j32));
                                if (b222 == null) {
                                    iqb O0 = u92Var3.getMessagesController().O0(Long.valueOf(u92Var3.A0));
                                    wsb wsbVar = O0.photo;
                                    if (wsbVar != null && wsbVar.photo_big != null) {
                                        PhotoViewer.q0().U1(null, u92Var3, null);
                                        wsb wsbVar2 = O0.photo;
                                        int i92 = wsbVar2.dc_id;
                                        if (i92 != 0) {
                                            wsbVar2.photo_big.dc_id = i92;
                                        }
                                        lqb lqbVar5 = u92Var3.C0;
                                        if (lqbVar5 != null) {
                                            TLRPC.Photo photo = lqbVar5.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                tq5Var = tq5.h(u92Var3.C0.chat_photo.video_sizes.get(0), u92Var3.C0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.q0().n1(null, O0.photo.photo_big, null, tq5Var, null, null, null, 0, q92Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    q9d q9dVar = b222.photo;
                                    if (q9dVar != null && q9dVar.photo_big != null) {
                                        PhotoViewer.q0().U1(null, u92Var3, null);
                                        q9d q9dVar2 = b222.photo;
                                        int i102 = q9dVar2.dc_id;
                                        if (i102 != 0) {
                                            q9dVar2.photo_big.dc_id = i102;
                                        }
                                        PhotoViewer.q0().n1(null, b222.photo.photo_big, null, null, null, null, null, 0, q92Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 3:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", u92Var3.A0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            ig2 ig2Var = new ig2(bundle2);
                            ig2Var.J0(u92Var3.C0);
                            u92Var3.presentFragment(ig2Var);
                            break;
                        case 4:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("chat_id", u92Var3.A0);
                            bundle3.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            ig2 ig2Var2 = new ig2(bundle3);
                            ig2Var2.J0(u92Var3.C0);
                            u92Var3.presentFragment(ig2Var2);
                            break;
                        case 5:
                            u92Var3.presentFragment(new wv0(u92Var3.A0));
                            break;
                        case 6:
                            u92Var3.presentFragment(new mh1(-u92Var3.A0));
                            break;
                        case 7:
                            u92Var3.presentFragment(new vg1(u92Var3.B0));
                            break;
                        case 8:
                            u92Var3.presentFragment(t4b.l0(false, u92Var3.B0));
                            break;
                        case 9:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("bot_id", u92Var3.G0);
                            u92Var3.presentFragment(new yf1(bundle4));
                            break;
                        case 10:
                            u92Var3.presentFragment(new fc(u92Var3.G0));
                            break;
                        case 11:
                            j4h.u(view.getContext(), "https://t.me/BotFather?start=" + u92.l0(u92Var3.H0) + "-intro");
                            break;
                        case 12:
                            j4h.u(view.getContext(), "https://t.me/BotFather?start=" + u92.l0(u92Var3.H0) + "-commands");
                            break;
                        case 13:
                            u92Var3.u0();
                            break;
                        case 14:
                            j4h.u(view.getContext(), "https://t.me/BotFather?start=" + u92.l0(u92Var3.H0));
                            break;
                        case 15:
                            u92Var3.p0();
                            break;
                        case 16:
                            u92 u92Var4 = this.b;
                            sk.r(u92Var4, false, u92Var4.B0, null, false, true, true, false, new m92(u92Var4, (byte) 5));
                            break;
                        case 17:
                            if (pm.L1(u92Var3)) {
                                vg6 vg6Var = new vg6(4);
                                vg6Var.p0 = -u92Var3.A0;
                                lqb lqbVar6 = u92Var3.C0;
                                if (lqbVar6 != null) {
                                    xpb xpbVar = lqbVar6.location;
                                    if (xpbVar instanceof ypb) {
                                        vg6Var.L0 = (ypb) xpbVar;
                                    }
                                }
                                vg6Var.P0 = new m92(u92Var3, (byte) 7);
                                u92Var3.presentFragment(vg6Var);
                                break;
                            }
                            break;
                        case 18:
                            long j42 = u92Var3.A0;
                            rre rreVar72 = u92Var3.L;
                            ga2 ga2Var = new ga2(j42, rreVar72 != null && rreVar72.getVisibility() == 0);
                            lqb lqbVar7 = u92Var3.C0;
                            ga2Var.c0 = lqbVar7;
                            if (lqbVar7 != null) {
                                kxb kxbVar = lqbVar7.exported_invite;
                                if (kxbVar != null) {
                                    ga2Var.p0 = kxbVar;
                                } else {
                                    ga2Var.k0(false);
                                }
                            }
                            u92Var3.presentFragment(ga2Var);
                            break;
                        case 19:
                            ga2 ga2Var2 = new ga2(u92Var3.A0, false);
                            ga2Var2.u0 = true;
                            u92Var3.presentFragment(ga2Var2);
                            break;
                        case 20:
                            long j5 = u92Var3.A0;
                            wa2 wa2Var = new wa2(null);
                            wa2Var.w = new ArrayList();
                            wa2Var.S = false;
                            wa2Var.T = false;
                            wa2Var.I = j5;
                            iqb O02 = wa2Var.getMessagesController().O0(Long.valueOf(j5));
                            wa2Var.f = O02;
                            wa2Var.s = gd2.T(O02) && !wa2Var.f.megagroup;
                            wa2Var.h = u92Var3.C0;
                            u92Var3.presentFragment(wa2Var);
                            break;
                        case 21:
                            qo8 qo8Var = new qo8(u92Var3.A0);
                            qo8Var.s = new m92(u92Var3, b42);
                            u92Var3.presentFragment(qo8Var);
                            break;
                        case 22:
                            u92Var3.m0();
                            break;
                        case 23:
                            zf5 zf5Var = new zf5(-u92Var3.B0.id);
                            zf5Var.c = u92Var3.Q0;
                            zf5Var.p0 = u92Var3;
                            u92Var3.presentFragment(zf5Var);
                            break;
                        case 24:
                            Bundle bundle5 = new Bundle();
                            bundle5.putLong("chat_id", u92Var3.A0);
                            bundle5.putInt(TeXSymbolParser.TYPE_ATTR, (!(u92Var3.N0 || u92Var3.B0.gigagroup) || gd2.Y(u92Var3.B0)) ? 3 : 0);
                            ig2 ig2Var3 = new ig2(bundle5);
                            ig2Var3.J0(u92Var3.C0);
                            u92Var3.presentFragment(ig2Var3);
                            break;
                        default:
                            zn6 zn6Var = new zn6(u92Var3.A0, 0, 0L);
                            lqb lqbVar8 = u92Var3.C0;
                            zn6Var.t0(lqbVar8, lqbVar8.exported_invite);
                            u92Var3.presentFragment(zn6Var);
                            break;
                    }
                }
            });
            rre rreVar182 = new rre(context2);
            u92Var.T = rreVar182;
            bwe.Q(rreVar182, ave.L0(false), xveVar, bwe.M(i11));
            u92Var.T.setOnClickListener(new View.OnClickListener(u92Var) { // from class: g92
                public final /* synthetic */ u92 b;

                {
                    this.b = u92Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b32 = b142;
                    tq5 tq5Var = null;
                    byte b42 = 4;
                    u92 u92Var3 = this.b;
                    switch (b32) {
                        case 0:
                            if (!gd2.V(u92Var3.B0)) {
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", u92Var3.A0);
                                qd2 qd2Var = new qd2(bundle);
                                lqb lqbVar42 = u92Var3.C0;
                                qd2Var.b = lqbVar42;
                                if (lqbVar42 != null) {
                                    if (qd2Var.a == null) {
                                        qd2Var.a = qd2Var.getMessagesController().O0(Long.valueOf(qd2Var.c));
                                    }
                                    qd2Var.d = new ArrayList();
                                    zsb zsbVar = lqbVar42.available_reactions;
                                    if (zsbVar instanceof atb) {
                                        qd2Var.w = (byte) 0;
                                    } else if (zsbVar instanceof btb) {
                                        qd2Var.w = (byte) 2;
                                    } else if (zsbVar instanceof ctb) {
                                        ctb ctbVar = (ctb) zsbVar;
                                        while (r9 < ctbVar.reactions.size()) {
                                            if (ctbVar.reactions.get(r9) instanceof vqc) {
                                                qd2Var.d.add(((vqc) ctbVar.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        qd2Var.w = (byte) 1;
                                    }
                                }
                                u92Var3.presentFragment(qd2Var);
                                break;
                            } else {
                                u92Var3.presentFragment(new f92(u92Var3.A0, u92Var3.C0));
                                break;
                            }
                        case 1:
                            Bundle h = dd8.h(9, "chatMode");
                            h.putLong("chat_id", u92Var3.A0);
                            h.putLong("welcome_messages_chat_id", u92Var3.A0);
                            u92Var3.presentFragment(new wu1(h));
                            break;
                        case 2:
                            q92 q92Var = u92Var3.V0;
                            long j32 = u92Var3.G0;
                            if (!u92Var3.s.g()) {
                                s8d b222 = j32 == 0 ? null : u92Var3.getMessagesController().b2(Long.valueOf(j32));
                                if (b222 == null) {
                                    iqb O0 = u92Var3.getMessagesController().O0(Long.valueOf(u92Var3.A0));
                                    wsb wsbVar = O0.photo;
                                    if (wsbVar != null && wsbVar.photo_big != null) {
                                        PhotoViewer.q0().U1(null, u92Var3, null);
                                        wsb wsbVar2 = O0.photo;
                                        int i92 = wsbVar2.dc_id;
                                        if (i92 != 0) {
                                            wsbVar2.photo_big.dc_id = i92;
                                        }
                                        lqb lqbVar5 = u92Var3.C0;
                                        if (lqbVar5 != null) {
                                            TLRPC.Photo photo = lqbVar5.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                tq5Var = tq5.h(u92Var3.C0.chat_photo.video_sizes.get(0), u92Var3.C0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.q0().n1(null, O0.photo.photo_big, null, tq5Var, null, null, null, 0, q92Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    q9d q9dVar = b222.photo;
                                    if (q9dVar != null && q9dVar.photo_big != null) {
                                        PhotoViewer.q0().U1(null, u92Var3, null);
                                        q9d q9dVar2 = b222.photo;
                                        int i102 = q9dVar2.dc_id;
                                        if (i102 != 0) {
                                            q9dVar2.photo_big.dc_id = i102;
                                        }
                                        PhotoViewer.q0().n1(null, b222.photo.photo_big, null, null, null, null, null, 0, q92Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 3:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", u92Var3.A0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            ig2 ig2Var = new ig2(bundle2);
                            ig2Var.J0(u92Var3.C0);
                            u92Var3.presentFragment(ig2Var);
                            break;
                        case 4:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("chat_id", u92Var3.A0);
                            bundle3.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            ig2 ig2Var2 = new ig2(bundle3);
                            ig2Var2.J0(u92Var3.C0);
                            u92Var3.presentFragment(ig2Var2);
                            break;
                        case 5:
                            u92Var3.presentFragment(new wv0(u92Var3.A0));
                            break;
                        case 6:
                            u92Var3.presentFragment(new mh1(-u92Var3.A0));
                            break;
                        case 7:
                            u92Var3.presentFragment(new vg1(u92Var3.B0));
                            break;
                        case 8:
                            u92Var3.presentFragment(t4b.l0(false, u92Var3.B0));
                            break;
                        case 9:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("bot_id", u92Var3.G0);
                            u92Var3.presentFragment(new yf1(bundle4));
                            break;
                        case 10:
                            u92Var3.presentFragment(new fc(u92Var3.G0));
                            break;
                        case 11:
                            j4h.u(view.getContext(), "https://t.me/BotFather?start=" + u92.l0(u92Var3.H0) + "-intro");
                            break;
                        case 12:
                            j4h.u(view.getContext(), "https://t.me/BotFather?start=" + u92.l0(u92Var3.H0) + "-commands");
                            break;
                        case 13:
                            u92Var3.u0();
                            break;
                        case 14:
                            j4h.u(view.getContext(), "https://t.me/BotFather?start=" + u92.l0(u92Var3.H0));
                            break;
                        case 15:
                            u92Var3.p0();
                            break;
                        case 16:
                            u92 u92Var4 = this.b;
                            sk.r(u92Var4, false, u92Var4.B0, null, false, true, true, false, new m92(u92Var4, (byte) 5));
                            break;
                        case 17:
                            if (pm.L1(u92Var3)) {
                                vg6 vg6Var = new vg6(4);
                                vg6Var.p0 = -u92Var3.A0;
                                lqb lqbVar6 = u92Var3.C0;
                                if (lqbVar6 != null) {
                                    xpb xpbVar = lqbVar6.location;
                                    if (xpbVar instanceof ypb) {
                                        vg6Var.L0 = (ypb) xpbVar;
                                    }
                                }
                                vg6Var.P0 = new m92(u92Var3, (byte) 7);
                                u92Var3.presentFragment(vg6Var);
                                break;
                            }
                            break;
                        case 18:
                            long j42 = u92Var3.A0;
                            rre rreVar72 = u92Var3.L;
                            ga2 ga2Var = new ga2(j42, rreVar72 != null && rreVar72.getVisibility() == 0);
                            lqb lqbVar7 = u92Var3.C0;
                            ga2Var.c0 = lqbVar7;
                            if (lqbVar7 != null) {
                                kxb kxbVar = lqbVar7.exported_invite;
                                if (kxbVar != null) {
                                    ga2Var.p0 = kxbVar;
                                } else {
                                    ga2Var.k0(false);
                                }
                            }
                            u92Var3.presentFragment(ga2Var);
                            break;
                        case 19:
                            ga2 ga2Var2 = new ga2(u92Var3.A0, false);
                            ga2Var2.u0 = true;
                            u92Var3.presentFragment(ga2Var2);
                            break;
                        case 20:
                            long j5 = u92Var3.A0;
                            wa2 wa2Var = new wa2(null);
                            wa2Var.w = new ArrayList();
                            wa2Var.S = false;
                            wa2Var.T = false;
                            wa2Var.I = j5;
                            iqb O02 = wa2Var.getMessagesController().O0(Long.valueOf(j5));
                            wa2Var.f = O02;
                            wa2Var.s = gd2.T(O02) && !wa2Var.f.megagroup;
                            wa2Var.h = u92Var3.C0;
                            u92Var3.presentFragment(wa2Var);
                            break;
                        case 21:
                            qo8 qo8Var = new qo8(u92Var3.A0);
                            qo8Var.s = new m92(u92Var3, b42);
                            u92Var3.presentFragment(qo8Var);
                            break;
                        case 22:
                            u92Var3.m0();
                            break;
                        case 23:
                            zf5 zf5Var = new zf5(-u92Var3.B0.id);
                            zf5Var.c = u92Var3.Q0;
                            zf5Var.p0 = u92Var3;
                            u92Var3.presentFragment(zf5Var);
                            break;
                        case 24:
                            Bundle bundle5 = new Bundle();
                            bundle5.putLong("chat_id", u92Var3.A0);
                            bundle5.putInt(TeXSymbolParser.TYPE_ATTR, (!(u92Var3.N0 || u92Var3.B0.gigagroup) || gd2.Y(u92Var3.B0)) ? 3 : 0);
                            ig2 ig2Var3 = new ig2(bundle5);
                            ig2Var3.J0(u92Var3.C0);
                            u92Var3.presentFragment(ig2Var3);
                            break;
                        default:
                            zn6 zn6Var = new zn6(u92Var3.A0, 0, 0L);
                            lqb lqbVar8 = u92Var3.C0;
                            zn6Var.t0(lqbVar8, lqbVar8.exported_invite);
                            u92Var3.presentFragment(zn6Var);
                            break;
                    }
                }
            });
            if (gd2.y(28, u92Var.B0)) {
            }
            rre rreVar202 = new rre(context2);
            u92Var.b0 = rreVar202;
            bwe.Q(rreVar202, ave.L0(false), xveVar, bwe.M(i11));
            final byte b172 = 3;
            u92Var.b0.setOnClickListener(new View.OnClickListener(u92Var) { // from class: g92
                public final /* synthetic */ u92 b;

                {
                    this.b = u92Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b32 = b172;
                    tq5 tq5Var = null;
                    byte b42 = 4;
                    u92 u92Var3 = this.b;
                    switch (b32) {
                        case 0:
                            if (!gd2.V(u92Var3.B0)) {
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", u92Var3.A0);
                                qd2 qd2Var = new qd2(bundle);
                                lqb lqbVar42 = u92Var3.C0;
                                qd2Var.b = lqbVar42;
                                if (lqbVar42 != null) {
                                    if (qd2Var.a == null) {
                                        qd2Var.a = qd2Var.getMessagesController().O0(Long.valueOf(qd2Var.c));
                                    }
                                    qd2Var.d = new ArrayList();
                                    zsb zsbVar = lqbVar42.available_reactions;
                                    if (zsbVar instanceof atb) {
                                        qd2Var.w = (byte) 0;
                                    } else if (zsbVar instanceof btb) {
                                        qd2Var.w = (byte) 2;
                                    } else if (zsbVar instanceof ctb) {
                                        ctb ctbVar = (ctb) zsbVar;
                                        while (r9 < ctbVar.reactions.size()) {
                                            if (ctbVar.reactions.get(r9) instanceof vqc) {
                                                qd2Var.d.add(((vqc) ctbVar.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        qd2Var.w = (byte) 1;
                                    }
                                }
                                u92Var3.presentFragment(qd2Var);
                                break;
                            } else {
                                u92Var3.presentFragment(new f92(u92Var3.A0, u92Var3.C0));
                                break;
                            }
                        case 1:
                            Bundle h = dd8.h(9, "chatMode");
                            h.putLong("chat_id", u92Var3.A0);
                            h.putLong("welcome_messages_chat_id", u92Var3.A0);
                            u92Var3.presentFragment(new wu1(h));
                            break;
                        case 2:
                            q92 q92Var = u92Var3.V0;
                            long j32 = u92Var3.G0;
                            if (!u92Var3.s.g()) {
                                s8d b222 = j32 == 0 ? null : u92Var3.getMessagesController().b2(Long.valueOf(j32));
                                if (b222 == null) {
                                    iqb O0 = u92Var3.getMessagesController().O0(Long.valueOf(u92Var3.A0));
                                    wsb wsbVar = O0.photo;
                                    if (wsbVar != null && wsbVar.photo_big != null) {
                                        PhotoViewer.q0().U1(null, u92Var3, null);
                                        wsb wsbVar2 = O0.photo;
                                        int i92 = wsbVar2.dc_id;
                                        if (i92 != 0) {
                                            wsbVar2.photo_big.dc_id = i92;
                                        }
                                        lqb lqbVar5 = u92Var3.C0;
                                        if (lqbVar5 != null) {
                                            TLRPC.Photo photo = lqbVar5.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                tq5Var = tq5.h(u92Var3.C0.chat_photo.video_sizes.get(0), u92Var3.C0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.q0().n1(null, O0.photo.photo_big, null, tq5Var, null, null, null, 0, q92Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    q9d q9dVar = b222.photo;
                                    if (q9dVar != null && q9dVar.photo_big != null) {
                                        PhotoViewer.q0().U1(null, u92Var3, null);
                                        q9d q9dVar2 = b222.photo;
                                        int i102 = q9dVar2.dc_id;
                                        if (i102 != 0) {
                                            q9dVar2.photo_big.dc_id = i102;
                                        }
                                        PhotoViewer.q0().n1(null, b222.photo.photo_big, null, null, null, null, null, 0, q92Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 3:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", u92Var3.A0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            ig2 ig2Var = new ig2(bundle2);
                            ig2Var.J0(u92Var3.C0);
                            u92Var3.presentFragment(ig2Var);
                            break;
                        case 4:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("chat_id", u92Var3.A0);
                            bundle3.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            ig2 ig2Var2 = new ig2(bundle3);
                            ig2Var2.J0(u92Var3.C0);
                            u92Var3.presentFragment(ig2Var2);
                            break;
                        case 5:
                            u92Var3.presentFragment(new wv0(u92Var3.A0));
                            break;
                        case 6:
                            u92Var3.presentFragment(new mh1(-u92Var3.A0));
                            break;
                        case 7:
                            u92Var3.presentFragment(new vg1(u92Var3.B0));
                            break;
                        case 8:
                            u92Var3.presentFragment(t4b.l0(false, u92Var3.B0));
                            break;
                        case 9:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("bot_id", u92Var3.G0);
                            u92Var3.presentFragment(new yf1(bundle4));
                            break;
                        case 10:
                            u92Var3.presentFragment(new fc(u92Var3.G0));
                            break;
                        case 11:
                            j4h.u(view.getContext(), "https://t.me/BotFather?start=" + u92.l0(u92Var3.H0) + "-intro");
                            break;
                        case 12:
                            j4h.u(view.getContext(), "https://t.me/BotFather?start=" + u92.l0(u92Var3.H0) + "-commands");
                            break;
                        case 13:
                            u92Var3.u0();
                            break;
                        case 14:
                            j4h.u(view.getContext(), "https://t.me/BotFather?start=" + u92.l0(u92Var3.H0));
                            break;
                        case 15:
                            u92Var3.p0();
                            break;
                        case 16:
                            u92 u92Var4 = this.b;
                            sk.r(u92Var4, false, u92Var4.B0, null, false, true, true, false, new m92(u92Var4, (byte) 5));
                            break;
                        case 17:
                            if (pm.L1(u92Var3)) {
                                vg6 vg6Var = new vg6(4);
                                vg6Var.p0 = -u92Var3.A0;
                                lqb lqbVar6 = u92Var3.C0;
                                if (lqbVar6 != null) {
                                    xpb xpbVar = lqbVar6.location;
                                    if (xpbVar instanceof ypb) {
                                        vg6Var.L0 = (ypb) xpbVar;
                                    }
                                }
                                vg6Var.P0 = new m92(u92Var3, (byte) 7);
                                u92Var3.presentFragment(vg6Var);
                                break;
                            }
                            break;
                        case 18:
                            long j42 = u92Var3.A0;
                            rre rreVar72 = u92Var3.L;
                            ga2 ga2Var = new ga2(j42, rreVar72 != null && rreVar72.getVisibility() == 0);
                            lqb lqbVar7 = u92Var3.C0;
                            ga2Var.c0 = lqbVar7;
                            if (lqbVar7 != null) {
                                kxb kxbVar = lqbVar7.exported_invite;
                                if (kxbVar != null) {
                                    ga2Var.p0 = kxbVar;
                                } else {
                                    ga2Var.k0(false);
                                }
                            }
                            u92Var3.presentFragment(ga2Var);
                            break;
                        case 19:
                            ga2 ga2Var2 = new ga2(u92Var3.A0, false);
                            ga2Var2.u0 = true;
                            u92Var3.presentFragment(ga2Var2);
                            break;
                        case 20:
                            long j5 = u92Var3.A0;
                            wa2 wa2Var = new wa2(null);
                            wa2Var.w = new ArrayList();
                            wa2Var.S = false;
                            wa2Var.T = false;
                            wa2Var.I = j5;
                            iqb O02 = wa2Var.getMessagesController().O0(Long.valueOf(j5));
                            wa2Var.f = O02;
                            wa2Var.s = gd2.T(O02) && !wa2Var.f.megagroup;
                            wa2Var.h = u92Var3.C0;
                            u92Var3.presentFragment(wa2Var);
                            break;
                        case 21:
                            qo8 qo8Var = new qo8(u92Var3.A0);
                            qo8Var.s = new m92(u92Var3, b42);
                            u92Var3.presentFragment(qo8Var);
                            break;
                        case 22:
                            u92Var3.m0();
                            break;
                        case 23:
                            zf5 zf5Var = new zf5(-u92Var3.B0.id);
                            zf5Var.c = u92Var3.Q0;
                            zf5Var.p0 = u92Var3;
                            u92Var3.presentFragment(zf5Var);
                            break;
                        case 24:
                            Bundle bundle5 = new Bundle();
                            bundle5.putLong("chat_id", u92Var3.A0);
                            bundle5.putInt(TeXSymbolParser.TYPE_ATTR, (!(u92Var3.N0 || u92Var3.B0.gigagroup) || gd2.Y(u92Var3.B0)) ? 3 : 0);
                            ig2 ig2Var3 = new ig2(bundle5);
                            ig2Var3.J0(u92Var3.C0);
                            u92Var3.presentFragment(ig2Var3);
                            break;
                        default:
                            zn6 zn6Var = new zn6(u92Var3.A0, 0, 0L);
                            lqb lqbVar8 = u92Var3.C0;
                            zn6Var.t0(lqbVar8, lqbVar8.exported_invite);
                            u92Var3.presentFragment(zn6Var);
                            break;
                    }
                }
            });
            rre rreVar212 = new rre(context2);
            u92Var.Y = rreVar212;
            bwe.Q(rreVar212, ave.L0(false), xveVar, bwe.M(i11));
            final byte b182 = 4;
            u92Var.Y.setOnClickListener(new View.OnClickListener(u92Var) { // from class: g92
                public final /* synthetic */ u92 b;

                {
                    this.b = u92Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b32 = b182;
                    tq5 tq5Var = null;
                    byte b42 = 4;
                    u92 u92Var3 = this.b;
                    switch (b32) {
                        case 0:
                            if (!gd2.V(u92Var3.B0)) {
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", u92Var3.A0);
                                qd2 qd2Var = new qd2(bundle);
                                lqb lqbVar42 = u92Var3.C0;
                                qd2Var.b = lqbVar42;
                                if (lqbVar42 != null) {
                                    if (qd2Var.a == null) {
                                        qd2Var.a = qd2Var.getMessagesController().O0(Long.valueOf(qd2Var.c));
                                    }
                                    qd2Var.d = new ArrayList();
                                    zsb zsbVar = lqbVar42.available_reactions;
                                    if (zsbVar instanceof atb) {
                                        qd2Var.w = (byte) 0;
                                    } else if (zsbVar instanceof btb) {
                                        qd2Var.w = (byte) 2;
                                    } else if (zsbVar instanceof ctb) {
                                        ctb ctbVar = (ctb) zsbVar;
                                        while (r9 < ctbVar.reactions.size()) {
                                            if (ctbVar.reactions.get(r9) instanceof vqc) {
                                                qd2Var.d.add(((vqc) ctbVar.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        qd2Var.w = (byte) 1;
                                    }
                                }
                                u92Var3.presentFragment(qd2Var);
                                break;
                            } else {
                                u92Var3.presentFragment(new f92(u92Var3.A0, u92Var3.C0));
                                break;
                            }
                        case 1:
                            Bundle h = dd8.h(9, "chatMode");
                            h.putLong("chat_id", u92Var3.A0);
                            h.putLong("welcome_messages_chat_id", u92Var3.A0);
                            u92Var3.presentFragment(new wu1(h));
                            break;
                        case 2:
                            q92 q92Var = u92Var3.V0;
                            long j32 = u92Var3.G0;
                            if (!u92Var3.s.g()) {
                                s8d b222 = j32 == 0 ? null : u92Var3.getMessagesController().b2(Long.valueOf(j32));
                                if (b222 == null) {
                                    iqb O0 = u92Var3.getMessagesController().O0(Long.valueOf(u92Var3.A0));
                                    wsb wsbVar = O0.photo;
                                    if (wsbVar != null && wsbVar.photo_big != null) {
                                        PhotoViewer.q0().U1(null, u92Var3, null);
                                        wsb wsbVar2 = O0.photo;
                                        int i92 = wsbVar2.dc_id;
                                        if (i92 != 0) {
                                            wsbVar2.photo_big.dc_id = i92;
                                        }
                                        lqb lqbVar5 = u92Var3.C0;
                                        if (lqbVar5 != null) {
                                            TLRPC.Photo photo = lqbVar5.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                tq5Var = tq5.h(u92Var3.C0.chat_photo.video_sizes.get(0), u92Var3.C0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.q0().n1(null, O0.photo.photo_big, null, tq5Var, null, null, null, 0, q92Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    q9d q9dVar = b222.photo;
                                    if (q9dVar != null && q9dVar.photo_big != null) {
                                        PhotoViewer.q0().U1(null, u92Var3, null);
                                        q9d q9dVar2 = b222.photo;
                                        int i102 = q9dVar2.dc_id;
                                        if (i102 != 0) {
                                            q9dVar2.photo_big.dc_id = i102;
                                        }
                                        PhotoViewer.q0().n1(null, b222.photo.photo_big, null, null, null, null, null, 0, q92Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 3:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", u92Var3.A0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            ig2 ig2Var = new ig2(bundle2);
                            ig2Var.J0(u92Var3.C0);
                            u92Var3.presentFragment(ig2Var);
                            break;
                        case 4:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("chat_id", u92Var3.A0);
                            bundle3.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            ig2 ig2Var2 = new ig2(bundle3);
                            ig2Var2.J0(u92Var3.C0);
                            u92Var3.presentFragment(ig2Var2);
                            break;
                        case 5:
                            u92Var3.presentFragment(new wv0(u92Var3.A0));
                            break;
                        case 6:
                            u92Var3.presentFragment(new mh1(-u92Var3.A0));
                            break;
                        case 7:
                            u92Var3.presentFragment(new vg1(u92Var3.B0));
                            break;
                        case 8:
                            u92Var3.presentFragment(t4b.l0(false, u92Var3.B0));
                            break;
                        case 9:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("bot_id", u92Var3.G0);
                            u92Var3.presentFragment(new yf1(bundle4));
                            break;
                        case 10:
                            u92Var3.presentFragment(new fc(u92Var3.G0));
                            break;
                        case 11:
                            j4h.u(view.getContext(), "https://t.me/BotFather?start=" + u92.l0(u92Var3.H0) + "-intro");
                            break;
                        case 12:
                            j4h.u(view.getContext(), "https://t.me/BotFather?start=" + u92.l0(u92Var3.H0) + "-commands");
                            break;
                        case 13:
                            u92Var3.u0();
                            break;
                        case 14:
                            j4h.u(view.getContext(), "https://t.me/BotFather?start=" + u92.l0(u92Var3.H0));
                            break;
                        case 15:
                            u92Var3.p0();
                            break;
                        case 16:
                            u92 u92Var4 = this.b;
                            sk.r(u92Var4, false, u92Var4.B0, null, false, true, true, false, new m92(u92Var4, (byte) 5));
                            break;
                        case 17:
                            if (pm.L1(u92Var3)) {
                                vg6 vg6Var = new vg6(4);
                                vg6Var.p0 = -u92Var3.A0;
                                lqb lqbVar6 = u92Var3.C0;
                                if (lqbVar6 != null) {
                                    xpb xpbVar = lqbVar6.location;
                                    if (xpbVar instanceof ypb) {
                                        vg6Var.L0 = (ypb) xpbVar;
                                    }
                                }
                                vg6Var.P0 = new m92(u92Var3, (byte) 7);
                                u92Var3.presentFragment(vg6Var);
                                break;
                            }
                            break;
                        case 18:
                            long j42 = u92Var3.A0;
                            rre rreVar72 = u92Var3.L;
                            ga2 ga2Var = new ga2(j42, rreVar72 != null && rreVar72.getVisibility() == 0);
                            lqb lqbVar7 = u92Var3.C0;
                            ga2Var.c0 = lqbVar7;
                            if (lqbVar7 != null) {
                                kxb kxbVar = lqbVar7.exported_invite;
                                if (kxbVar != null) {
                                    ga2Var.p0 = kxbVar;
                                } else {
                                    ga2Var.k0(false);
                                }
                            }
                            u92Var3.presentFragment(ga2Var);
                            break;
                        case 19:
                            ga2 ga2Var2 = new ga2(u92Var3.A0, false);
                            ga2Var2.u0 = true;
                            u92Var3.presentFragment(ga2Var2);
                            break;
                        case 20:
                            long j5 = u92Var3.A0;
                            wa2 wa2Var = new wa2(null);
                            wa2Var.w = new ArrayList();
                            wa2Var.S = false;
                            wa2Var.T = false;
                            wa2Var.I = j5;
                            iqb O02 = wa2Var.getMessagesController().O0(Long.valueOf(j5));
                            wa2Var.f = O02;
                            wa2Var.s = gd2.T(O02) && !wa2Var.f.megagroup;
                            wa2Var.h = u92Var3.C0;
                            u92Var3.presentFragment(wa2Var);
                            break;
                        case 21:
                            qo8 qo8Var = new qo8(u92Var3.A0);
                            qo8Var.s = new m92(u92Var3, b42);
                            u92Var3.presentFragment(qo8Var);
                            break;
                        case 22:
                            u92Var3.m0();
                            break;
                        case 23:
                            zf5 zf5Var = new zf5(-u92Var3.B0.id);
                            zf5Var.c = u92Var3.Q0;
                            zf5Var.p0 = u92Var3;
                            u92Var3.presentFragment(zf5Var);
                            break;
                        case 24:
                            Bundle bundle5 = new Bundle();
                            bundle5.putLong("chat_id", u92Var3.A0);
                            bundle5.putInt(TeXSymbolParser.TYPE_ATTR, (!(u92Var3.N0 || u92Var3.B0.gigagroup) || gd2.Y(u92Var3.B0)) ? 3 : 0);
                            ig2 ig2Var3 = new ig2(bundle5);
                            ig2Var3.J0(u92Var3.C0);
                            u92Var3.presentFragment(ig2Var3);
                            break;
                        default:
                            zn6 zn6Var = new zn6(u92Var3.A0, 0, 0L);
                            lqb lqbVar8 = u92Var3.C0;
                            zn6Var.t0(lqbVar8, lqbVar8.exported_invite);
                            u92Var3.presentFragment(zn6Var);
                            break;
                    }
                }
            });
            if (!gd2.V(u92Var.B0)) {
            }
            rre rreVar232 = new rre(context2);
            u92Var.e0 = rreVar232;
            rreVar232.o(R.drawable.menu_feature_premium, i0(rf6.L0(2131752408)), false);
            bwe.Q(u92Var.e0, ave.L0(false), xveVar, bwe.M(i11));
            final byte b202 = 6;
            u92Var.e0.setOnClickListener(new View.OnClickListener(u92Var) { // from class: g92
                public final /* synthetic */ u92 b;

                {
                    this.b = u92Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b32 = b202;
                    tq5 tq5Var = null;
                    byte b42 = 4;
                    u92 u92Var3 = this.b;
                    switch (b32) {
                        case 0:
                            if (!gd2.V(u92Var3.B0)) {
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", u92Var3.A0);
                                qd2 qd2Var = new qd2(bundle);
                                lqb lqbVar42 = u92Var3.C0;
                                qd2Var.b = lqbVar42;
                                if (lqbVar42 != null) {
                                    if (qd2Var.a == null) {
                                        qd2Var.a = qd2Var.getMessagesController().O0(Long.valueOf(qd2Var.c));
                                    }
                                    qd2Var.d = new ArrayList();
                                    zsb zsbVar = lqbVar42.available_reactions;
                                    if (zsbVar instanceof atb) {
                                        qd2Var.w = (byte) 0;
                                    } else if (zsbVar instanceof btb) {
                                        qd2Var.w = (byte) 2;
                                    } else if (zsbVar instanceof ctb) {
                                        ctb ctbVar = (ctb) zsbVar;
                                        while (r9 < ctbVar.reactions.size()) {
                                            if (ctbVar.reactions.get(r9) instanceof vqc) {
                                                qd2Var.d.add(((vqc) ctbVar.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        qd2Var.w = (byte) 1;
                                    }
                                }
                                u92Var3.presentFragment(qd2Var);
                                break;
                            } else {
                                u92Var3.presentFragment(new f92(u92Var3.A0, u92Var3.C0));
                                break;
                            }
                        case 1:
                            Bundle h = dd8.h(9, "chatMode");
                            h.putLong("chat_id", u92Var3.A0);
                            h.putLong("welcome_messages_chat_id", u92Var3.A0);
                            u92Var3.presentFragment(new wu1(h));
                            break;
                        case 2:
                            q92 q92Var = u92Var3.V0;
                            long j32 = u92Var3.G0;
                            if (!u92Var3.s.g()) {
                                s8d b222 = j32 == 0 ? null : u92Var3.getMessagesController().b2(Long.valueOf(j32));
                                if (b222 == null) {
                                    iqb O0 = u92Var3.getMessagesController().O0(Long.valueOf(u92Var3.A0));
                                    wsb wsbVar = O0.photo;
                                    if (wsbVar != null && wsbVar.photo_big != null) {
                                        PhotoViewer.q0().U1(null, u92Var3, null);
                                        wsb wsbVar2 = O0.photo;
                                        int i92 = wsbVar2.dc_id;
                                        if (i92 != 0) {
                                            wsbVar2.photo_big.dc_id = i92;
                                        }
                                        lqb lqbVar5 = u92Var3.C0;
                                        if (lqbVar5 != null) {
                                            TLRPC.Photo photo = lqbVar5.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                tq5Var = tq5.h(u92Var3.C0.chat_photo.video_sizes.get(0), u92Var3.C0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.q0().n1(null, O0.photo.photo_big, null, tq5Var, null, null, null, 0, q92Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    q9d q9dVar = b222.photo;
                                    if (q9dVar != null && q9dVar.photo_big != null) {
                                        PhotoViewer.q0().U1(null, u92Var3, null);
                                        q9d q9dVar2 = b222.photo;
                                        int i102 = q9dVar2.dc_id;
                                        if (i102 != 0) {
                                            q9dVar2.photo_big.dc_id = i102;
                                        }
                                        PhotoViewer.q0().n1(null, b222.photo.photo_big, null, null, null, null, null, 0, q92Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 3:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", u92Var3.A0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            ig2 ig2Var = new ig2(bundle2);
                            ig2Var.J0(u92Var3.C0);
                            u92Var3.presentFragment(ig2Var);
                            break;
                        case 4:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("chat_id", u92Var3.A0);
                            bundle3.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            ig2 ig2Var2 = new ig2(bundle3);
                            ig2Var2.J0(u92Var3.C0);
                            u92Var3.presentFragment(ig2Var2);
                            break;
                        case 5:
                            u92Var3.presentFragment(new wv0(u92Var3.A0));
                            break;
                        case 6:
                            u92Var3.presentFragment(new mh1(-u92Var3.A0));
                            break;
                        case 7:
                            u92Var3.presentFragment(new vg1(u92Var3.B0));
                            break;
                        case 8:
                            u92Var3.presentFragment(t4b.l0(false, u92Var3.B0));
                            break;
                        case 9:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("bot_id", u92Var3.G0);
                            u92Var3.presentFragment(new yf1(bundle4));
                            break;
                        case 10:
                            u92Var3.presentFragment(new fc(u92Var3.G0));
                            break;
                        case 11:
                            j4h.u(view.getContext(), "https://t.me/BotFather?start=" + u92.l0(u92Var3.H0) + "-intro");
                            break;
                        case 12:
                            j4h.u(view.getContext(), "https://t.me/BotFather?start=" + u92.l0(u92Var3.H0) + "-commands");
                            break;
                        case 13:
                            u92Var3.u0();
                            break;
                        case 14:
                            j4h.u(view.getContext(), "https://t.me/BotFather?start=" + u92.l0(u92Var3.H0));
                            break;
                        case 15:
                            u92Var3.p0();
                            break;
                        case 16:
                            u92 u92Var4 = this.b;
                            sk.r(u92Var4, false, u92Var4.B0, null, false, true, true, false, new m92(u92Var4, (byte) 5));
                            break;
                        case 17:
                            if (pm.L1(u92Var3)) {
                                vg6 vg6Var = new vg6(4);
                                vg6Var.p0 = -u92Var3.A0;
                                lqb lqbVar6 = u92Var3.C0;
                                if (lqbVar6 != null) {
                                    xpb xpbVar = lqbVar6.location;
                                    if (xpbVar instanceof ypb) {
                                        vg6Var.L0 = (ypb) xpbVar;
                                    }
                                }
                                vg6Var.P0 = new m92(u92Var3, (byte) 7);
                                u92Var3.presentFragment(vg6Var);
                                break;
                            }
                            break;
                        case 18:
                            long j42 = u92Var3.A0;
                            rre rreVar72 = u92Var3.L;
                            ga2 ga2Var = new ga2(j42, rreVar72 != null && rreVar72.getVisibility() == 0);
                            lqb lqbVar7 = u92Var3.C0;
                            ga2Var.c0 = lqbVar7;
                            if (lqbVar7 != null) {
                                kxb kxbVar = lqbVar7.exported_invite;
                                if (kxbVar != null) {
                                    ga2Var.p0 = kxbVar;
                                } else {
                                    ga2Var.k0(false);
                                }
                            }
                            u92Var3.presentFragment(ga2Var);
                            break;
                        case 19:
                            ga2 ga2Var2 = new ga2(u92Var3.A0, false);
                            ga2Var2.u0 = true;
                            u92Var3.presentFragment(ga2Var2);
                            break;
                        case 20:
                            long j5 = u92Var3.A0;
                            wa2 wa2Var = new wa2(null);
                            wa2Var.w = new ArrayList();
                            wa2Var.S = false;
                            wa2Var.T = false;
                            wa2Var.I = j5;
                            iqb O02 = wa2Var.getMessagesController().O0(Long.valueOf(j5));
                            wa2Var.f = O02;
                            wa2Var.s = gd2.T(O02) && !wa2Var.f.megagroup;
                            wa2Var.h = u92Var3.C0;
                            u92Var3.presentFragment(wa2Var);
                            break;
                        case 21:
                            qo8 qo8Var = new qo8(u92Var3.A0);
                            qo8Var.s = new m92(u92Var3, b42);
                            u92Var3.presentFragment(qo8Var);
                            break;
                        case 22:
                            u92Var3.m0();
                            break;
                        case 23:
                            zf5 zf5Var = new zf5(-u92Var3.B0.id);
                            zf5Var.c = u92Var3.Q0;
                            zf5Var.p0 = u92Var3;
                            u92Var3.presentFragment(zf5Var);
                            break;
                        case 24:
                            Bundle bundle5 = new Bundle();
                            bundle5.putLong("chat_id", u92Var3.A0);
                            bundle5.putInt(TeXSymbolParser.TYPE_ATTR, (!(u92Var3.N0 || u92Var3.B0.gigagroup) || gd2.Y(u92Var3.B0)) ? 3 : 0);
                            ig2 ig2Var3 = new ig2(bundle5);
                            ig2Var3.J0(u92Var3.C0);
                            u92Var3.presentFragment(ig2Var3);
                            break;
                        default:
                            zn6 zn6Var = new zn6(u92Var3.A0, 0, 0L);
                            lqb lqbVar8 = u92Var3.C0;
                            zn6Var.t0(lqbVar8, lqbVar8.exported_invite);
                            u92Var3.presentFragment(zn6Var);
                            break;
                    }
                }
            });
            u92Var.e0.setVisibility(8);
            if (!gd2.T(u92Var.B0)) {
            }
            rre rreVar242 = new rre(context2);
            u92Var.d0 = rreVar242;
            rreVar242.o(R.drawable.msg_log, rf6.L0(2131751002), false);
            bwe.Q(u92Var.d0, ave.L0(false), xveVar, bwe.M(i11));
            final byte b212 = 7;
            u92Var.d0.setOnClickListener(new View.OnClickListener(u92Var) { // from class: g92
                public final /* synthetic */ u92 b;

                {
                    this.b = u92Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b32 = b212;
                    tq5 tq5Var = null;
                    byte b42 = 4;
                    u92 u92Var3 = this.b;
                    switch (b32) {
                        case 0:
                            if (!gd2.V(u92Var3.B0)) {
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", u92Var3.A0);
                                qd2 qd2Var = new qd2(bundle);
                                lqb lqbVar42 = u92Var3.C0;
                                qd2Var.b = lqbVar42;
                                if (lqbVar42 != null) {
                                    if (qd2Var.a == null) {
                                        qd2Var.a = qd2Var.getMessagesController().O0(Long.valueOf(qd2Var.c));
                                    }
                                    qd2Var.d = new ArrayList();
                                    zsb zsbVar = lqbVar42.available_reactions;
                                    if (zsbVar instanceof atb) {
                                        qd2Var.w = (byte) 0;
                                    } else if (zsbVar instanceof btb) {
                                        qd2Var.w = (byte) 2;
                                    } else if (zsbVar instanceof ctb) {
                                        ctb ctbVar = (ctb) zsbVar;
                                        while (r9 < ctbVar.reactions.size()) {
                                            if (ctbVar.reactions.get(r9) instanceof vqc) {
                                                qd2Var.d.add(((vqc) ctbVar.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        qd2Var.w = (byte) 1;
                                    }
                                }
                                u92Var3.presentFragment(qd2Var);
                                break;
                            } else {
                                u92Var3.presentFragment(new f92(u92Var3.A0, u92Var3.C0));
                                break;
                            }
                        case 1:
                            Bundle h = dd8.h(9, "chatMode");
                            h.putLong("chat_id", u92Var3.A0);
                            h.putLong("welcome_messages_chat_id", u92Var3.A0);
                            u92Var3.presentFragment(new wu1(h));
                            break;
                        case 2:
                            q92 q92Var = u92Var3.V0;
                            long j32 = u92Var3.G0;
                            if (!u92Var3.s.g()) {
                                s8d b222 = j32 == 0 ? null : u92Var3.getMessagesController().b2(Long.valueOf(j32));
                                if (b222 == null) {
                                    iqb O0 = u92Var3.getMessagesController().O0(Long.valueOf(u92Var3.A0));
                                    wsb wsbVar = O0.photo;
                                    if (wsbVar != null && wsbVar.photo_big != null) {
                                        PhotoViewer.q0().U1(null, u92Var3, null);
                                        wsb wsbVar2 = O0.photo;
                                        int i92 = wsbVar2.dc_id;
                                        if (i92 != 0) {
                                            wsbVar2.photo_big.dc_id = i92;
                                        }
                                        lqb lqbVar5 = u92Var3.C0;
                                        if (lqbVar5 != null) {
                                            TLRPC.Photo photo = lqbVar5.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                tq5Var = tq5.h(u92Var3.C0.chat_photo.video_sizes.get(0), u92Var3.C0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.q0().n1(null, O0.photo.photo_big, null, tq5Var, null, null, null, 0, q92Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    q9d q9dVar = b222.photo;
                                    if (q9dVar != null && q9dVar.photo_big != null) {
                                        PhotoViewer.q0().U1(null, u92Var3, null);
                                        q9d q9dVar2 = b222.photo;
                                        int i102 = q9dVar2.dc_id;
                                        if (i102 != 0) {
                                            q9dVar2.photo_big.dc_id = i102;
                                        }
                                        PhotoViewer.q0().n1(null, b222.photo.photo_big, null, null, null, null, null, 0, q92Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 3:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", u92Var3.A0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            ig2 ig2Var = new ig2(bundle2);
                            ig2Var.J0(u92Var3.C0);
                            u92Var3.presentFragment(ig2Var);
                            break;
                        case 4:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("chat_id", u92Var3.A0);
                            bundle3.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            ig2 ig2Var2 = new ig2(bundle3);
                            ig2Var2.J0(u92Var3.C0);
                            u92Var3.presentFragment(ig2Var2);
                            break;
                        case 5:
                            u92Var3.presentFragment(new wv0(u92Var3.A0));
                            break;
                        case 6:
                            u92Var3.presentFragment(new mh1(-u92Var3.A0));
                            break;
                        case 7:
                            u92Var3.presentFragment(new vg1(u92Var3.B0));
                            break;
                        case 8:
                            u92Var3.presentFragment(t4b.l0(false, u92Var3.B0));
                            break;
                        case 9:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("bot_id", u92Var3.G0);
                            u92Var3.presentFragment(new yf1(bundle4));
                            break;
                        case 10:
                            u92Var3.presentFragment(new fc(u92Var3.G0));
                            break;
                        case 11:
                            j4h.u(view.getContext(), "https://t.me/BotFather?start=" + u92.l0(u92Var3.H0) + "-intro");
                            break;
                        case 12:
                            j4h.u(view.getContext(), "https://t.me/BotFather?start=" + u92.l0(u92Var3.H0) + "-commands");
                            break;
                        case 13:
                            u92Var3.u0();
                            break;
                        case 14:
                            j4h.u(view.getContext(), "https://t.me/BotFather?start=" + u92.l0(u92Var3.H0));
                            break;
                        case 15:
                            u92Var3.p0();
                            break;
                        case 16:
                            u92 u92Var4 = this.b;
                            sk.r(u92Var4, false, u92Var4.B0, null, false, true, true, false, new m92(u92Var4, (byte) 5));
                            break;
                        case 17:
                            if (pm.L1(u92Var3)) {
                                vg6 vg6Var = new vg6(4);
                                vg6Var.p0 = -u92Var3.A0;
                                lqb lqbVar6 = u92Var3.C0;
                                if (lqbVar6 != null) {
                                    xpb xpbVar = lqbVar6.location;
                                    if (xpbVar instanceof ypb) {
                                        vg6Var.L0 = (ypb) xpbVar;
                                    }
                                }
                                vg6Var.P0 = new m92(u92Var3, (byte) 7);
                                u92Var3.presentFragment(vg6Var);
                                break;
                            }
                            break;
                        case 18:
                            long j42 = u92Var3.A0;
                            rre rreVar72 = u92Var3.L;
                            ga2 ga2Var = new ga2(j42, rreVar72 != null && rreVar72.getVisibility() == 0);
                            lqb lqbVar7 = u92Var3.C0;
                            ga2Var.c0 = lqbVar7;
                            if (lqbVar7 != null) {
                                kxb kxbVar = lqbVar7.exported_invite;
                                if (kxbVar != null) {
                                    ga2Var.p0 = kxbVar;
                                } else {
                                    ga2Var.k0(false);
                                }
                            }
                            u92Var3.presentFragment(ga2Var);
                            break;
                        case 19:
                            ga2 ga2Var2 = new ga2(u92Var3.A0, false);
                            ga2Var2.u0 = true;
                            u92Var3.presentFragment(ga2Var2);
                            break;
                        case 20:
                            long j5 = u92Var3.A0;
                            wa2 wa2Var = new wa2(null);
                            wa2Var.w = new ArrayList();
                            wa2Var.S = false;
                            wa2Var.T = false;
                            wa2Var.I = j5;
                            iqb O02 = wa2Var.getMessagesController().O0(Long.valueOf(j5));
                            wa2Var.f = O02;
                            wa2Var.s = gd2.T(O02) && !wa2Var.f.megagroup;
                            wa2Var.h = u92Var3.C0;
                            u92Var3.presentFragment(wa2Var);
                            break;
                        case 21:
                            qo8 qo8Var = new qo8(u92Var3.A0);
                            qo8Var.s = new m92(u92Var3, b42);
                            u92Var3.presentFragment(qo8Var);
                            break;
                        case 22:
                            u92Var3.m0();
                            break;
                        case 23:
                            zf5 zf5Var = new zf5(-u92Var3.B0.id);
                            zf5Var.c = u92Var3.Q0;
                            zf5Var.p0 = u92Var3;
                            u92Var3.presentFragment(zf5Var);
                            break;
                        case 24:
                            Bundle bundle5 = new Bundle();
                            bundle5.putLong("chat_id", u92Var3.A0);
                            bundle5.putInt(TeXSymbolParser.TYPE_ATTR, (!(u92Var3.N0 || u92Var3.B0.gigagroup) || gd2.Y(u92Var3.B0)) ? 3 : 0);
                            ig2 ig2Var3 = new ig2(bundle5);
                            ig2Var3.J0(u92Var3.C0);
                            u92Var3.presentFragment(ig2Var3);
                            break;
                        default:
                            zn6 zn6Var = new zn6(u92Var3.A0, 0, 0L);
                            lqb lqbVar8 = u92Var3.C0;
                            zn6Var.t0(lqbVar8, lqbVar8.exported_invite);
                            u92Var3.presentFragment(zn6Var);
                            break;
                    }
                }
            });
            if (gd2.R(u92Var.B0)) {
            }
            u92Var.W.addView(u92Var.T, g2i.o(i2, -2));
            rreVar = u92Var.j0;
            if (rreVar != null) {
            }
            if (!u92Var.N0) {
                u92Var.W.addView(u92Var.c0, g2i.o(i2, -2));
            }
            if (!u92Var.N0) {
            }
            u92Var.W.addView(u92Var.b0, g2i.o(i2, -2));
            u92Var.W.addView(u92Var.Y, g2i.o(i2, -2));
            rreVar2 = u92Var.Z;
            if (rreVar2 != null) {
                u92Var.W.addView(rreVar2, g2i.o(i2, -2));
            }
            if (u92Var.N0) {
            }
            if (u92Var.N0) {
            }
            i6 = -2;
            u92Var.W.addView(u92Var.c0, g2i.o(i2, -2));
            rreVar3 = u92Var.f0;
            if (rreVar3 != null) {
            }
            rreVar4 = u92Var.d0;
            if (rreVar4 != null) {
            }
            rreVar5 = u92Var.e0;
            if (rreVar5 != null) {
            }
            if (u92Var.e0 != null) {
                u92Var.e0.setVisibility(0);
            }
            rreVar6 = u92Var.d0;
            if (rreVar6 != null) {
            }
        }
        if (u92Var.H0 != null) {
            rre rreVar27 = new rre(context2);
            u92Var.p0 = rreVar27;
            rq9 L02 = ave.L0(false);
            int i12 = ave.c6;
            bwe.Q(rreVar27, L02, xveVar, bwe.M(i12));
            u92Var.p0.setPrioritizeTitleOverValue(true);
            u92Var.W.addView(u92Var.p0, g2i.o(i2, -2));
            final byte b23 = 9;
            u92Var.p0.setOnClickListener(new View.OnClickListener(u92Var) { // from class: g92
                public final /* synthetic */ u92 b;

                {
                    this.b = u92Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b32 = b23;
                    tq5 tq5Var = null;
                    byte b42 = 4;
                    u92 u92Var3 = this.b;
                    switch (b32) {
                        case 0:
                            if (!gd2.V(u92Var3.B0)) {
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", u92Var3.A0);
                                qd2 qd2Var = new qd2(bundle);
                                lqb lqbVar42 = u92Var3.C0;
                                qd2Var.b = lqbVar42;
                                if (lqbVar42 != null) {
                                    if (qd2Var.a == null) {
                                        qd2Var.a = qd2Var.getMessagesController().O0(Long.valueOf(qd2Var.c));
                                    }
                                    qd2Var.d = new ArrayList();
                                    zsb zsbVar = lqbVar42.available_reactions;
                                    if (zsbVar instanceof atb) {
                                        qd2Var.w = (byte) 0;
                                    } else if (zsbVar instanceof btb) {
                                        qd2Var.w = (byte) 2;
                                    } else if (zsbVar instanceof ctb) {
                                        ctb ctbVar = (ctb) zsbVar;
                                        while (r9 < ctbVar.reactions.size()) {
                                            if (ctbVar.reactions.get(r9) instanceof vqc) {
                                                qd2Var.d.add(((vqc) ctbVar.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        qd2Var.w = (byte) 1;
                                    }
                                }
                                u92Var3.presentFragment(qd2Var);
                                break;
                            } else {
                                u92Var3.presentFragment(new f92(u92Var3.A0, u92Var3.C0));
                                break;
                            }
                        case 1:
                            Bundle h = dd8.h(9, "chatMode");
                            h.putLong("chat_id", u92Var3.A0);
                            h.putLong("welcome_messages_chat_id", u92Var3.A0);
                            u92Var3.presentFragment(new wu1(h));
                            break;
                        case 2:
                            q92 q92Var = u92Var3.V0;
                            long j32 = u92Var3.G0;
                            if (!u92Var3.s.g()) {
                                s8d b222 = j32 == 0 ? null : u92Var3.getMessagesController().b2(Long.valueOf(j32));
                                if (b222 == null) {
                                    iqb O0 = u92Var3.getMessagesController().O0(Long.valueOf(u92Var3.A0));
                                    wsb wsbVar = O0.photo;
                                    if (wsbVar != null && wsbVar.photo_big != null) {
                                        PhotoViewer.q0().U1(null, u92Var3, null);
                                        wsb wsbVar2 = O0.photo;
                                        int i92 = wsbVar2.dc_id;
                                        if (i92 != 0) {
                                            wsbVar2.photo_big.dc_id = i92;
                                        }
                                        lqb lqbVar5 = u92Var3.C0;
                                        if (lqbVar5 != null) {
                                            TLRPC.Photo photo = lqbVar5.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                tq5Var = tq5.h(u92Var3.C0.chat_photo.video_sizes.get(0), u92Var3.C0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.q0().n1(null, O0.photo.photo_big, null, tq5Var, null, null, null, 0, q92Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    q9d q9dVar = b222.photo;
                                    if (q9dVar != null && q9dVar.photo_big != null) {
                                        PhotoViewer.q0().U1(null, u92Var3, null);
                                        q9d q9dVar2 = b222.photo;
                                        int i102 = q9dVar2.dc_id;
                                        if (i102 != 0) {
                                            q9dVar2.photo_big.dc_id = i102;
                                        }
                                        PhotoViewer.q0().n1(null, b222.photo.photo_big, null, null, null, null, null, 0, q92Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 3:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", u92Var3.A0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            ig2 ig2Var = new ig2(bundle2);
                            ig2Var.J0(u92Var3.C0);
                            u92Var3.presentFragment(ig2Var);
                            break;
                        case 4:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("chat_id", u92Var3.A0);
                            bundle3.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            ig2 ig2Var2 = new ig2(bundle3);
                            ig2Var2.J0(u92Var3.C0);
                            u92Var3.presentFragment(ig2Var2);
                            break;
                        case 5:
                            u92Var3.presentFragment(new wv0(u92Var3.A0));
                            break;
                        case 6:
                            u92Var3.presentFragment(new mh1(-u92Var3.A0));
                            break;
                        case 7:
                            u92Var3.presentFragment(new vg1(u92Var3.B0));
                            break;
                        case 8:
                            u92Var3.presentFragment(t4b.l0(false, u92Var3.B0));
                            break;
                        case 9:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("bot_id", u92Var3.G0);
                            u92Var3.presentFragment(new yf1(bundle4));
                            break;
                        case 10:
                            u92Var3.presentFragment(new fc(u92Var3.G0));
                            break;
                        case 11:
                            j4h.u(view.getContext(), "https://t.me/BotFather?start=" + u92.l0(u92Var3.H0) + "-intro");
                            break;
                        case 12:
                            j4h.u(view.getContext(), "https://t.me/BotFather?start=" + u92.l0(u92Var3.H0) + "-commands");
                            break;
                        case 13:
                            u92Var3.u0();
                            break;
                        case 14:
                            j4h.u(view.getContext(), "https://t.me/BotFather?start=" + u92.l0(u92Var3.H0));
                            break;
                        case 15:
                            u92Var3.p0();
                            break;
                        case 16:
                            u92 u92Var4 = this.b;
                            sk.r(u92Var4, false, u92Var4.B0, null, false, true, true, false, new m92(u92Var4, (byte) 5));
                            break;
                        case 17:
                            if (pm.L1(u92Var3)) {
                                vg6 vg6Var = new vg6(4);
                                vg6Var.p0 = -u92Var3.A0;
                                lqb lqbVar6 = u92Var3.C0;
                                if (lqbVar6 != null) {
                                    xpb xpbVar = lqbVar6.location;
                                    if (xpbVar instanceof ypb) {
                                        vg6Var.L0 = (ypb) xpbVar;
                                    }
                                }
                                vg6Var.P0 = new m92(u92Var3, (byte) 7);
                                u92Var3.presentFragment(vg6Var);
                                break;
                            }
                            break;
                        case 18:
                            long j42 = u92Var3.A0;
                            rre rreVar72 = u92Var3.L;
                            ga2 ga2Var = new ga2(j42, rreVar72 != null && rreVar72.getVisibility() == 0);
                            lqb lqbVar7 = u92Var3.C0;
                            ga2Var.c0 = lqbVar7;
                            if (lqbVar7 != null) {
                                kxb kxbVar = lqbVar7.exported_invite;
                                if (kxbVar != null) {
                                    ga2Var.p0 = kxbVar;
                                } else {
                                    ga2Var.k0(false);
                                }
                            }
                            u92Var3.presentFragment(ga2Var);
                            break;
                        case 19:
                            ga2 ga2Var2 = new ga2(u92Var3.A0, false);
                            ga2Var2.u0 = true;
                            u92Var3.presentFragment(ga2Var2);
                            break;
                        case 20:
                            long j5 = u92Var3.A0;
                            wa2 wa2Var = new wa2(null);
                            wa2Var.w = new ArrayList();
                            wa2Var.S = false;
                            wa2Var.T = false;
                            wa2Var.I = j5;
                            iqb O02 = wa2Var.getMessagesController().O0(Long.valueOf(j5));
                            wa2Var.f = O02;
                            wa2Var.s = gd2.T(O02) && !wa2Var.f.megagroup;
                            wa2Var.h = u92Var3.C0;
                            u92Var3.presentFragment(wa2Var);
                            break;
                        case 21:
                            qo8 qo8Var = new qo8(u92Var3.A0);
                            qo8Var.s = new m92(u92Var3, b42);
                            u92Var3.presentFragment(qo8Var);
                            break;
                        case 22:
                            u92Var3.m0();
                            break;
                        case 23:
                            zf5 zf5Var = new zf5(-u92Var3.B0.id);
                            zf5Var.c = u92Var3.Q0;
                            zf5Var.p0 = u92Var3;
                            u92Var3.presentFragment(zf5Var);
                            break;
                        case 24:
                            Bundle bundle5 = new Bundle();
                            bundle5.putLong("chat_id", u92Var3.A0);
                            bundle5.putInt(TeXSymbolParser.TYPE_ATTR, (!(u92Var3.N0 || u92Var3.B0.gigagroup) || gd2.Y(u92Var3.B0)) ? 3 : 0);
                            ig2 ig2Var3 = new ig2(bundle5);
                            ig2Var3.J0(u92Var3.C0);
                            u92Var3.presentFragment(ig2Var3);
                            break;
                        default:
                            zn6 zn6Var = new zn6(u92Var3.A0, 0, 0L);
                            lqb lqbVar8 = u92Var3.C0;
                            zn6Var.t0(lqbVar8, lqbVar8.exported_invite);
                            u92Var3.presentFragment(zn6Var);
                            break;
                    }
                }
            });
            u92Var.D0();
            rre rreVar28 = new rre(context2);
            u92Var.s0 = rreVar28;
            bwe.Q(rreVar28, ave.L0(false), xveVar, bwe.M(i12));
            u92Var.s0.s(i0(rf6.L0(2131754331)), "", R.drawable.msg_shareout, true);
            u92Var.W.addView(u92Var.s0, g2i.o(i2, -2));
            final byte b24 = 10;
            u92Var.s0.setOnClickListener(new View.OnClickListener(u92Var) { // from class: g92
                public final /* synthetic */ u92 b;

                {
                    this.b = u92Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b32 = b24;
                    tq5 tq5Var = null;
                    byte b42 = 4;
                    u92 u92Var3 = this.b;
                    switch (b32) {
                        case 0:
                            if (!gd2.V(u92Var3.B0)) {
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", u92Var3.A0);
                                qd2 qd2Var = new qd2(bundle);
                                lqb lqbVar42 = u92Var3.C0;
                                qd2Var.b = lqbVar42;
                                if (lqbVar42 != null) {
                                    if (qd2Var.a == null) {
                                        qd2Var.a = qd2Var.getMessagesController().O0(Long.valueOf(qd2Var.c));
                                    }
                                    qd2Var.d = new ArrayList();
                                    zsb zsbVar = lqbVar42.available_reactions;
                                    if (zsbVar instanceof atb) {
                                        qd2Var.w = (byte) 0;
                                    } else if (zsbVar instanceof btb) {
                                        qd2Var.w = (byte) 2;
                                    } else if (zsbVar instanceof ctb) {
                                        ctb ctbVar = (ctb) zsbVar;
                                        while (r9 < ctbVar.reactions.size()) {
                                            if (ctbVar.reactions.get(r9) instanceof vqc) {
                                                qd2Var.d.add(((vqc) ctbVar.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        qd2Var.w = (byte) 1;
                                    }
                                }
                                u92Var3.presentFragment(qd2Var);
                                break;
                            } else {
                                u92Var3.presentFragment(new f92(u92Var3.A0, u92Var3.C0));
                                break;
                            }
                        case 1:
                            Bundle h = dd8.h(9, "chatMode");
                            h.putLong("chat_id", u92Var3.A0);
                            h.putLong("welcome_messages_chat_id", u92Var3.A0);
                            u92Var3.presentFragment(new wu1(h));
                            break;
                        case 2:
                            q92 q92Var = u92Var3.V0;
                            long j32 = u92Var3.G0;
                            if (!u92Var3.s.g()) {
                                s8d b222 = j32 == 0 ? null : u92Var3.getMessagesController().b2(Long.valueOf(j32));
                                if (b222 == null) {
                                    iqb O0 = u92Var3.getMessagesController().O0(Long.valueOf(u92Var3.A0));
                                    wsb wsbVar = O0.photo;
                                    if (wsbVar != null && wsbVar.photo_big != null) {
                                        PhotoViewer.q0().U1(null, u92Var3, null);
                                        wsb wsbVar2 = O0.photo;
                                        int i92 = wsbVar2.dc_id;
                                        if (i92 != 0) {
                                            wsbVar2.photo_big.dc_id = i92;
                                        }
                                        lqb lqbVar5 = u92Var3.C0;
                                        if (lqbVar5 != null) {
                                            TLRPC.Photo photo = lqbVar5.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                tq5Var = tq5.h(u92Var3.C0.chat_photo.video_sizes.get(0), u92Var3.C0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.q0().n1(null, O0.photo.photo_big, null, tq5Var, null, null, null, 0, q92Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    q9d q9dVar = b222.photo;
                                    if (q9dVar != null && q9dVar.photo_big != null) {
                                        PhotoViewer.q0().U1(null, u92Var3, null);
                                        q9d q9dVar2 = b222.photo;
                                        int i102 = q9dVar2.dc_id;
                                        if (i102 != 0) {
                                            q9dVar2.photo_big.dc_id = i102;
                                        }
                                        PhotoViewer.q0().n1(null, b222.photo.photo_big, null, null, null, null, null, 0, q92Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 3:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", u92Var3.A0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            ig2 ig2Var = new ig2(bundle2);
                            ig2Var.J0(u92Var3.C0);
                            u92Var3.presentFragment(ig2Var);
                            break;
                        case 4:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("chat_id", u92Var3.A0);
                            bundle3.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            ig2 ig2Var2 = new ig2(bundle3);
                            ig2Var2.J0(u92Var3.C0);
                            u92Var3.presentFragment(ig2Var2);
                            break;
                        case 5:
                            u92Var3.presentFragment(new wv0(u92Var3.A0));
                            break;
                        case 6:
                            u92Var3.presentFragment(new mh1(-u92Var3.A0));
                            break;
                        case 7:
                            u92Var3.presentFragment(new vg1(u92Var3.B0));
                            break;
                        case 8:
                            u92Var3.presentFragment(t4b.l0(false, u92Var3.B0));
                            break;
                        case 9:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("bot_id", u92Var3.G0);
                            u92Var3.presentFragment(new yf1(bundle4));
                            break;
                        case 10:
                            u92Var3.presentFragment(new fc(u92Var3.G0));
                            break;
                        case 11:
                            j4h.u(view.getContext(), "https://t.me/BotFather?start=" + u92.l0(u92Var3.H0) + "-intro");
                            break;
                        case 12:
                            j4h.u(view.getContext(), "https://t.me/BotFather?start=" + u92.l0(u92Var3.H0) + "-commands");
                            break;
                        case 13:
                            u92Var3.u0();
                            break;
                        case 14:
                            j4h.u(view.getContext(), "https://t.me/BotFather?start=" + u92.l0(u92Var3.H0));
                            break;
                        case 15:
                            u92Var3.p0();
                            break;
                        case 16:
                            u92 u92Var4 = this.b;
                            sk.r(u92Var4, false, u92Var4.B0, null, false, true, true, false, new m92(u92Var4, (byte) 5));
                            break;
                        case 17:
                            if (pm.L1(u92Var3)) {
                                vg6 vg6Var = new vg6(4);
                                vg6Var.p0 = -u92Var3.A0;
                                lqb lqbVar6 = u92Var3.C0;
                                if (lqbVar6 != null) {
                                    xpb xpbVar = lqbVar6.location;
                                    if (xpbVar instanceof ypb) {
                                        vg6Var.L0 = (ypb) xpbVar;
                                    }
                                }
                                vg6Var.P0 = new m92(u92Var3, (byte) 7);
                                u92Var3.presentFragment(vg6Var);
                                break;
                            }
                            break;
                        case 18:
                            long j42 = u92Var3.A0;
                            rre rreVar72 = u92Var3.L;
                            ga2 ga2Var = new ga2(j42, rreVar72 != null && rreVar72.getVisibility() == 0);
                            lqb lqbVar7 = u92Var3.C0;
                            ga2Var.c0 = lqbVar7;
                            if (lqbVar7 != null) {
                                kxb kxbVar = lqbVar7.exported_invite;
                                if (kxbVar != null) {
                                    ga2Var.p0 = kxbVar;
                                } else {
                                    ga2Var.k0(false);
                                }
                            }
                            u92Var3.presentFragment(ga2Var);
                            break;
                        case 19:
                            ga2 ga2Var2 = new ga2(u92Var3.A0, false);
                            ga2Var2.u0 = true;
                            u92Var3.presentFragment(ga2Var2);
                            break;
                        case 20:
                            long j5 = u92Var3.A0;
                            wa2 wa2Var = new wa2(null);
                            wa2Var.w = new ArrayList();
                            wa2Var.S = false;
                            wa2Var.T = false;
                            wa2Var.I = j5;
                            iqb O02 = wa2Var.getMessagesController().O0(Long.valueOf(j5));
                            wa2Var.f = O02;
                            wa2Var.s = gd2.T(O02) && !wa2Var.f.megagroup;
                            wa2Var.h = u92Var3.C0;
                            u92Var3.presentFragment(wa2Var);
                            break;
                        case 21:
                            qo8 qo8Var = new qo8(u92Var3.A0);
                            qo8Var.s = new m92(u92Var3, b42);
                            u92Var3.presentFragment(qo8Var);
                            break;
                        case 22:
                            u92Var3.m0();
                            break;
                        case 23:
                            zf5 zf5Var = new zf5(-u92Var3.B0.id);
                            zf5Var.c = u92Var3.Q0;
                            zf5Var.p0 = u92Var3;
                            u92Var3.presentFragment(zf5Var);
                            break;
                        case 24:
                            Bundle bundle5 = new Bundle();
                            bundle5.putLong("chat_id", u92Var3.A0);
                            bundle5.putInt(TeXSymbolParser.TYPE_ATTR, (!(u92Var3.N0 || u92Var3.B0.gigagroup) || gd2.Y(u92Var3.B0)) ? 3 : 0);
                            ig2 ig2Var3 = new ig2(bundle5);
                            ig2Var3.J0(u92Var3.C0);
                            u92Var3.presentFragment(ig2Var3);
                            break;
                        default:
                            zn6 zn6Var = new zn6(u92Var3.A0, 0, 0L);
                            lqb lqbVar8 = u92Var3.C0;
                            zn6Var.t0(lqbVar8, lqbVar8.exported_invite);
                            u92Var3.presentFragment(zn6Var);
                            break;
                    }
                }
            });
            u92Var.s0.h(45, u92Var.I0 == null, false);
            t8d t8dVar = u92Var.I0;
            if (t8dVar != null) {
                rre rreVar29 = u92Var.s0;
                if (t8dVar.starref_program == null) {
                    format = rf6.L0(2131754330);
                    z2 = false;
                } else {
                    z2 = false;
                    format = String.format(Locale.US, "%.1f%%", Float.valueOf(r0.commission_permille / 10.0f));
                }
                rreVar29.w(format, z2);
            }
            if (!u92Var.getMessagesController().r4.T2.f()) {
                u92Var.s0.setVisibility(8);
            }
            rre rreVar30 = new rre(context2);
            u92Var.t0 = rreVar30;
            bwe.Q(rreVar30, ave.L0(false), xveVar, bwe.M(i12));
            u92Var.t0.o(R.drawable.msg_log, rf6.L0(2131753047), true);
            u92Var.W.addView(u92Var.t0, g2i.o(i2, -2));
            final byte b25 = 11;
            u92Var.t0.setOnClickListener(new View.OnClickListener(u92Var) { // from class: g92
                public final /* synthetic */ u92 b;

                {
                    this.b = u92Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b32 = b25;
                    tq5 tq5Var = null;
                    byte b42 = 4;
                    u92 u92Var3 = this.b;
                    switch (b32) {
                        case 0:
                            if (!gd2.V(u92Var3.B0)) {
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", u92Var3.A0);
                                qd2 qd2Var = new qd2(bundle);
                                lqb lqbVar42 = u92Var3.C0;
                                qd2Var.b = lqbVar42;
                                if (lqbVar42 != null) {
                                    if (qd2Var.a == null) {
                                        qd2Var.a = qd2Var.getMessagesController().O0(Long.valueOf(qd2Var.c));
                                    }
                                    qd2Var.d = new ArrayList();
                                    zsb zsbVar = lqbVar42.available_reactions;
                                    if (zsbVar instanceof atb) {
                                        qd2Var.w = (byte) 0;
                                    } else if (zsbVar instanceof btb) {
                                        qd2Var.w = (byte) 2;
                                    } else if (zsbVar instanceof ctb) {
                                        ctb ctbVar = (ctb) zsbVar;
                                        while (r9 < ctbVar.reactions.size()) {
                                            if (ctbVar.reactions.get(r9) instanceof vqc) {
                                                qd2Var.d.add(((vqc) ctbVar.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        qd2Var.w = (byte) 1;
                                    }
                                }
                                u92Var3.presentFragment(qd2Var);
                                break;
                            } else {
                                u92Var3.presentFragment(new f92(u92Var3.A0, u92Var3.C0));
                                break;
                            }
                        case 1:
                            Bundle h = dd8.h(9, "chatMode");
                            h.putLong("chat_id", u92Var3.A0);
                            h.putLong("welcome_messages_chat_id", u92Var3.A0);
                            u92Var3.presentFragment(new wu1(h));
                            break;
                        case 2:
                            q92 q92Var = u92Var3.V0;
                            long j32 = u92Var3.G0;
                            if (!u92Var3.s.g()) {
                                s8d b222 = j32 == 0 ? null : u92Var3.getMessagesController().b2(Long.valueOf(j32));
                                if (b222 == null) {
                                    iqb O0 = u92Var3.getMessagesController().O0(Long.valueOf(u92Var3.A0));
                                    wsb wsbVar = O0.photo;
                                    if (wsbVar != null && wsbVar.photo_big != null) {
                                        PhotoViewer.q0().U1(null, u92Var3, null);
                                        wsb wsbVar2 = O0.photo;
                                        int i92 = wsbVar2.dc_id;
                                        if (i92 != 0) {
                                            wsbVar2.photo_big.dc_id = i92;
                                        }
                                        lqb lqbVar5 = u92Var3.C0;
                                        if (lqbVar5 != null) {
                                            TLRPC.Photo photo = lqbVar5.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                tq5Var = tq5.h(u92Var3.C0.chat_photo.video_sizes.get(0), u92Var3.C0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.q0().n1(null, O0.photo.photo_big, null, tq5Var, null, null, null, 0, q92Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    q9d q9dVar = b222.photo;
                                    if (q9dVar != null && q9dVar.photo_big != null) {
                                        PhotoViewer.q0().U1(null, u92Var3, null);
                                        q9d q9dVar2 = b222.photo;
                                        int i102 = q9dVar2.dc_id;
                                        if (i102 != 0) {
                                            q9dVar2.photo_big.dc_id = i102;
                                        }
                                        PhotoViewer.q0().n1(null, b222.photo.photo_big, null, null, null, null, null, 0, q92Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 3:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", u92Var3.A0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            ig2 ig2Var = new ig2(bundle2);
                            ig2Var.J0(u92Var3.C0);
                            u92Var3.presentFragment(ig2Var);
                            break;
                        case 4:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("chat_id", u92Var3.A0);
                            bundle3.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            ig2 ig2Var2 = new ig2(bundle3);
                            ig2Var2.J0(u92Var3.C0);
                            u92Var3.presentFragment(ig2Var2);
                            break;
                        case 5:
                            u92Var3.presentFragment(new wv0(u92Var3.A0));
                            break;
                        case 6:
                            u92Var3.presentFragment(new mh1(-u92Var3.A0));
                            break;
                        case 7:
                            u92Var3.presentFragment(new vg1(u92Var3.B0));
                            break;
                        case 8:
                            u92Var3.presentFragment(t4b.l0(false, u92Var3.B0));
                            break;
                        case 9:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("bot_id", u92Var3.G0);
                            u92Var3.presentFragment(new yf1(bundle4));
                            break;
                        case 10:
                            u92Var3.presentFragment(new fc(u92Var3.G0));
                            break;
                        case 11:
                            j4h.u(view.getContext(), "https://t.me/BotFather?start=" + u92.l0(u92Var3.H0) + "-intro");
                            break;
                        case 12:
                            j4h.u(view.getContext(), "https://t.me/BotFather?start=" + u92.l0(u92Var3.H0) + "-commands");
                            break;
                        case 13:
                            u92Var3.u0();
                            break;
                        case 14:
                            j4h.u(view.getContext(), "https://t.me/BotFather?start=" + u92.l0(u92Var3.H0));
                            break;
                        case 15:
                            u92Var3.p0();
                            break;
                        case 16:
                            u92 u92Var4 = this.b;
                            sk.r(u92Var4, false, u92Var4.B0, null, false, true, true, false, new m92(u92Var4, (byte) 5));
                            break;
                        case 17:
                            if (pm.L1(u92Var3)) {
                                vg6 vg6Var = new vg6(4);
                                vg6Var.p0 = -u92Var3.A0;
                                lqb lqbVar6 = u92Var3.C0;
                                if (lqbVar6 != null) {
                                    xpb xpbVar = lqbVar6.location;
                                    if (xpbVar instanceof ypb) {
                                        vg6Var.L0 = (ypb) xpbVar;
                                    }
                                }
                                vg6Var.P0 = new m92(u92Var3, (byte) 7);
                                u92Var3.presentFragment(vg6Var);
                                break;
                            }
                            break;
                        case 18:
                            long j42 = u92Var3.A0;
                            rre rreVar72 = u92Var3.L;
                            ga2 ga2Var = new ga2(j42, rreVar72 != null && rreVar72.getVisibility() == 0);
                            lqb lqbVar7 = u92Var3.C0;
                            ga2Var.c0 = lqbVar7;
                            if (lqbVar7 != null) {
                                kxb kxbVar = lqbVar7.exported_invite;
                                if (kxbVar != null) {
                                    ga2Var.p0 = kxbVar;
                                } else {
                                    ga2Var.k0(false);
                                }
                            }
                            u92Var3.presentFragment(ga2Var);
                            break;
                        case 19:
                            ga2 ga2Var2 = new ga2(u92Var3.A0, false);
                            ga2Var2.u0 = true;
                            u92Var3.presentFragment(ga2Var2);
                            break;
                        case 20:
                            long j5 = u92Var3.A0;
                            wa2 wa2Var = new wa2(null);
                            wa2Var.w = new ArrayList();
                            wa2Var.S = false;
                            wa2Var.T = false;
                            wa2Var.I = j5;
                            iqb O02 = wa2Var.getMessagesController().O0(Long.valueOf(j5));
                            wa2Var.f = O02;
                            wa2Var.s = gd2.T(O02) && !wa2Var.f.megagroup;
                            wa2Var.h = u92Var3.C0;
                            u92Var3.presentFragment(wa2Var);
                            break;
                        case 21:
                            qo8 qo8Var = new qo8(u92Var3.A0);
                            qo8Var.s = new m92(u92Var3, b42);
                            u92Var3.presentFragment(qo8Var);
                            break;
                        case 22:
                            u92Var3.m0();
                            break;
                        case 23:
                            zf5 zf5Var = new zf5(-u92Var3.B0.id);
                            zf5Var.c = u92Var3.Q0;
                            zf5Var.p0 = u92Var3;
                            u92Var3.presentFragment(zf5Var);
                            break;
                        case 24:
                            Bundle bundle5 = new Bundle();
                            bundle5.putLong("chat_id", u92Var3.A0);
                            bundle5.putInt(TeXSymbolParser.TYPE_ATTR, (!(u92Var3.N0 || u92Var3.B0.gigagroup) || gd2.Y(u92Var3.B0)) ? 3 : 0);
                            ig2 ig2Var3 = new ig2(bundle5);
                            ig2Var3.J0(u92Var3.C0);
                            u92Var3.presentFragment(ig2Var3);
                            break;
                        default:
                            zn6 zn6Var = new zn6(u92Var3.A0, 0, 0L);
                            lqb lqbVar8 = u92Var3.C0;
                            zn6Var.t0(lqbVar8, lqbVar8.exported_invite);
                            u92Var3.presentFragment(zn6Var);
                            break;
                    }
                }
            });
            rre rreVar31 = new rre(context2);
            u92Var.u0 = rreVar31;
            bwe.Q(rreVar31, ave.L0(false), xveVar, bwe.M(i12));
            u92Var.u0.o(R.drawable.msg_media, rf6.L0(2131753048), true);
            u92Var.W.addView(u92Var.u0, g2i.o(i2, -2));
            final byte b26 = 12;
            u92Var.u0.setOnClickListener(new View.OnClickListener(u92Var) { // from class: g92
                public final /* synthetic */ u92 b;

                {
                    this.b = u92Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b32 = b26;
                    tq5 tq5Var = null;
                    byte b42 = 4;
                    u92 u92Var3 = this.b;
                    switch (b32) {
                        case 0:
                            if (!gd2.V(u92Var3.B0)) {
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", u92Var3.A0);
                                qd2 qd2Var = new qd2(bundle);
                                lqb lqbVar42 = u92Var3.C0;
                                qd2Var.b = lqbVar42;
                                if (lqbVar42 != null) {
                                    if (qd2Var.a == null) {
                                        qd2Var.a = qd2Var.getMessagesController().O0(Long.valueOf(qd2Var.c));
                                    }
                                    qd2Var.d = new ArrayList();
                                    zsb zsbVar = lqbVar42.available_reactions;
                                    if (zsbVar instanceof atb) {
                                        qd2Var.w = (byte) 0;
                                    } else if (zsbVar instanceof btb) {
                                        qd2Var.w = (byte) 2;
                                    } else if (zsbVar instanceof ctb) {
                                        ctb ctbVar = (ctb) zsbVar;
                                        while (r9 < ctbVar.reactions.size()) {
                                            if (ctbVar.reactions.get(r9) instanceof vqc) {
                                                qd2Var.d.add(((vqc) ctbVar.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        qd2Var.w = (byte) 1;
                                    }
                                }
                                u92Var3.presentFragment(qd2Var);
                                break;
                            } else {
                                u92Var3.presentFragment(new f92(u92Var3.A0, u92Var3.C0));
                                break;
                            }
                        case 1:
                            Bundle h = dd8.h(9, "chatMode");
                            h.putLong("chat_id", u92Var3.A0);
                            h.putLong("welcome_messages_chat_id", u92Var3.A0);
                            u92Var3.presentFragment(new wu1(h));
                            break;
                        case 2:
                            q92 q92Var = u92Var3.V0;
                            long j32 = u92Var3.G0;
                            if (!u92Var3.s.g()) {
                                s8d b222 = j32 == 0 ? null : u92Var3.getMessagesController().b2(Long.valueOf(j32));
                                if (b222 == null) {
                                    iqb O0 = u92Var3.getMessagesController().O0(Long.valueOf(u92Var3.A0));
                                    wsb wsbVar = O0.photo;
                                    if (wsbVar != null && wsbVar.photo_big != null) {
                                        PhotoViewer.q0().U1(null, u92Var3, null);
                                        wsb wsbVar2 = O0.photo;
                                        int i92 = wsbVar2.dc_id;
                                        if (i92 != 0) {
                                            wsbVar2.photo_big.dc_id = i92;
                                        }
                                        lqb lqbVar5 = u92Var3.C0;
                                        if (lqbVar5 != null) {
                                            TLRPC.Photo photo = lqbVar5.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                tq5Var = tq5.h(u92Var3.C0.chat_photo.video_sizes.get(0), u92Var3.C0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.q0().n1(null, O0.photo.photo_big, null, tq5Var, null, null, null, 0, q92Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    q9d q9dVar = b222.photo;
                                    if (q9dVar != null && q9dVar.photo_big != null) {
                                        PhotoViewer.q0().U1(null, u92Var3, null);
                                        q9d q9dVar2 = b222.photo;
                                        int i102 = q9dVar2.dc_id;
                                        if (i102 != 0) {
                                            q9dVar2.photo_big.dc_id = i102;
                                        }
                                        PhotoViewer.q0().n1(null, b222.photo.photo_big, null, null, null, null, null, 0, q92Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 3:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", u92Var3.A0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            ig2 ig2Var = new ig2(bundle2);
                            ig2Var.J0(u92Var3.C0);
                            u92Var3.presentFragment(ig2Var);
                            break;
                        case 4:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("chat_id", u92Var3.A0);
                            bundle3.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            ig2 ig2Var2 = new ig2(bundle3);
                            ig2Var2.J0(u92Var3.C0);
                            u92Var3.presentFragment(ig2Var2);
                            break;
                        case 5:
                            u92Var3.presentFragment(new wv0(u92Var3.A0));
                            break;
                        case 6:
                            u92Var3.presentFragment(new mh1(-u92Var3.A0));
                            break;
                        case 7:
                            u92Var3.presentFragment(new vg1(u92Var3.B0));
                            break;
                        case 8:
                            u92Var3.presentFragment(t4b.l0(false, u92Var3.B0));
                            break;
                        case 9:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("bot_id", u92Var3.G0);
                            u92Var3.presentFragment(new yf1(bundle4));
                            break;
                        case 10:
                            u92Var3.presentFragment(new fc(u92Var3.G0));
                            break;
                        case 11:
                            j4h.u(view.getContext(), "https://t.me/BotFather?start=" + u92.l0(u92Var3.H0) + "-intro");
                            break;
                        case 12:
                            j4h.u(view.getContext(), "https://t.me/BotFather?start=" + u92.l0(u92Var3.H0) + "-commands");
                            break;
                        case 13:
                            u92Var3.u0();
                            break;
                        case 14:
                            j4h.u(view.getContext(), "https://t.me/BotFather?start=" + u92.l0(u92Var3.H0));
                            break;
                        case 15:
                            u92Var3.p0();
                            break;
                        case 16:
                            u92 u92Var4 = this.b;
                            sk.r(u92Var4, false, u92Var4.B0, null, false, true, true, false, new m92(u92Var4, (byte) 5));
                            break;
                        case 17:
                            if (pm.L1(u92Var3)) {
                                vg6 vg6Var = new vg6(4);
                                vg6Var.p0 = -u92Var3.A0;
                                lqb lqbVar6 = u92Var3.C0;
                                if (lqbVar6 != null) {
                                    xpb xpbVar = lqbVar6.location;
                                    if (xpbVar instanceof ypb) {
                                        vg6Var.L0 = (ypb) xpbVar;
                                    }
                                }
                                vg6Var.P0 = new m92(u92Var3, (byte) 7);
                                u92Var3.presentFragment(vg6Var);
                                break;
                            }
                            break;
                        case 18:
                            long j42 = u92Var3.A0;
                            rre rreVar72 = u92Var3.L;
                            ga2 ga2Var = new ga2(j42, rreVar72 != null && rreVar72.getVisibility() == 0);
                            lqb lqbVar7 = u92Var3.C0;
                            ga2Var.c0 = lqbVar7;
                            if (lqbVar7 != null) {
                                kxb kxbVar = lqbVar7.exported_invite;
                                if (kxbVar != null) {
                                    ga2Var.p0 = kxbVar;
                                } else {
                                    ga2Var.k0(false);
                                }
                            }
                            u92Var3.presentFragment(ga2Var);
                            break;
                        case 19:
                            ga2 ga2Var2 = new ga2(u92Var3.A0, false);
                            ga2Var2.u0 = true;
                            u92Var3.presentFragment(ga2Var2);
                            break;
                        case 20:
                            long j5 = u92Var3.A0;
                            wa2 wa2Var = new wa2(null);
                            wa2Var.w = new ArrayList();
                            wa2Var.S = false;
                            wa2Var.T = false;
                            wa2Var.I = j5;
                            iqb O02 = wa2Var.getMessagesController().O0(Long.valueOf(j5));
                            wa2Var.f = O02;
                            wa2Var.s = gd2.T(O02) && !wa2Var.f.megagroup;
                            wa2Var.h = u92Var3.C0;
                            u92Var3.presentFragment(wa2Var);
                            break;
                        case 21:
                            qo8 qo8Var = new qo8(u92Var3.A0);
                            qo8Var.s = new m92(u92Var3, b42);
                            u92Var3.presentFragment(qo8Var);
                            break;
                        case 22:
                            u92Var3.m0();
                            break;
                        case 23:
                            zf5 zf5Var = new zf5(-u92Var3.B0.id);
                            zf5Var.c = u92Var3.Q0;
                            zf5Var.p0 = u92Var3;
                            u92Var3.presentFragment(zf5Var);
                            break;
                        case 24:
                            Bundle bundle5 = new Bundle();
                            bundle5.putLong("chat_id", u92Var3.A0);
                            bundle5.putInt(TeXSymbolParser.TYPE_ATTR, (!(u92Var3.N0 || u92Var3.B0.gigagroup) || gd2.Y(u92Var3.B0)) ? 3 : 0);
                            ig2 ig2Var3 = new ig2(bundle5);
                            ig2Var3.J0(u92Var3.C0);
                            u92Var3.presentFragment(ig2Var3);
                            break;
                        default:
                            zn6 zn6Var = new zn6(u92Var3.A0, 0, 0L);
                            lqb lqbVar8 = u92Var3.C0;
                            zn6Var.t0(lqbVar8, lqbVar8.exported_invite);
                            u92Var3.presentFragment(zn6Var);
                            break;
                    }
                }
            });
            rre rreVar32 = new rre(context2);
            u92Var.v0 = rreVar32;
            bwe.Q(rreVar32, ave.L0(false), xveVar, bwe.M(i12));
            u92Var.v0.o(R.drawable.msg_bot, rf6.L0(2131753056), true);
            u92Var.W.addView(u92Var.v0, g2i.o(i2, -2));
            final byte b27 = 14;
            u92Var.v0.setOnClickListener(new View.OnClickListener(u92Var) { // from class: g92
                public final /* synthetic */ u92 b;

                {
                    this.b = u92Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b32 = b27;
                    tq5 tq5Var = null;
                    byte b42 = 4;
                    u92 u92Var3 = this.b;
                    switch (b32) {
                        case 0:
                            if (!gd2.V(u92Var3.B0)) {
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", u92Var3.A0);
                                qd2 qd2Var = new qd2(bundle);
                                lqb lqbVar42 = u92Var3.C0;
                                qd2Var.b = lqbVar42;
                                if (lqbVar42 != null) {
                                    if (qd2Var.a == null) {
                                        qd2Var.a = qd2Var.getMessagesController().O0(Long.valueOf(qd2Var.c));
                                    }
                                    qd2Var.d = new ArrayList();
                                    zsb zsbVar = lqbVar42.available_reactions;
                                    if (zsbVar instanceof atb) {
                                        qd2Var.w = (byte) 0;
                                    } else if (zsbVar instanceof btb) {
                                        qd2Var.w = (byte) 2;
                                    } else if (zsbVar instanceof ctb) {
                                        ctb ctbVar = (ctb) zsbVar;
                                        while (r9 < ctbVar.reactions.size()) {
                                            if (ctbVar.reactions.get(r9) instanceof vqc) {
                                                qd2Var.d.add(((vqc) ctbVar.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        qd2Var.w = (byte) 1;
                                    }
                                }
                                u92Var3.presentFragment(qd2Var);
                                break;
                            } else {
                                u92Var3.presentFragment(new f92(u92Var3.A0, u92Var3.C0));
                                break;
                            }
                        case 1:
                            Bundle h = dd8.h(9, "chatMode");
                            h.putLong("chat_id", u92Var3.A0);
                            h.putLong("welcome_messages_chat_id", u92Var3.A0);
                            u92Var3.presentFragment(new wu1(h));
                            break;
                        case 2:
                            q92 q92Var = u92Var3.V0;
                            long j32 = u92Var3.G0;
                            if (!u92Var3.s.g()) {
                                s8d b222 = j32 == 0 ? null : u92Var3.getMessagesController().b2(Long.valueOf(j32));
                                if (b222 == null) {
                                    iqb O0 = u92Var3.getMessagesController().O0(Long.valueOf(u92Var3.A0));
                                    wsb wsbVar = O0.photo;
                                    if (wsbVar != null && wsbVar.photo_big != null) {
                                        PhotoViewer.q0().U1(null, u92Var3, null);
                                        wsb wsbVar2 = O0.photo;
                                        int i92 = wsbVar2.dc_id;
                                        if (i92 != 0) {
                                            wsbVar2.photo_big.dc_id = i92;
                                        }
                                        lqb lqbVar5 = u92Var3.C0;
                                        if (lqbVar5 != null) {
                                            TLRPC.Photo photo = lqbVar5.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                tq5Var = tq5.h(u92Var3.C0.chat_photo.video_sizes.get(0), u92Var3.C0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.q0().n1(null, O0.photo.photo_big, null, tq5Var, null, null, null, 0, q92Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    q9d q9dVar = b222.photo;
                                    if (q9dVar != null && q9dVar.photo_big != null) {
                                        PhotoViewer.q0().U1(null, u92Var3, null);
                                        q9d q9dVar2 = b222.photo;
                                        int i102 = q9dVar2.dc_id;
                                        if (i102 != 0) {
                                            q9dVar2.photo_big.dc_id = i102;
                                        }
                                        PhotoViewer.q0().n1(null, b222.photo.photo_big, null, null, null, null, null, 0, q92Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 3:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", u92Var3.A0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            ig2 ig2Var = new ig2(bundle2);
                            ig2Var.J0(u92Var3.C0);
                            u92Var3.presentFragment(ig2Var);
                            break;
                        case 4:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("chat_id", u92Var3.A0);
                            bundle3.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            ig2 ig2Var2 = new ig2(bundle3);
                            ig2Var2.J0(u92Var3.C0);
                            u92Var3.presentFragment(ig2Var2);
                            break;
                        case 5:
                            u92Var3.presentFragment(new wv0(u92Var3.A0));
                            break;
                        case 6:
                            u92Var3.presentFragment(new mh1(-u92Var3.A0));
                            break;
                        case 7:
                            u92Var3.presentFragment(new vg1(u92Var3.B0));
                            break;
                        case 8:
                            u92Var3.presentFragment(t4b.l0(false, u92Var3.B0));
                            break;
                        case 9:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("bot_id", u92Var3.G0);
                            u92Var3.presentFragment(new yf1(bundle4));
                            break;
                        case 10:
                            u92Var3.presentFragment(new fc(u92Var3.G0));
                            break;
                        case 11:
                            j4h.u(view.getContext(), "https://t.me/BotFather?start=" + u92.l0(u92Var3.H0) + "-intro");
                            break;
                        case 12:
                            j4h.u(view.getContext(), "https://t.me/BotFather?start=" + u92.l0(u92Var3.H0) + "-commands");
                            break;
                        case 13:
                            u92Var3.u0();
                            break;
                        case 14:
                            j4h.u(view.getContext(), "https://t.me/BotFather?start=" + u92.l0(u92Var3.H0));
                            break;
                        case 15:
                            u92Var3.p0();
                            break;
                        case 16:
                            u92 u92Var4 = this.b;
                            sk.r(u92Var4, false, u92Var4.B0, null, false, true, true, false, new m92(u92Var4, (byte) 5));
                            break;
                        case 17:
                            if (pm.L1(u92Var3)) {
                                vg6 vg6Var = new vg6(4);
                                vg6Var.p0 = -u92Var3.A0;
                                lqb lqbVar6 = u92Var3.C0;
                                if (lqbVar6 != null) {
                                    xpb xpbVar = lqbVar6.location;
                                    if (xpbVar instanceof ypb) {
                                        vg6Var.L0 = (ypb) xpbVar;
                                    }
                                }
                                vg6Var.P0 = new m92(u92Var3, (byte) 7);
                                u92Var3.presentFragment(vg6Var);
                                break;
                            }
                            break;
                        case 18:
                            long j42 = u92Var3.A0;
                            rre rreVar72 = u92Var3.L;
                            ga2 ga2Var = new ga2(j42, rreVar72 != null && rreVar72.getVisibility() == 0);
                            lqb lqbVar7 = u92Var3.C0;
                            ga2Var.c0 = lqbVar7;
                            if (lqbVar7 != null) {
                                kxb kxbVar = lqbVar7.exported_invite;
                                if (kxbVar != null) {
                                    ga2Var.p0 = kxbVar;
                                } else {
                                    ga2Var.k0(false);
                                }
                            }
                            u92Var3.presentFragment(ga2Var);
                            break;
                        case 19:
                            ga2 ga2Var2 = new ga2(u92Var3.A0, false);
                            ga2Var2.u0 = true;
                            u92Var3.presentFragment(ga2Var2);
                            break;
                        case 20:
                            long j5 = u92Var3.A0;
                            wa2 wa2Var = new wa2(null);
                            wa2Var.w = new ArrayList();
                            wa2Var.S = false;
                            wa2Var.T = false;
                            wa2Var.I = j5;
                            iqb O02 = wa2Var.getMessagesController().O0(Long.valueOf(j5));
                            wa2Var.f = O02;
                            wa2Var.s = gd2.T(O02) && !wa2Var.f.megagroup;
                            wa2Var.h = u92Var3.C0;
                            u92Var3.presentFragment(wa2Var);
                            break;
                        case 21:
                            qo8 qo8Var = new qo8(u92Var3.A0);
                            qo8Var.s = new m92(u92Var3, b42);
                            u92Var3.presentFragment(qo8Var);
                            break;
                        case 22:
                            u92Var3.m0();
                            break;
                        case 23:
                            zf5 zf5Var = new zf5(-u92Var3.B0.id);
                            zf5Var.c = u92Var3.Q0;
                            zf5Var.p0 = u92Var3;
                            u92Var3.presentFragment(zf5Var);
                            break;
                        case 24:
                            Bundle bundle5 = new Bundle();
                            bundle5.putLong("chat_id", u92Var3.A0);
                            bundle5.putInt(TeXSymbolParser.TYPE_ATTR, (!(u92Var3.N0 || u92Var3.B0.gigagroup) || gd2.Y(u92Var3.B0)) ? 3 : 0);
                            ig2 ig2Var3 = new ig2(bundle5);
                            ig2Var3.J0(u92Var3.C0);
                            u92Var3.presentFragment(ig2Var3);
                            break;
                        default:
                            zn6 zn6Var = new zn6(u92Var3.A0, 0, 0L);
                            lqb lqbVar8 = u92Var3.C0;
                            zn6Var.t0(lqbVar8, lqbVar8.exported_invite);
                            u92Var3.presentFragment(zn6Var);
                            break;
                    }
                }
            });
        }
        iqb iqbVar7 = u92Var.B0;
        if (iqbVar7 != null) {
            if (!gd2.N(iqbVar7)) {
                u92Var.W.setVisibility(8);
                u92Var.K.setVisibility(8);
            }
            t1Var.addView(new iga(context2), g2i.o(i2, -2));
        } else if (u92Var.H0 != null) {
            u92Var.w0 = new hse(12, u92Var.resourceProvider, context2);
            String L03 = rf6.L0(2131752998);
            SpannableString valueOf = SpannableString.valueOf(L03);
            int indexOf = L03.indexOf("@BotFather");
            if (indexOf != i2) {
                valueOf.setSpan(new t92((byte) 0), indexOf, indexOf + 10, 33);
            }
            u92Var.w0.setText(valueOf);
            t1Var.addView(u92Var.w0, g2i.o(i2, -2));
            rre rreVar33 = new rre(context2);
            u92Var.y0 = rreVar33;
            rq9 L04 = ave.L0(true);
            xve M = bwe.M(i);
            int i13 = ave.c6;
            bwe.Q(rreVar33, L04, M, bwe.M(i13));
            u92Var.y0.o(R.drawable.menu_factcheck, rf6.L0(2131752872), false);
            rre rreVar34 = u92Var.y0;
            int i14 = ave.k6;
            rreVar34.g(i14, i14);
            t1Var.addView(u92Var.y0, g2i.o(i2, -2));
            final byte b28 = 15;
            u92Var.y0.setOnClickListener(new View.OnClickListener(u92Var) { // from class: g92
                public final /* synthetic */ u92 b;

                {
                    this.b = u92Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b32 = b28;
                    tq5 tq5Var = null;
                    byte b42 = 4;
                    u92 u92Var3 = this.b;
                    switch (b32) {
                        case 0:
                            if (!gd2.V(u92Var3.B0)) {
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", u92Var3.A0);
                                qd2 qd2Var = new qd2(bundle);
                                lqb lqbVar42 = u92Var3.C0;
                                qd2Var.b = lqbVar42;
                                if (lqbVar42 != null) {
                                    if (qd2Var.a == null) {
                                        qd2Var.a = qd2Var.getMessagesController().O0(Long.valueOf(qd2Var.c));
                                    }
                                    qd2Var.d = new ArrayList();
                                    zsb zsbVar = lqbVar42.available_reactions;
                                    if (zsbVar instanceof atb) {
                                        qd2Var.w = (byte) 0;
                                    } else if (zsbVar instanceof btb) {
                                        qd2Var.w = (byte) 2;
                                    } else if (zsbVar instanceof ctb) {
                                        ctb ctbVar = (ctb) zsbVar;
                                        while (r9 < ctbVar.reactions.size()) {
                                            if (ctbVar.reactions.get(r9) instanceof vqc) {
                                                qd2Var.d.add(((vqc) ctbVar.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        qd2Var.w = (byte) 1;
                                    }
                                }
                                u92Var3.presentFragment(qd2Var);
                                break;
                            } else {
                                u92Var3.presentFragment(new f92(u92Var3.A0, u92Var3.C0));
                                break;
                            }
                        case 1:
                            Bundle h = dd8.h(9, "chatMode");
                            h.putLong("chat_id", u92Var3.A0);
                            h.putLong("welcome_messages_chat_id", u92Var3.A0);
                            u92Var3.presentFragment(new wu1(h));
                            break;
                        case 2:
                            q92 q92Var = u92Var3.V0;
                            long j32 = u92Var3.G0;
                            if (!u92Var3.s.g()) {
                                s8d b222 = j32 == 0 ? null : u92Var3.getMessagesController().b2(Long.valueOf(j32));
                                if (b222 == null) {
                                    iqb O0 = u92Var3.getMessagesController().O0(Long.valueOf(u92Var3.A0));
                                    wsb wsbVar = O0.photo;
                                    if (wsbVar != null && wsbVar.photo_big != null) {
                                        PhotoViewer.q0().U1(null, u92Var3, null);
                                        wsb wsbVar2 = O0.photo;
                                        int i92 = wsbVar2.dc_id;
                                        if (i92 != 0) {
                                            wsbVar2.photo_big.dc_id = i92;
                                        }
                                        lqb lqbVar5 = u92Var3.C0;
                                        if (lqbVar5 != null) {
                                            TLRPC.Photo photo = lqbVar5.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                tq5Var = tq5.h(u92Var3.C0.chat_photo.video_sizes.get(0), u92Var3.C0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.q0().n1(null, O0.photo.photo_big, null, tq5Var, null, null, null, 0, q92Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    q9d q9dVar = b222.photo;
                                    if (q9dVar != null && q9dVar.photo_big != null) {
                                        PhotoViewer.q0().U1(null, u92Var3, null);
                                        q9d q9dVar2 = b222.photo;
                                        int i102 = q9dVar2.dc_id;
                                        if (i102 != 0) {
                                            q9dVar2.photo_big.dc_id = i102;
                                        }
                                        PhotoViewer.q0().n1(null, b222.photo.photo_big, null, null, null, null, null, 0, q92Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 3:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", u92Var3.A0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            ig2 ig2Var = new ig2(bundle2);
                            ig2Var.J0(u92Var3.C0);
                            u92Var3.presentFragment(ig2Var);
                            break;
                        case 4:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("chat_id", u92Var3.A0);
                            bundle3.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            ig2 ig2Var2 = new ig2(bundle3);
                            ig2Var2.J0(u92Var3.C0);
                            u92Var3.presentFragment(ig2Var2);
                            break;
                        case 5:
                            u92Var3.presentFragment(new wv0(u92Var3.A0));
                            break;
                        case 6:
                            u92Var3.presentFragment(new mh1(-u92Var3.A0));
                            break;
                        case 7:
                            u92Var3.presentFragment(new vg1(u92Var3.B0));
                            break;
                        case 8:
                            u92Var3.presentFragment(t4b.l0(false, u92Var3.B0));
                            break;
                        case 9:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("bot_id", u92Var3.G0);
                            u92Var3.presentFragment(new yf1(bundle4));
                            break;
                        case 10:
                            u92Var3.presentFragment(new fc(u92Var3.G0));
                            break;
                        case 11:
                            j4h.u(view.getContext(), "https://t.me/BotFather?start=" + u92.l0(u92Var3.H0) + "-intro");
                            break;
                        case 12:
                            j4h.u(view.getContext(), "https://t.me/BotFather?start=" + u92.l0(u92Var3.H0) + "-commands");
                            break;
                        case 13:
                            u92Var3.u0();
                            break;
                        case 14:
                            j4h.u(view.getContext(), "https://t.me/BotFather?start=" + u92.l0(u92Var3.H0));
                            break;
                        case 15:
                            u92Var3.p0();
                            break;
                        case 16:
                            u92 u92Var4 = this.b;
                            sk.r(u92Var4, false, u92Var4.B0, null, false, true, true, false, new m92(u92Var4, (byte) 5));
                            break;
                        case 17:
                            if (pm.L1(u92Var3)) {
                                vg6 vg6Var = new vg6(4);
                                vg6Var.p0 = -u92Var3.A0;
                                lqb lqbVar6 = u92Var3.C0;
                                if (lqbVar6 != null) {
                                    xpb xpbVar = lqbVar6.location;
                                    if (xpbVar instanceof ypb) {
                                        vg6Var.L0 = (ypb) xpbVar;
                                    }
                                }
                                vg6Var.P0 = new m92(u92Var3, (byte) 7);
                                u92Var3.presentFragment(vg6Var);
                                break;
                            }
                            break;
                        case 18:
                            long j42 = u92Var3.A0;
                            rre rreVar72 = u92Var3.L;
                            ga2 ga2Var = new ga2(j42, rreVar72 != null && rreVar72.getVisibility() == 0);
                            lqb lqbVar7 = u92Var3.C0;
                            ga2Var.c0 = lqbVar7;
                            if (lqbVar7 != null) {
                                kxb kxbVar = lqbVar7.exported_invite;
                                if (kxbVar != null) {
                                    ga2Var.p0 = kxbVar;
                                } else {
                                    ga2Var.k0(false);
                                }
                            }
                            u92Var3.presentFragment(ga2Var);
                            break;
                        case 19:
                            ga2 ga2Var2 = new ga2(u92Var3.A0, false);
                            ga2Var2.u0 = true;
                            u92Var3.presentFragment(ga2Var2);
                            break;
                        case 20:
                            long j5 = u92Var3.A0;
                            wa2 wa2Var = new wa2(null);
                            wa2Var.w = new ArrayList();
                            wa2Var.S = false;
                            wa2Var.T = false;
                            wa2Var.I = j5;
                            iqb O02 = wa2Var.getMessagesController().O0(Long.valueOf(j5));
                            wa2Var.f = O02;
                            wa2Var.s = gd2.T(O02) && !wa2Var.f.megagroup;
                            wa2Var.h = u92Var3.C0;
                            u92Var3.presentFragment(wa2Var);
                            break;
                        case 21:
                            qo8 qo8Var = new qo8(u92Var3.A0);
                            qo8Var.s = new m92(u92Var3, b42);
                            u92Var3.presentFragment(qo8Var);
                            break;
                        case 22:
                            u92Var3.m0();
                            break;
                        case 23:
                            zf5 zf5Var = new zf5(-u92Var3.B0.id);
                            zf5Var.c = u92Var3.Q0;
                            zf5Var.p0 = u92Var3;
                            u92Var3.presentFragment(zf5Var);
                            break;
                        case 24:
                            Bundle bundle5 = new Bundle();
                            bundle5.putLong("chat_id", u92Var3.A0);
                            bundle5.putInt(TeXSymbolParser.TYPE_ATTR, (!(u92Var3.N0 || u92Var3.B0.gigagroup) || gd2.Y(u92Var3.B0)) ? 3 : 0);
                            ig2 ig2Var3 = new ig2(bundle5);
                            ig2Var3.J0(u92Var3.C0);
                            u92Var3.presentFragment(ig2Var3);
                            break;
                        default:
                            zn6 zn6Var = new zn6(u92Var3.A0, 0, 0L);
                            lqb lqbVar8 = u92Var3.C0;
                            zn6Var.t0(lqbVar8, lqbVar8.exported_invite);
                            u92Var3.presentFragment(zn6Var);
                            break;
                    }
                }
            });
            hse hseVar2 = new hse(12, u92Var.resourceProvider, context2);
            u92Var.x0 = hseVar2;
            hseVar2.setFixedSize(12);
            t1Var.addView(u92Var.x0, g2i.o(i2, -2));
            rre rreVar35 = u92Var.y0;
            t8d t8dVar2 = u92Var.I0;
            rreVar35.setVisibility((t8dVar2 == null || (qlbVar2 = t8dVar2.bot_info) == null || qlbVar2.verifier_settings == null) ? 8 : 0);
            hse hseVar3 = u92Var.x0;
            t8d t8dVar3 = u92Var.I0;
            hseVar3.setVisibility((t8dVar3 == null || (qlbVar = t8dVar3.bot_info) == null || qlbVar.verifier_settings == null) ? 8 : 0);
            s8d s8dVar2 = u92Var.H0;
            if (s8dVar2.bot && s8dVar2.bot_can_edit) {
                LinearLayout linearLayout7 = new LinearLayout(context2);
                u92Var.X = linearLayout7;
                linearLayout7.setOrientation(1);
                t1Var.addView(u92Var.X, g2i.o(i2, -2));
                xi5 xi5Var = new xi5(context2);
                xi5Var.setText(rf6.L0(2131753067));
                u92Var.X.addView(xi5Var, g2i.o(i2, -2));
                rre rreVar36 = new rre(context2);
                u92Var.q0 = rreVar36;
                bwe.Q(rreVar36, ave.L0(false), xveVar, bwe.M(i13));
                u92Var.q0.setPrioritizeTitleOverValue(true);
                u92Var.X.addView(u92Var.q0, g2i.o(i2, -2));
                final qu0 g = qu0.g(u92Var.currentAccount);
                final byte b29 = 0;
                u92Var.q0.setOnClickListener(new View.OnClickListener(u92Var) { // from class: h92
                    public final /* synthetic */ u92 b;

                    {
                        this.b = u92Var;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b30 = b29;
                        qu0 qu0Var = g;
                        u92 u92Var3 = this.b;
                        switch (b30) {
                            case 0:
                                long j5 = u92Var3.G0;
                                if (qu0Var.h(j5, false) != null) {
                                    u92Var3.presentFragment(new gu0(1, j5));
                                    break;
                                }
                                break;
                            default:
                                long j6 = u92Var3.G0;
                                if (qu0Var.h(j6, false) != null) {
                                    u92Var3.presentFragment(new gu0(0, j6));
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
                            DecimalFormat decimalFormat = new DecimalFormat("#.##", decimalFormatSymbols);
                            decimalFormat.setMinimumFractionDigits(2);
                            decimalFormat.setMaximumFractionDigits(3);
                            decimalFormat.setGroupingUsed(false);
                            spannableStringBuilder.append((CharSequence) "TON ").append((CharSequence) decimalFormat.format(d));
                        }
                    }
                    u92Var.q0.s(rf6.L0(2131753065), spannableStringBuilder, R.drawable.outline_gram_24, true);
                } else {
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("x");
                    spannableStringBuilder2.setSpan(new je6(pm.M(30.0f), u92Var.q0.c), 0, spannableStringBuilder2.length(), 33);
                    u92Var.q0.s(rf6.L0(2131753065), spannableStringBuilder2, R.drawable.outline_gram_24, false);
                }
                u92Var.q0.setVisibility(g.b(j3) ? 0 : 8);
                rre rreVar37 = new rre(context2);
                u92Var.r0 = rreVar37;
                bwe.Q(rreVar37, ave.L0(false), null, bwe.M(i13));
                final byte b30 = 1;
                u92Var.r0.setPrioritizeTitleOverValue(true);
                u92Var.X.addView(u92Var.r0, g2i.o(-1, -2));
                u92Var.r0.setOnClickListener(new View.OnClickListener(u92Var) { // from class: h92
                    public final /* synthetic */ u92 b;

                    {
                        this.b = u92Var;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b302 = b30;
                        qu0 qu0Var = g;
                        u92 u92Var3 = this.b;
                        switch (b302) {
                            case 0:
                                long j5 = u92Var3.G0;
                                if (qu0Var.h(j5, false) != null) {
                                    u92Var3.presentFragment(new gu0(1, j5));
                                    break;
                                }
                                break;
                            default:
                                long j6 = u92Var3.G0;
                                if (qu0Var.h(j6, false) != null) {
                                    u92Var3.presentFragment(new gu0(0, j6));
                                    break;
                                }
                                break;
                        }
                    }
                });
                if (g.h(j3, false) != null) {
                    rre rreVar38 = u92Var.r0;
                    String L05 = rf6.L0(2131753066);
                    if (g.c(j3).amount <= 0) {
                        z = false;
                    } else {
                        z = false;
                        charSequence = n2b.j1(false, TextUtils.concat("XTR", n2b.Q0(g.c(j3), 0.85f, ' ')), 0.85f, null);
                    }
                    rreVar38.s(L05, charSequence, R.drawable.menu_premium_main, z);
                } else {
                    SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder("x");
                    spannableStringBuilder3.setSpan(new je6(pm.M(30.0f), u92Var.r0.c), 0, spannableStringBuilder3.length(), 33);
                    u92Var.r0.s(rf6.L0(2131753066), spannableStringBuilder3, R.drawable.menu_premium_main, false);
                }
                u92Var.r0.setVisibility(g.a(j3) ? 0 : 8);
                hse hseVar4 = new hse(12, u92Var.getResourceProvider(), context2);
                hseVar4.setFixedSize(12);
                num2 = num;
                i4 = R.id.fit_width_tag;
                hseVar4.setTag(R.id.fit_width_tag, num2);
                t1Var.addView(hseVar4, g2i.o(-1, 12));
                u92Var.X.setVisibility((u92Var.r0.getVisibility() == 0 || u92Var.q0.getVisibility() == 0) ? 0 : 8);
                iqbVar = u92Var.B0;
                if ((iqbVar == null && iqbVar.creator) || ((s8dVar = u92Var.H0) != null && s8dVar.bot && s8dVar.bot_can_edit)) {
                    if (iqbVar != null) {
                        j = iqbVar.linked_community_id;
                        j2 = -iqbVar.id;
                    } else {
                        s8d s8dVar3 = u92Var.H0;
                        j = s8dVar3.linked_community_id;
                        j2 = s8dVar3.id;
                    }
                    final long j5 = j2;
                    final long j6 = j;
                    final boolean z9 = u92Var.H0 != null;
                    if (j6 != 0) {
                        io2 io2Var = new io2(context2, u92Var.resourceProvider);
                        u92Var.l0 = io2Var;
                        io2Var.a(u92Var.currentAccount, u92Var.getMessagesController().O0(Long.valueOf(j6)));
                        io2 io2Var2 = u92Var.l0;
                        final byte b31 = 0;
                        rq9 L06 = ave.L0(false);
                        int i16 = ave.c6;
                        bwe.Q(io2Var2, L06, null, bwe.M(i16));
                        u92Var.l0.setOnClickListener(new View.OnClickListener(u92Var) { // from class: i92
                            public final /* synthetic */ u92 b;

                            {
                                this.b = u92Var;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                switch (b31) {
                                    case 0:
                                        u92 u92Var3 = this.b;
                                        gg7 messagesController = u92Var3.getMessagesController();
                                        long j7 = j6;
                                        if (!gd2.N(messagesController.O0(Long.valueOf(j7)))) {
                                            u92Var3.showDialog(new fp2(u92Var3, j7, null, null));
                                            break;
                                        } else {
                                            u92Var3.presentFragment(new go2(dd8.i(j7, "community_id")));
                                            break;
                                        }
                                    default:
                                        this.b.presentFragment(new zn2(dd8.i(j6, "dialog_id")));
                                        break;
                                }
                            }
                        });
                        t1Var.addView(u92Var.l0, g2i.o(-1, -2));
                        rre rreVar39 = new rre(context2);
                        u92Var.n0 = rreVar39;
                        rreVar39.o(R.drawable.outline_community_remove_24, rf6.L0(z9 ? 2131751807 : u92Var.N0 ? 2131751806 : 2131751805), false);
                        rre rreVar40 = u92Var.n0;
                        int i17 = ave.j7;
                        rreVar40.g(i17, i17);
                        bwe.Q(u92Var.n0, ave.L0(false), null, bwe.M(i16));
                        rre rreVar41 = u92Var.n0;
                        u92 u92Var3 = u92Var;
                        int i18 = i4;
                        u92Var2 = u92Var3;
                        f = -2.0f;
                        rreVar41.setOnClickListener(new View.OnClickListener() { // from class: j92
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                String M0 = rf6.M0(2131751838, null);
                                u92 u92Var4 = u92.this;
                                sk.s0(u92Var4, M0, rf6.M0(z9 ? 2131751840 : u92Var4.N0 ? 2131751839 : 2131751837, null), rf6.M0(2131745852, null), true, new s40(u92Var4, j5, j6, (byte) 2));
                            }
                        });
                        t1Var.addView(u92Var2.n0, g2i.o(-1, -2));
                        hse hseVar5 = new hse(12, u92Var2.getResourceProvider(), context2);
                        u92Var2.o0 = hseVar5;
                        hseVar5.setFixedSize(14);
                        u92Var2.o0.setTag(i18, num2);
                        t1Var.addView(u92Var2.o0, g2i.o(-1, 14));
                    } else {
                        u92Var2 = u92Var;
                        f = -2.0f;
                        rre rreVar42 = new rre(context2);
                        u92Var2.k0 = rreVar42;
                        rreVar42.g(ave.p6, ave.o6);
                        bwe.V(u92Var2.k0.getTextView(), ave.Rl);
                        bwe.Q(u92Var2.k0, ave.L0(false), null, bwe.M(ave.c6));
                        u92Var2.k0.o(R.drawable.msg_groups, rf6.L0(z9 ? 2131751904 : u92Var2.N0 ? 2131751902 : 2131751899), false);
                        final byte b32 = 1;
                        u92Var2.k0.setOnClickListener(new View.OnClickListener(u92Var2) { // from class: i92
                            public final /* synthetic */ u92 b;

                            {
                                this.b = u92Var2;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                switch (b32) {
                                    case 0:
                                        u92 u92Var32 = this.b;
                                        gg7 messagesController = u92Var32.getMessagesController();
                                        long j7 = j5;
                                        if (!gd2.N(messagesController.O0(Long.valueOf(j7)))) {
                                            u92Var32.showDialog(new fp2(u92Var32, j7, null, null));
                                            break;
                                        } else {
                                            u92Var32.presentFragment(new go2(dd8.i(j7, "community_id")));
                                            break;
                                        }
                                    default:
                                        this.b.presentFragment(new zn2(dd8.i(j5, "dialog_id")));
                                        break;
                                }
                            }
                        });
                        hse hseVar6 = new hse(12, u92Var2.resourceProvider, context2);
                        u92Var2.m0 = hseVar6;
                        hseVar6.setText(rf6.L0(z9 ? 2131751903 : u92Var2.N0 ? 2131751901 : 2131751898));
                        t1Var.addView(u92Var2.k0, g2i.o(-1, -2));
                        t1Var.addView(u92Var2.m0, g2i.o(-1, -2));
                    }
                } else {
                    u92Var2 = u92Var;
                    f = -2.0f;
                }
                iqbVar2 = u92Var2.B0;
                if (iqbVar2 != null && iqbVar2.creator) {
                    FrameLayout frameLayout3 = new FrameLayout(context2);
                    u92Var2.h0 = frameLayout3;
                    t1Var.addView(frameLayout3, g2i.o(-1, -2));
                    pte pteVar = new pte(context2);
                    u92Var2.i0 = pteVar;
                    bwe.X(pteVar.getTextView(), ave.j7, null);
                    bwe.Q(u92Var2.i0, ave.L0(false), null, bwe.M(ave.c6));
                    if (u92Var2.H0 == null) {
                        u92Var2.i0.b(rf6.L0(2131751489), false);
                    } else {
                        boolean z10 = u92Var2.N0;
                        pte pteVar2 = u92Var2.i0;
                        if (z10) {
                            pteVar2.b(rf6.L0(2131752355), false);
                        } else {
                            pteVar2.b(rf6.L0(2131751495), false);
                        }
                    }
                    u92Var2.h0.addView(u92Var2.i0, g2i.c(f, -1));
                    final byte b33 = 16;
                    u92Var2.i0.setOnClickListener(new View.OnClickListener(u92Var2) { // from class: g92
                        public final /* synthetic */ u92 b;

                        {
                            this.b = u92Var2;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b322 = b33;
                            tq5 tq5Var = null;
                            byte b42 = 4;
                            u92 u92Var32 = this.b;
                            switch (b322) {
                                case 0:
                                    if (!gd2.V(u92Var32.B0)) {
                                        Bundle bundle = new Bundle();
                                        bundle.putLong("chat_id", u92Var32.A0);
                                        qd2 qd2Var = new qd2(bundle);
                                        lqb lqbVar42 = u92Var32.C0;
                                        qd2Var.b = lqbVar42;
                                        if (lqbVar42 != null) {
                                            if (qd2Var.a == null) {
                                                qd2Var.a = qd2Var.getMessagesController().O0(Long.valueOf(qd2Var.c));
                                            }
                                            qd2Var.d = new ArrayList();
                                            zsb zsbVar = lqbVar42.available_reactions;
                                            if (zsbVar instanceof atb) {
                                                qd2Var.w = (byte) 0;
                                            } else if (zsbVar instanceof btb) {
                                                qd2Var.w = (byte) 2;
                                            } else if (zsbVar instanceof ctb) {
                                                ctb ctbVar = (ctb) zsbVar;
                                                while (r9 < ctbVar.reactions.size()) {
                                                    if (ctbVar.reactions.get(r9) instanceof vqc) {
                                                        qd2Var.d.add(((vqc) ctbVar.reactions.get(r9)).emoticon);
                                                    }
                                                    r9++;
                                                }
                                                qd2Var.w = (byte) 1;
                                            }
                                        }
                                        u92Var32.presentFragment(qd2Var);
                                        break;
                                    } else {
                                        u92Var32.presentFragment(new f92(u92Var32.A0, u92Var32.C0));
                                        break;
                                    }
                                case 1:
                                    Bundle h = dd8.h(9, "chatMode");
                                    h.putLong("chat_id", u92Var32.A0);
                                    h.putLong("welcome_messages_chat_id", u92Var32.A0);
                                    u92Var32.presentFragment(new wu1(h));
                                    break;
                                case 2:
                                    q92 q92Var = u92Var32.V0;
                                    long j32 = u92Var32.G0;
                                    if (!u92Var32.s.g()) {
                                        s8d b222 = j32 == 0 ? null : u92Var32.getMessagesController().b2(Long.valueOf(j32));
                                        if (b222 == null) {
                                            iqb O0 = u92Var32.getMessagesController().O0(Long.valueOf(u92Var32.A0));
                                            wsb wsbVar = O0.photo;
                                            if (wsbVar != null && wsbVar.photo_big != null) {
                                                PhotoViewer.q0().U1(null, u92Var32, null);
                                                wsb wsbVar2 = O0.photo;
                                                int i92 = wsbVar2.dc_id;
                                                if (i92 != 0) {
                                                    wsbVar2.photo_big.dc_id = i92;
                                                }
                                                lqb lqbVar5 = u92Var32.C0;
                                                if (lqbVar5 != null) {
                                                    TLRPC.Photo photo = lqbVar5.chat_photo;
                                                    if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                        tq5Var = tq5.h(u92Var32.C0.chat_photo.video_sizes.get(0), u92Var32.C0.chat_photo);
                                                    }
                                                }
                                                PhotoViewer.q0().n1(null, O0.photo.photo_big, null, tq5Var, null, null, null, 0, q92Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        } else {
                                            q9d q9dVar = b222.photo;
                                            if (q9dVar != null && q9dVar.photo_big != null) {
                                                PhotoViewer.q0().U1(null, u92Var32, null);
                                                q9d q9dVar2 = b222.photo;
                                                int i102 = q9dVar2.dc_id;
                                                if (i102 != 0) {
                                                    q9dVar2.photo_big.dc_id = i102;
                                                }
                                                PhotoViewer.q0().n1(null, b222.photo.photo_big, null, null, null, null, null, 0, q92Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        }
                                    }
                                    break;
                                case 3:
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putLong("chat_id", u92Var32.A0);
                                    bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                    ig2 ig2Var = new ig2(bundle2);
                                    ig2Var.J0(u92Var32.C0);
                                    u92Var32.presentFragment(ig2Var);
                                    break;
                                case 4:
                                    Bundle bundle3 = new Bundle();
                                    bundle3.putLong("chat_id", u92Var32.A0);
                                    bundle3.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                    ig2 ig2Var2 = new ig2(bundle3);
                                    ig2Var2.J0(u92Var32.C0);
                                    u92Var32.presentFragment(ig2Var2);
                                    break;
                                case 5:
                                    u92Var32.presentFragment(new wv0(u92Var32.A0));
                                    break;
                                case 6:
                                    u92Var32.presentFragment(new mh1(-u92Var32.A0));
                                    break;
                                case 7:
                                    u92Var32.presentFragment(new vg1(u92Var32.B0));
                                    break;
                                case 8:
                                    u92Var32.presentFragment(t4b.l0(false, u92Var32.B0));
                                    break;
                                case 9:
                                    Bundle bundle4 = new Bundle();
                                    bundle4.putLong("bot_id", u92Var32.G0);
                                    u92Var32.presentFragment(new yf1(bundle4));
                                    break;
                                case 10:
                                    u92Var32.presentFragment(new fc(u92Var32.G0));
                                    break;
                                case 11:
                                    j4h.u(view.getContext(), "https://t.me/BotFather?start=" + u92.l0(u92Var32.H0) + "-intro");
                                    break;
                                case 12:
                                    j4h.u(view.getContext(), "https://t.me/BotFather?start=" + u92.l0(u92Var32.H0) + "-commands");
                                    break;
                                case 13:
                                    u92Var32.u0();
                                    break;
                                case 14:
                                    j4h.u(view.getContext(), "https://t.me/BotFather?start=" + u92.l0(u92Var32.H0));
                                    break;
                                case 15:
                                    u92Var32.p0();
                                    break;
                                case 16:
                                    u92 u92Var4 = this.b;
                                    sk.r(u92Var4, false, u92Var4.B0, null, false, true, true, false, new m92(u92Var4, (byte) 5));
                                    break;
                                case 17:
                                    if (pm.L1(u92Var32)) {
                                        vg6 vg6Var = new vg6(4);
                                        vg6Var.p0 = -u92Var32.A0;
                                        lqb lqbVar6 = u92Var32.C0;
                                        if (lqbVar6 != null) {
                                            xpb xpbVar = lqbVar6.location;
                                            if (xpbVar instanceof ypb) {
                                                vg6Var.L0 = (ypb) xpbVar;
                                            }
                                        }
                                        vg6Var.P0 = new m92(u92Var32, (byte) 7);
                                        u92Var32.presentFragment(vg6Var);
                                        break;
                                    }
                                    break;
                                case 18:
                                    long j42 = u92Var32.A0;
                                    rre rreVar72 = u92Var32.L;
                                    ga2 ga2Var = new ga2(j42, rreVar72 != null && rreVar72.getVisibility() == 0);
                                    lqb lqbVar7 = u92Var32.C0;
                                    ga2Var.c0 = lqbVar7;
                                    if (lqbVar7 != null) {
                                        kxb kxbVar = lqbVar7.exported_invite;
                                        if (kxbVar != null) {
                                            ga2Var.p0 = kxbVar;
                                        } else {
                                            ga2Var.k0(false);
                                        }
                                    }
                                    u92Var32.presentFragment(ga2Var);
                                    break;
                                case 19:
                                    ga2 ga2Var2 = new ga2(u92Var32.A0, false);
                                    ga2Var2.u0 = true;
                                    u92Var32.presentFragment(ga2Var2);
                                    break;
                                case 20:
                                    long j52 = u92Var32.A0;
                                    wa2 wa2Var = new wa2(null);
                                    wa2Var.w = new ArrayList();
                                    wa2Var.S = false;
                                    wa2Var.T = false;
                                    wa2Var.I = j52;
                                    iqb O02 = wa2Var.getMessagesController().O0(Long.valueOf(j52));
                                    wa2Var.f = O02;
                                    wa2Var.s = gd2.T(O02) && !wa2Var.f.megagroup;
                                    wa2Var.h = u92Var32.C0;
                                    u92Var32.presentFragment(wa2Var);
                                    break;
                                case 21:
                                    qo8 qo8Var = new qo8(u92Var32.A0);
                                    qo8Var.s = new m92(u92Var32, b42);
                                    u92Var32.presentFragment(qo8Var);
                                    break;
                                case 22:
                                    u92Var32.m0();
                                    break;
                                case 23:
                                    zf5 zf5Var = new zf5(-u92Var32.B0.id);
                                    zf5Var.c = u92Var32.Q0;
                                    zf5Var.p0 = u92Var32;
                                    u92Var32.presentFragment(zf5Var);
                                    break;
                                case 24:
                                    Bundle bundle5 = new Bundle();
                                    bundle5.putLong("chat_id", u92Var32.A0);
                                    bundle5.putInt(TeXSymbolParser.TYPE_ATTR, (!(u92Var32.N0 || u92Var32.B0.gigagroup) || gd2.Y(u92Var32.B0)) ? 3 : 0);
                                    ig2 ig2Var3 = new ig2(bundle5);
                                    ig2Var3.J0(u92Var32.C0);
                                    u92Var32.presentFragment(ig2Var3);
                                    break;
                                default:
                                    zn6 zn6Var = new zn6(u92Var32.A0, 0, 0L);
                                    lqb lqbVar8 = u92Var32.C0;
                                    zn6Var.t0(lqbVar8, lqbVar8.exported_invite);
                                    u92Var32.presentFragment(zn6Var);
                                    break;
                            }
                        }
                    });
                    t1Var.addView(new iga(context2), g2i.o(-1, -2));
                }
                UndoView undoView = new UndoView(context2);
                u92Var2.c = undoView;
                oz0Var.addView(undoView, g2i.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
                jw3 jw3Var6 = u92Var2.w;
                s8d s8dVar4 = u92Var2.H0;
                jw3Var6.setText(wx3.l(s8dVar4 == null ? uv2.n(s8dVar4) : u92Var2.B0.title, u92Var2.w.getEditText().getPaint().getFontMetricsInt(), true));
                jw3 jw3Var7 = u92Var2.w;
                jw3Var7.setSelection(jw3Var7.p());
                lqbVar = u92Var2.C0;
                if (lqbVar == null) {
                    u92Var2.I.setText(lqbVar.about);
                } else {
                    t8d t8dVar4 = u92Var2.I0;
                    if (t8dVar4 != null) {
                        u92Var2.I.setText(t8dVar4.about);
                    }
                }
                u92Var2.w0();
                u92Var2.B0(true, false);
                return u92Var2.fragmentView;
            }
        }
        num2 = num;
        i4 = R.id.fit_width_tag;
        iqbVar = u92Var.B0;
        if (iqbVar == null) {
        }
        u92Var2 = u92Var;
        f = -2.0f;
        iqbVar2 = u92Var2.B0;
        if (iqbVar2 != null) {
            FrameLayout frameLayout32 = new FrameLayout(context2);
            u92Var2.h0 = frameLayout32;
            t1Var.addView(frameLayout32, g2i.o(-1, -2));
            pte pteVar3 = new pte(context2);
            u92Var2.i0 = pteVar3;
            bwe.X(pteVar3.getTextView(), ave.j7, null);
            bwe.Q(u92Var2.i0, ave.L0(false), null, bwe.M(ave.c6));
            if (u92Var2.H0 == null) {
            }
            u92Var2.h0.addView(u92Var2.i0, g2i.c(f, -1));
            final byte b332 = 16;
            u92Var2.i0.setOnClickListener(new View.OnClickListener(u92Var2) { // from class: g92
                public final /* synthetic */ u92 b;

                {
                    this.b = u92Var2;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b322 = b332;
                    tq5 tq5Var = null;
                    byte b42 = 4;
                    u92 u92Var32 = this.b;
                    switch (b322) {
                        case 0:
                            if (!gd2.V(u92Var32.B0)) {
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", u92Var32.A0);
                                qd2 qd2Var = new qd2(bundle);
                                lqb lqbVar42 = u92Var32.C0;
                                qd2Var.b = lqbVar42;
                                if (lqbVar42 != null) {
                                    if (qd2Var.a == null) {
                                        qd2Var.a = qd2Var.getMessagesController().O0(Long.valueOf(qd2Var.c));
                                    }
                                    qd2Var.d = new ArrayList();
                                    zsb zsbVar = lqbVar42.available_reactions;
                                    if (zsbVar instanceof atb) {
                                        qd2Var.w = (byte) 0;
                                    } else if (zsbVar instanceof btb) {
                                        qd2Var.w = (byte) 2;
                                    } else if (zsbVar instanceof ctb) {
                                        ctb ctbVar = (ctb) zsbVar;
                                        while (r9 < ctbVar.reactions.size()) {
                                            if (ctbVar.reactions.get(r9) instanceof vqc) {
                                                qd2Var.d.add(((vqc) ctbVar.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        qd2Var.w = (byte) 1;
                                    }
                                }
                                u92Var32.presentFragment(qd2Var);
                                break;
                            } else {
                                u92Var32.presentFragment(new f92(u92Var32.A0, u92Var32.C0));
                                break;
                            }
                        case 1:
                            Bundle h = dd8.h(9, "chatMode");
                            h.putLong("chat_id", u92Var32.A0);
                            h.putLong("welcome_messages_chat_id", u92Var32.A0);
                            u92Var32.presentFragment(new wu1(h));
                            break;
                        case 2:
                            q92 q92Var = u92Var32.V0;
                            long j32 = u92Var32.G0;
                            if (!u92Var32.s.g()) {
                                s8d b222 = j32 == 0 ? null : u92Var32.getMessagesController().b2(Long.valueOf(j32));
                                if (b222 == null) {
                                    iqb O0 = u92Var32.getMessagesController().O0(Long.valueOf(u92Var32.A0));
                                    wsb wsbVar = O0.photo;
                                    if (wsbVar != null && wsbVar.photo_big != null) {
                                        PhotoViewer.q0().U1(null, u92Var32, null);
                                        wsb wsbVar2 = O0.photo;
                                        int i92 = wsbVar2.dc_id;
                                        if (i92 != 0) {
                                            wsbVar2.photo_big.dc_id = i92;
                                        }
                                        lqb lqbVar5 = u92Var32.C0;
                                        if (lqbVar5 != null) {
                                            TLRPC.Photo photo = lqbVar5.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                tq5Var = tq5.h(u92Var32.C0.chat_photo.video_sizes.get(0), u92Var32.C0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.q0().n1(null, O0.photo.photo_big, null, tq5Var, null, null, null, 0, q92Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    q9d q9dVar = b222.photo;
                                    if (q9dVar != null && q9dVar.photo_big != null) {
                                        PhotoViewer.q0().U1(null, u92Var32, null);
                                        q9d q9dVar2 = b222.photo;
                                        int i102 = q9dVar2.dc_id;
                                        if (i102 != 0) {
                                            q9dVar2.photo_big.dc_id = i102;
                                        }
                                        PhotoViewer.q0().n1(null, b222.photo.photo_big, null, null, null, null, null, 0, q92Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 3:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", u92Var32.A0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            ig2 ig2Var = new ig2(bundle2);
                            ig2Var.J0(u92Var32.C0);
                            u92Var32.presentFragment(ig2Var);
                            break;
                        case 4:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("chat_id", u92Var32.A0);
                            bundle3.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            ig2 ig2Var2 = new ig2(bundle3);
                            ig2Var2.J0(u92Var32.C0);
                            u92Var32.presentFragment(ig2Var2);
                            break;
                        case 5:
                            u92Var32.presentFragment(new wv0(u92Var32.A0));
                            break;
                        case 6:
                            u92Var32.presentFragment(new mh1(-u92Var32.A0));
                            break;
                        case 7:
                            u92Var32.presentFragment(new vg1(u92Var32.B0));
                            break;
                        case 8:
                            u92Var32.presentFragment(t4b.l0(false, u92Var32.B0));
                            break;
                        case 9:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("bot_id", u92Var32.G0);
                            u92Var32.presentFragment(new yf1(bundle4));
                            break;
                        case 10:
                            u92Var32.presentFragment(new fc(u92Var32.G0));
                            break;
                        case 11:
                            j4h.u(view.getContext(), "https://t.me/BotFather?start=" + u92.l0(u92Var32.H0) + "-intro");
                            break;
                        case 12:
                            j4h.u(view.getContext(), "https://t.me/BotFather?start=" + u92.l0(u92Var32.H0) + "-commands");
                            break;
                        case 13:
                            u92Var32.u0();
                            break;
                        case 14:
                            j4h.u(view.getContext(), "https://t.me/BotFather?start=" + u92.l0(u92Var32.H0));
                            break;
                        case 15:
                            u92Var32.p0();
                            break;
                        case 16:
                            u92 u92Var4 = this.b;
                            sk.r(u92Var4, false, u92Var4.B0, null, false, true, true, false, new m92(u92Var4, (byte) 5));
                            break;
                        case 17:
                            if (pm.L1(u92Var32)) {
                                vg6 vg6Var = new vg6(4);
                                vg6Var.p0 = -u92Var32.A0;
                                lqb lqbVar6 = u92Var32.C0;
                                if (lqbVar6 != null) {
                                    xpb xpbVar = lqbVar6.location;
                                    if (xpbVar instanceof ypb) {
                                        vg6Var.L0 = (ypb) xpbVar;
                                    }
                                }
                                vg6Var.P0 = new m92(u92Var32, (byte) 7);
                                u92Var32.presentFragment(vg6Var);
                                break;
                            }
                            break;
                        case 18:
                            long j42 = u92Var32.A0;
                            rre rreVar72 = u92Var32.L;
                            ga2 ga2Var = new ga2(j42, rreVar72 != null && rreVar72.getVisibility() == 0);
                            lqb lqbVar7 = u92Var32.C0;
                            ga2Var.c0 = lqbVar7;
                            if (lqbVar7 != null) {
                                kxb kxbVar = lqbVar7.exported_invite;
                                if (kxbVar != null) {
                                    ga2Var.p0 = kxbVar;
                                } else {
                                    ga2Var.k0(false);
                                }
                            }
                            u92Var32.presentFragment(ga2Var);
                            break;
                        case 19:
                            ga2 ga2Var2 = new ga2(u92Var32.A0, false);
                            ga2Var2.u0 = true;
                            u92Var32.presentFragment(ga2Var2);
                            break;
                        case 20:
                            long j52 = u92Var32.A0;
                            wa2 wa2Var = new wa2(null);
                            wa2Var.w = new ArrayList();
                            wa2Var.S = false;
                            wa2Var.T = false;
                            wa2Var.I = j52;
                            iqb O02 = wa2Var.getMessagesController().O0(Long.valueOf(j52));
                            wa2Var.f = O02;
                            wa2Var.s = gd2.T(O02) && !wa2Var.f.megagroup;
                            wa2Var.h = u92Var32.C0;
                            u92Var32.presentFragment(wa2Var);
                            break;
                        case 21:
                            qo8 qo8Var = new qo8(u92Var32.A0);
                            qo8Var.s = new m92(u92Var32, b42);
                            u92Var32.presentFragment(qo8Var);
                            break;
                        case 22:
                            u92Var32.m0();
                            break;
                        case 23:
                            zf5 zf5Var = new zf5(-u92Var32.B0.id);
                            zf5Var.c = u92Var32.Q0;
                            zf5Var.p0 = u92Var32;
                            u92Var32.presentFragment(zf5Var);
                            break;
                        case 24:
                            Bundle bundle5 = new Bundle();
                            bundle5.putLong("chat_id", u92Var32.A0);
                            bundle5.putInt(TeXSymbolParser.TYPE_ATTR, (!(u92Var32.N0 || u92Var32.B0.gigagroup) || gd2.Y(u92Var32.B0)) ? 3 : 0);
                            ig2 ig2Var3 = new ig2(bundle5);
                            ig2Var3.J0(u92Var32.C0);
                            u92Var32.presentFragment(ig2Var3);
                            break;
                        default:
                            zn6 zn6Var = new zn6(u92Var32.A0, 0, 0L);
                            lqb lqbVar8 = u92Var32.C0;
                            zn6Var.t0(lqbVar8, lqbVar8.exported_invite);
                            u92Var32.presentFragment(zn6Var);
                            break;
                    }
                }
            });
            t1Var.addView(new iga(context2), g2i.o(-1, -2));
        }
        UndoView undoView2 = new UndoView(context2);
        u92Var2.c = undoView2;
        oz0Var.addView(undoView2, g2i.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
        jw3 jw3Var62 = u92Var2.w;
        s8d s8dVar42 = u92Var2.H0;
        jw3Var62.setText(wx3.l(s8dVar42 == null ? uv2.n(s8dVar42) : u92Var2.B0.title, u92Var2.w.getEditText().getPaint().getFontMetricsInt(), true));
        jw3 jw3Var72 = u92Var2.w;
        jw3Var72.setSelection(jw3Var72.p());
        lqbVar = u92Var2.C0;
        if (lqbVar == null) {
        }
        u92Var2.w0();
        u92Var2.B0(true, false);
        return u92Var2.fragmentView;
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x0056, code lost:
    
        if (java.lang.Math.max(r13 == null ? 0 : r13.participants_count, r12.B0.participants_count) >= getMessagesController().r4.G1.f()) goto L26;
     */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006b  */
    @Override // ss7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TLRPC.TL_chatBannedRights tL_chatBannedRights;
        TLRPC.TL_chatBannedRights tL_chatBannedRights2;
        boolean z;
        rre rreVar;
        EditTextBoldCursor editTextBoldCursor;
        int i3 = ws7.V;
        boolean z2 = true;
        long j = this.G0;
        int i4 = 0;
        if (i == i3) {
            lqb lqbVar = (lqb) objArr[0];
            if (lqbVar.id == this.A0) {
                if (this.C0 == null && (editTextBoldCursor = this.I) != null) {
                    editTextBoldCursor.setText(lqbVar.about);
                }
                boolean z3 = this.C0 == null;
                this.C0 = lqbVar;
                k0();
                if (j != 0) {
                    this.K0 = false;
                } else {
                    if (!this.J0) {
                        lqb lqbVar2 = this.C0;
                    }
                    lqb lqbVar3 = this.C0;
                    if (lqbVar3 == null || lqbVar3.linked_chat_id == 0) {
                        z = true;
                        this.K0 = z;
                        rreVar = this.V;
                        if (rreVar != null) {
                            rreVar.getCheckBox().setIcon(this.K0 ? 0 : R.drawable.permission_locked);
                        }
                    }
                    z = false;
                    this.K0 = z;
                    rreVar = this.V;
                    if (rreVar != null) {
                    }
                }
                if (gd2.T(this.B0) && !this.C0.hidden_prehistory) {
                    z2 = false;
                }
                this.O0 = z2;
                B0(false, false);
                if (z3) {
                    t0();
                    return;
                }
                return;
            }
            return;
        }
        if (i == ws7.A5) {
            long longValue = ((Long) objArr[0]).longValue();
            boolean booleanValue = ((Boolean) objArr[1]).booleanValue();
            boolean booleanValue2 = ((Boolean) objArr[2]).booleanValue();
            if (this.A0 == longValue) {
                this.J0 = booleanValue;
                this.L0 = booleanValue2;
                if (objArr.length > 3) {
                    this.M0 = ((Boolean) objArr[3]).booleanValue();
                }
                rre rreVar2 = this.V;
                if (rreVar2 != null) {
                    rreVar2.setChecked(this.J0);
                    return;
                }
                return;
            }
            return;
        }
        if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i5 = gg7.A5;
            if ((intValue & 2) != 0) {
                w0();
            }
            if ((intValue & 1) != 0) {
                D0();
                return;
            }
            return;
        }
        if (i == ws7.d1) {
            iqb iqbVar = (iqb) objArr[0];
            if (iqbVar == null || iqbVar.id != this.A0) {
                return;
            }
            jqb jqbVar = this.D0;
            if ((jqbVar == null || jqbVar.equals(iqbVar.admin_rights)) && (((tL_chatBannedRights = this.E0) == null || tL_chatBannedRights.equals(iqbVar.banned_rights)) && ((tL_chatBannedRights2 = this.F0) == null || tL_chatBannedRights2.equals(iqbVar.default_banned_rights)))) {
                return;
            }
            fo5 fo5Var = this.parentLayout;
            if (fo5Var == null || fo5Var.getLastFragment() != this) {
                removeSelfFromStack();
                return;
            } else {
                finishFragment();
                return;
            }
        }
        if (i == ws7.g5) {
            long longValue2 = ((Long) objArr[0]).longValue();
            if (longValue2 == this.A0) {
                lqb P0 = getMessagesController().P0(longValue2);
                this.C0 = P0;
                if (P0 != null) {
                    this.P0 = P0.available_reactions;
                }
                E0(true);
                return;
            }
            return;
        }
        if (i != ws7.I3) {
            if (i == ws7.G0) {
                if (((Long) objArr[0]).longValue() == j) {
                    y0(getMessagesController().c2(j));
                    return;
                }
                return;
            } else {
                if (i == ws7.S3) {
                    ((Long) objArr[0]).getClass();
                    return;
                }
                if (i == ws7.A1 && (-this.A0) == ((Long) objArr[0]).longValue()) {
                    fo5 fo5Var2 = this.parentLayout;
                    if (fo5Var2 == null || fo5Var2.getLastFragment() != this) {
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
                qu0 g = qu0.g(this.currentAccount);
                this.r0.setVisibility(g.a(j) ? 0 : 8);
                this.r0.w(n2b.j1(false, TextUtils.concat("XTR", n2b.P0(g.c(j), 0.8f, ' ')), 0.85f, null), true);
                rre rreVar3 = this.p0;
                if (rreVar3 != null) {
                    rreVar3.setNeedDivider(g.a(j) || g.b(j));
                }
                this.X.setVisibility((this.r0.getVisibility() == 0 || this.q0.getVisibility() == 0) ? 0 : 8);
            }
            if (this.q0 != null) {
                qu0 g2 = qu0.g(this.currentAccount);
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
                rre rreVar4 = this.p0;
                if (rreVar4 != null) {
                    if (!g2.a(j) && !g2.b(j)) {
                        z2 = false;
                    }
                    rreVar4.setNeedDivider(z2);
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

    @Override // gr5
    public final boolean e() {
        return true;
    }

    @Override // gr5
    public final li8 getCloseIntoObject() {
        return null;
    }

    @Override // gr5
    public final String getInitialSearchString() {
        return this.w.getText().toString();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final l2a getScrollViewForSimpleGlass() {
        return this.y;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        r92 r92Var = this.g0;
        int i = ave.c6;
        arrayList.add(new dwe(r92Var, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, i));
        arrayList.add(new dwe(this.g0, 4, new Class[]{rre.class}, new String[]{"textView"}, (Drawable[]) null, (cwe) null, ave.o6));
        arrayList.add(new dwe(this.g0, 0, new Class[]{rre.class}, new String[]{"imageView"}, (Drawable[]) null, (cwe) null, ave.p6));
        arrayList.add(new dwe(this.Y, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, i));
        arrayList.add(new dwe(this.b0, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, i));
        arrayList.add(new dwe(this.a0, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, i));
        rre rreVar = this.Z;
        if (rreVar != null) {
            arrayList.add(new dwe(rreVar, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, i));
        }
        arrayList.add(new dwe(this.c0, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, i));
        arrayList.add(new dwe(this.d0, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, i));
        arrayList.add(new dwe(this.M, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, i));
        arrayList.add(new dwe(this.S, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, i));
        arrayList.add(new dwe(this.L, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, i));
        arrayList.add(new dwe(this.w, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.e6));
        arrayList.add(new dwe(this.w, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.f6));
        LinearLayout linearLayout = this.H;
        int i2 = ave.X5;
        arrayList.add(new dwe(linearLayout, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, i2));
        arrayList.add(new dwe(this.J, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, i2));
        arrayList.add(new dwe(this.h0, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, i2));
        arrayList.add(new dwe((View) null, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, i2));
        arrayList.add(new dwe(this.W, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, i2));
        arrayList.add(new dwe(this.i0, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, i));
        arrayList.add(new dwe(this.i0, 4, new Class[]{pte.class}, new String[]{"textView"}, (Drawable[]) null, (cwe) null, ave.j7));
        arrayList.add(new dwe((View) null, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, i));
        arrayList.add(new dwe(this.T, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, i));
        rre rreVar2 = this.P;
        if (rreVar2 != null) {
            arrayList.add(new dwe(rreVar2, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, i));
        }
        rre rreVar3 = this.f0;
        if (rreVar3 != null) {
            arrayList.add(new dwe(rreVar3, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, i));
        }
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final boolean j0(boolean z) {
        jw3 jw3Var;
        EditTextBoldCursor editTextBoldCursor;
        String str;
        EditTextBoldCursor editTextBoldCursor2;
        String str2;
        byte b = 1;
        byte b2 = 0;
        String str3 = "";
        if (this.G0 != 0) {
            t8d t8dVar = this.I0;
            if (t8dVar != null && (str2 = t8dVar.about) != null) {
                str3 = str2;
            }
            jw3 jw3Var2 = this.w;
            if ((jw3Var2 != null && !this.H0.first_name.equals(jw3Var2.getText().toString())) || ((editTextBoldCursor2 = this.I) != null && !str3.equals(editTextBoldCursor2.getText().toString()))) {
                if (z) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    String M0 = rf6.M0(2131743139, null);
                    bf bfVar = alertDialog$Builder.a;
                    bfVar.V = M0;
                    bfVar.X = rf6.M0(2131752926, null);
                    alertDialog$Builder.j(rf6.M0(2131754169, null), new m92(this, b2));
                    alertDialog$Builder.g(rf6.M0(2131747112, null), new m92(this, b));
                    showDialog(bfVar);
                    return false;
                }
                return false;
            }
            return true;
        }
        lqb lqbVar = this.C0;
        if (lqbVar != null && (str = lqbVar.about) != null) {
            str3 = str;
        }
        if ((lqbVar != null && gd2.T(this.B0) && this.C0.hidden_prehistory != this.O0) || (((jw3Var = this.w) != null && !this.B0.title.equals(jw3Var.getText().toString())) || (((editTextBoldCursor = this.I) != null && !str3.equals(editTextBoldCursor.getText().toString())) || this.J0 != this.B0.forum))) {
            if (z) {
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
                String M02 = rf6.M0(2131743139, "UserRestrictionsApplyChanges");
                bf bfVar2 = alertDialog$Builder2.a;
                bfVar2.V = M02;
                if (this.N0) {
                    bfVar2.X = rf6.M0(2131752230, "ChannelSettingsChangedAlert");
                } else {
                    bfVar2.X = rf6.M0(2131749043, "GroupSettingsChangedAlert");
                }
                alertDialog$Builder2.j(rf6.M0(2131754169, "ApplyTheme"), new m92(this, (byte) 2));
                alertDialog$Builder2.g(rf6.M0(2131747112, "PassportDiscard"), new m92(this, (byte) 3));
                showDialog(bfVar2);
            }
            return false;
        }
        return true;
    }

    public final void k0() {
        String str;
        if (this.j0 == null) {
            return;
        }
        ArrayList arrayList = (ArrayList) getMessagesController().M2.f(-this.A0);
        if (arrayList == null || arrayList.isEmpty()) {
            str = null;
        } else {
            z77 z77Var = (z77) c50.g(1, arrayList);
            str = !TextUtils.isEmpty(z77Var.z) ? z77Var.z.toString() : !TextUtils.isEmpty(z77Var.v) ? z77Var.v.toString() : "";
        }
        lqb lqbVar = this.C0;
        if (lqbVar != null && !lqbVar.has_welcome_messages && str == null) {
            str = rf6.M0(2131742201, null);
        }
        this.j0.u(rf6.M0(2131742207, null), str, false, R.drawable.menu_welcome_messages, true);
    }

    public final void m0() {
        ti1 ti1Var = new ti1(-this.B0.id);
        ti1Var.p0 = this;
        presentFragment(ti1Var);
        gg7.w1(this.currentAccount).d4.edit().putInt("boostingappearance", gg7.w1(this.currentAccount).d4.getInt("boostingappearance", 0) + 1).apply();
    }

    public final void n0(bf bfVar, osd osdVar, long j, vh1 vh1Var) {
        bfVar.dismiss();
        if (getParentActivity() == null) {
            return;
        }
        z76 z76Var = new z76(35, this.currentAccount, getResourceProvider(), getParentActivity(), this);
        z76Var.n1(vh1Var);
        z76Var.m1(osdVar, true);
        z76Var.o1(j);
        iqb O0 = getMessagesController().O0(Long.valueOf(-j));
        if (O0 != null) {
            z76Var.K2 = new ay1(this, O0, (byte) 25);
        }
        showDialog(z76Var);
    }

    public final void o0(FrameLayout frameLayout, View view) {
        if (!this.K0) {
            lqb lqbVar = this.C0;
            j41.b0(this).Q(R.raw.topics, 36, (lqbVar == null || lqbVar.linked_chat_id == 0) ? pm.X2(rf6.G(getMessagesController().r4.G1.f(), "ChannelTopicsForbidden", new Object[0])) : pm.X2(rf6.M0(2131752205, "ChannelTopicsDiscussionForbidden"))).j();
            try {
                frameLayout.performHapticFeedback(3);
                return;
            } catch (Exception unused) {
                return;
            }
        }
        long j = -this.A0;
        p44 p44Var = new p44(null);
        p44Var.a = j;
        p44Var.setResourceProvider(this.resourceProvider);
        boolean z = this.J0;
        boolean z2 = this.L0;
        boolean z3 = this.M0;
        eq0 eq0Var = new eq0(this, view, (byte) 1);
        p44Var.c = z;
        p44Var.d = z2;
        p44Var.e = z3;
        p44Var.h = eq0Var;
        presentFragment(p44Var);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        this.s.h(i, i2, intent);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        jw3 jw3Var = this.w;
        if (jw3Var == null || !jw3Var.e) {
            return j0(z);
        }
        if (!z) {
            return false;
        }
        jw3Var.m(true);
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
        iqb iqbVar;
        jqb a;
        long j = this.A0;
        long j2 = this.G0;
        boolean z = true;
        if (j == 0) {
            s8d b2 = j2 == 0 ? null : getMessagesController().b2(Long.valueOf(j2));
            this.H0 = b2;
            if (b2 == null) {
                s8d l0 = wi7.c0(this.currentAccount).l0(j2);
                this.H0 = l0;
                if (l0 != null) {
                    getMessagesController().n4(this.H0, true, false);
                    if (this.I0 == null) {
                        HashSet hashSet = new HashSet();
                        hashSet.add(Long.valueOf(j2));
                        ArrayList Q0 = wi7.c0(this.currentAccount).Q0(hashSet);
                        if (!Q0.isEmpty()) {
                            this.I0 = (t8d) Q0.get(0);
                        }
                    }
                }
                return false;
            }
            iqbVar = this.B0;
            nd0 nd0Var = this.r;
            if (iqbVar == null) {
            }
            hr5 hr5Var = this.s;
            hr5Var.a = this;
            hr5Var.b = this;
            getNotificationCenter().b(this, 2);
            getNotificationCenter().b(this, ws7.A1);
            getNotificationCenter().b(this, ws7.d1);
            if (this.C0 != null) {
            }
            return super.onFragmentCreate();
        }
        iqb O0 = getMessagesController().O0(Long.valueOf(this.A0));
        this.B0 = O0;
        if (O0 == null) {
            iqb S = wi7.c0(this.currentAccount).S(this.A0);
            this.B0 = S;
            if (S != null) {
                getMessagesController().f4(true, this.B0);
                if (this.C0 == null) {
                    lqb J0 = wi7.c0(this.currentAccount).J0(this.A0, gd2.T(this.B0), new CountDownLatch(1), false, false, 0);
                    this.C0 = J0;
                }
            }
            return false;
        }
        iqbVar = this.B0;
        nd0 nd0Var2 = this.r;
        if (iqbVar == null) {
            jqb jqbVar = iqbVar.admin_rights;
            if (jqbVar == null) {
                a = null;
            } else {
                SerializedData serializedData = new SerializedData(jqbVar.getObjectSize());
                jqbVar.serializeToStream(serializedData);
                SerializedData serializedData2 = new SerializedData(serializedData.toByteArray());
                a = jqb.a(serializedData2, serializedData2.readInt32(false), false);
            }
            this.D0 = a;
            this.E0 = TLRPC.TL_chatBannedRights.clone(this.B0.banned_rights);
            this.F0 = TLRPC.TL_chatBannedRights.clone(this.B0.default_banned_rights);
            nd0Var2.j(5L, this.B0.title, null, null);
            this.N0 = gd2.T(this.B0) && !this.B0.megagroup;
            iqb iqbVar2 = this.B0;
            boolean z2 = iqbVar2.forum;
            this.J0 = z2;
            this.L0 = iqbVar2.forum_tabs;
            this.M0 = iqbVar2.forum_sidebar;
            if (j2 == 0) {
                if (!z2) {
                    lqb lqbVar = this.C0;
                }
                lqb lqbVar2 = this.C0;
                if (lqbVar2 != null) {
                }
                this.K0 = z;
                getNotificationCenter().b(this, ws7.V);
                getNotificationCenter().b(this, ws7.A5);
                getNotificationCenter().b(this, ws7.g5);
                getNotificationCenter().b(this, ws7.S3);
            }
            z = false;
            this.K0 = z;
            getNotificationCenter().b(this, ws7.V);
            getNotificationCenter().b(this, ws7.A5);
            getNotificationCenter().b(this, ws7.g5);
            getNotificationCenter().b(this, ws7.S3);
        } else {
            nd0Var2.j(5L, this.H0.first_name, null, null);
            this.N0 = false;
            this.J0 = false;
            this.L0 = false;
            this.M0 = false;
            this.K0 = false;
            getNotificationCenter().b(this, ws7.G0);
            if (this.H0.bot) {
                getNotificationCenter().b(this, ws7.I3);
            }
        }
        hr5 hr5Var2 = this.s;
        hr5Var2.a = this;
        hr5Var2.b = this;
        getNotificationCenter().b(this, 2);
        getNotificationCenter().b(this, ws7.A1);
        getNotificationCenter().b(this, ws7.d1);
        if (this.C0 != null) {
            t0();
        }
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        hr5 hr5Var = this.s;
        if (hr5Var != null) {
            hr5Var.c();
        }
        if (this.B0 != null) {
            getNotificationCenter().n(this, ws7.V);
            getNotificationCenter().n(this, ws7.A5);
            getNotificationCenter().n(this, ws7.g5);
            getNotificationCenter().n(this, ws7.S3);
        } else {
            getNotificationCenter().n(this, ws7.G0);
            if (this.H0.bot) {
                getNotificationCenter().n(this, ws7.I3);
            }
        }
        getNotificationCenter().n(this, 2);
        getNotificationCenter().n(this, ws7.A1);
        getNotificationCenter().n(this, ws7.d1);
        jw3 jw3Var = this.w;
        if (jw3Var != null) {
            jw3Var.q();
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
        jw3 jw3Var = this.w;
        if (jw3Var != null) {
            jw3Var.u();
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
        jw3 jw3Var = this.w;
        if (jw3Var != null) {
            jw3Var.v();
            this.w.getEditText().requestFocus();
        }
        A0();
        pm.a3(getParentActivity(), this.classGuid);
        B0(true, true);
        this.s.k();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            EditTextBoldCursor editTextBoldCursor = this.I;
            if (editTextBoldCursor != null) {
                bwe.l(editTextBoldCursor, 30, ave.A6, null);
            }
            jd0 jd0Var = this.e;
            if (jd0Var != null) {
                jd0Var.invalidate();
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    public final void p0() {
        int i = this.currentAccount;
        bnb bnbVar = this.I0.bot_info.verifier_settings;
        e T = LaunchActivity.T();
        if (T == null) {
            return;
        }
        Bundle l = of4.l(16, "onlySelect", "dialogsType", true);
        l.putBoolean("resetDelegate", false);
        jl3 jl3Var = new jl3(l);
        jl3Var.setCurrentAccount(i);
        jl3Var.H2 = new zg(jl3Var, i, this.G0, bnbVar);
        T.presentFragment(jl3Var);
    }

    public final void q0(long j, long j2) {
        gg7.w1(this.currentAccount).b3(j, j2, true, false, new z82(this, (byte) 1));
    }

    public final /* synthetic */ void r0() {
        this.T0 = true;
        ws7 f = ws7.f(this.currentAccount);
        int i = gg7.A5;
        f.k(2, 2);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void restoreSelfArgs(Bundle bundle) {
        hr5 hr5Var = this.s;
        if (hr5Var != null) {
            hr5Var.f = bundle.getString("path");
        }
    }

    public final void s0() {
        this.z0 = null;
        long j = this.G0;
        if (j == 0) {
            gg7.w1(this.currentAccount).z(this.A0, null, null, null, null, 0.0d, null, null, null, null);
        } else {
            ale aleVar = new ale();
            aleVar.bot = getMessagesController().s1(j);
            aleVar.id = new x4c((byte) 1);
            getConnectionsManager().sendRequest(aleVar, new l92(this, (byte) 2));
        }
        z0(false, true);
        jd0 jd0Var = this.e;
        Object obj = this.H0;
        if (obj == null) {
            obj = this.B0;
        }
        jd0Var.n(null, null, this.r, obj);
        this.W0.I(0);
        this.g0.e.d();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void saveSelfArgs(Bundle bundle) {
        String str;
        hr5 hr5Var = this.s;
        if (hr5Var != null && (str = hr5Var.f) != null) {
            bundle.putString("path", str);
        }
        jw3 jw3Var = this.w;
        if (jw3Var != null) {
            String obj = jw3Var.getText().toString();
            if (obj.length() != 0) {
                bundle.putString("nameTextView", obj);
            }
        }
    }

    public final void t0() {
        hae haeVar = new hae();
        haeVar.peer = getMessagesController().n1(-this.A0);
        haeVar.admin_id = getMessagesController().u1(getUserConfig().f());
        haeVar.limit = 0;
        getConnectionsManager().sendRequest(haeVar, new l92(this, (byte) 0));
    }

    public final void u0() {
        this.s.n(this.z0 != null, new n92(this, (byte) 0), new n1(this, (byte) 18), 0);
        this.W0.I(0);
        this.W0.L(43);
        this.g0.e.d();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void v0() {
        jw3 jw3Var;
        String str;
        String str2;
        if (this.S0 || (jw3Var = this.w) == null) {
            return;
        }
        if (jw3Var.a.length() == 0) {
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
            s1e s1eVar = new s1e();
            s1eVar.bot = getMessagesController().u1(this.H0);
            s1eVar.lang_code = "";
            if (!this.H0.first_name.equals(this.w.getText().toString())) {
                s1eVar.name = this.w.getText().toString();
            }
            t8d t8dVar = this.I0;
            if (t8dVar != null && (str2 = t8dVar.about) != null) {
                str3 = str2;
            }
            EditTextBoldCursor editTextBoldCursor = this.I;
            if (editTextBoldCursor != null && !str3.equals(editTextBoldCursor.getText().toString())) {
                s1eVar.about = this.I.getText().toString();
            }
            this.b = new bf(3, null, getParentActivity());
            this.b.setOnCancelListener(new mu0(this, getConnectionsManager().sendRequest(s1eVar, new ym(this, s1eVar, (byte) 20)), (byte) 4));
            this.b.show();
            return;
        }
        byte b = 6;
        if (!gd2.T(this.B0) && (!this.O0 || this.J0)) {
            getMessagesController().R(getParentActivity(), this.A0, this, new m92(this, b), null);
            return;
        }
        if (this.C0 != null && gd2.T(this.B0)) {
            lqb lqbVar = this.C0;
            boolean z = lqbVar.hidden_prehistory;
            boolean z2 = this.O0;
            if (z != z2) {
                lqbVar.hidden_prehistory = z2;
                getMessagesController().u5(this.A0, this.O0);
            }
        }
        if (this.s.g()) {
            this.R0 = true;
            bf bfVar = new bf(3, null, getParentActivity());
            this.b = bfVar;
            bfVar.setOnCancelListener(new kt0(this, b));
            this.b.show();
            return;
        }
        if (!this.B0.title.equals(this.w.getText().toString())) {
            getMessagesController().A(this.A0, this.w.getText().toString(), null);
        }
        lqb lqbVar2 = this.C0;
        if (lqbVar2 != null && (str = lqbVar2.about) != null) {
            str3 = str;
        }
        EditTextBoldCursor editTextBoldCursor2 = this.I;
        if (editTextBoldCursor2 != null && !str3.equals(editTextBoldCursor2.getText().toString())) {
            gg7 messagesController = getMessagesController();
            long j = this.A0;
            String obj = this.I.getText().toString();
            lqb lqbVar3 = this.C0;
            messagesController.getClass();
            p8e p8eVar = new p8e();
            p8eVar.peer = messagesController.n1(-j);
            p8eVar.about = obj;
            messagesController.getConnectionsManager().sendRequest(p8eVar, new ub5(messagesController, lqbVar3, obj, (byte) 23), 64);
        }
        boolean z3 = this.J0;
        iqb iqbVar = this.B0;
        boolean z4 = iqbVar.forum;
        if (z3 != z4 || this.L0 != iqbVar.forum_tabs || this.M0 != iqbVar.forum_sidebar) {
            boolean z5 = this.L0 != iqbVar.forum_tabs;
            boolean z6 = this.M0 != iqbVar.forum_sidebar;
            boolean z7 = z3 != z4;
            getMessagesController().t5(this.A0, this.J0, this.L0, this.M0);
            if (this.J0 && !this.L0 && (z7 || z5)) {
                List fragmentStack = getParentLayout().getFragmentStack();
                for (int i = 0; i < fragmentStack.size(); i++) {
                    if ((fragmentStack.get(i) instanceof wu1) && ((wu1) fragmentStack.get(i)).getArguments().getLong("chat_id") == this.A0) {
                        ((ActionBarLayout) getParentLayout()).a0(i);
                        Bundle bundle = new Bundle();
                        bundle.putLong("chat_id", this.A0);
                        fo5 parentLayout = getParentLayout();
                        HashSet hashSet = l6f.v1;
                        ((ActionBarLayout) parentLayout).b(i, l6f.N0(getMessagesController(), getMessagesStorage(), bundle));
                    }
                }
            }
            if (z5 || z6) {
                C0(z5);
            }
        }
        finishFragment();
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x005b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void w0() {
        TLRPC.FileLocation fileLocation;
        boolean z;
        tq5 m;
        if (this.e == null || this.T0) {
            return;
        }
        iqb O0 = getMessagesController().O0(Long.valueOf(this.A0));
        s8d b2 = this.G0 == 0 ? null : getMessagesController().b2(Long.valueOf(this.G0));
        if (O0 == null && b2 == null) {
            return;
        }
        this.H0 = b2;
        this.B0 = O0;
        if (b2 != null) {
            q9d q9dVar = b2.photo;
            if (q9dVar != null) {
                fileLocation = q9dVar.photo_small;
                this.z0 = fileLocation;
                m = tq5.m(this.currentAccount, 1, b2);
                this.e.g(b2, this.r);
                if (m != null) {
                    z = true;
                }
                z = false;
            }
            this.e.setImageDrawable(this.r);
            z = false;
        } else {
            wsb wsbVar = O0.photo;
            if (wsbVar != null) {
                TLRPC.FileLocation fileLocation2 = wsbVar.photo_small;
                b2 = O0;
                fileLocation = fileLocation2;
                this.z0 = fileLocation;
                m = tq5.m(this.currentAccount, 1, b2);
                this.e.g(b2, this.r);
                if (m != null) {
                }
                z = false;
            }
            this.e.setImageDrawable(this.r);
            z = false;
        }
        if (this.g0 != null) {
            if (z || this.s.g()) {
                this.g0.o(R.drawable.msg_addphoto, rf6.M0(2131752137, "ChatSetNewPhoto"), true);
            } else {
                this.g0.o(R.drawable.msg_addphoto, rf6.M0(2131752136, "ChatSetPhotoOrVideo"), true);
            }
            if (this.W0 == null) {
                this.W0 = new a79(R.raw.camera_outline, pm.M(50.0f), pm.M(50.0f), false, null);
            }
            this.g0.e.setTranslationX(-pm.M(8.0f));
            this.g0.e.setAnimation(this.W0);
        }
        if (PhotoViewer.B0() && PhotoViewer.q0().W0()) {
            PhotoViewer.q0().s();
        }
        if (this.e0 != null && getMessagesController().r4.U2.f && gd2.V(this.B0)) {
            this.e0.setVisibility(0);
        }
    }

    public final void x0(lqb lqbVar) {
        en m;
        this.C0 = lqbVar;
        if (lqbVar != null) {
            iqb iqbVar = this.B0;
            if (iqbVar == null) {
                iqbVar = getMessagesController().O0(Long.valueOf(this.A0));
                this.B0 = iqbVar;
            }
            this.O0 = !gd2.T(iqbVar) || this.C0.hidden_prehistory;
            this.P0 = this.C0.available_reactions;
            this.U0.clear();
            ArrayList arrayList = this.U0;
            iqb iqbVar2 = this.B0;
            lqb lqbVar2 = this.C0;
            ArrayList arrayList2 = new ArrayList();
            if (lqbVar2 != null && gd2.V(iqbVar2)) {
                zsb zsbVar = lqbVar2.available_reactions;
                if (zsbVar instanceof ctb) {
                    ArrayList<qqc> arrayList3 = ((ctb) zsbVar).reactions;
                    int size = arrayList3.size();
                    int i = 0;
                    while (i < size) {
                        qqc qqcVar = arrayList3.get(i);
                        i++;
                        qqc qqcVar2 = qqcVar;
                        if (qqcVar2 instanceof vqc) {
                            blb blbVar = (blb) cw6.e0(zhf.w0).r.get(((vqc) qqcVar2).emoticon);
                            if (blbVar != null) {
                                m = en.l(zhf.w0, en.f(), blbVar.activate_animation);
                            }
                        } else {
                            m = qqcVar2 instanceof uqc ? en.m(zhf.w0, ((uqc) qqcVar2).document_id, null, en.f()) : null;
                        }
                        if (m != null) {
                            arrayList2.add(m);
                            m.a(null);
                        }
                    }
                } else if (zsbVar instanceof atb) {
                    ArrayList arrayList4 = cw6.e0(zhf.w0).n;
                    int size2 = arrayList4.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        Object obj = arrayList4.get(i2);
                        i2++;
                        blb blbVar2 = (blb) obj;
                        if (blbVar2 != null) {
                            en l = en.l(zhf.w0, en.f(), blbVar2.activate_animation);
                            arrayList2.add(l);
                            l.a(null);
                        }
                    }
                }
            }
            arrayList.addAll(arrayList2);
            if (this.e0 != null && getMessagesController().r4.U2.f && gd2.V(this.B0)) {
                this.e0.setVisibility(0);
            }
        }
        k0();
    }

    public final void y0(t8d t8dVar) {
        qlb qlbVar;
        qlb qlbVar2;
        this.I0 = t8dVar;
        if (t8dVar != null) {
            if (this.H0 == null) {
                long j = this.G0;
                this.H0 = j == 0 ? null : getMessagesController().b2(Long.valueOf(j));
            }
            rre rreVar = this.s0;
            if (rreVar != null) {
                rreVar.h(45, this.I0 == null, true);
                t8d t8dVar2 = this.I0;
                if (t8dVar2 != null) {
                    this.s0.w(t8dVar2.starref_program == null ? rf6.M0(2131754330, null) : String.format(Locale.US, "%.1f%%", Float.valueOf(r6.commission_permille / 10.0f)), false);
                }
            }
            rre rreVar2 = this.y0;
            if (rreVar2 != null) {
                t8d t8dVar3 = this.I0;
                rreVar2.setVisibility((t8dVar3 == null || (qlbVar2 = t8dVar3.bot_info) == null || qlbVar2.verifier_settings == null) ? 8 : 0);
            }
            hse hseVar = this.x0;
            if (hseVar != null) {
                t8d t8dVar4 = this.I0;
                hseVar.setVisibility((t8dVar4 == null || (qlbVar = t8dVar4.bot_info) == null || qlbVar.verifier_settings == null) ? 8 : 0);
            }
        }
    }

    public final void z0(boolean z, boolean z2) {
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
            animatorSet3.playTogether(ObjectAnimator.ofFloat(radialProgressView3, (Property<RadialProgressView, Float>) property, 1.0f), ObjectAnimator.ofFloat(this.f, (Property<i91, Float>) property, 1.0f));
        } else {
            Property property2 = View.ALPHA;
            animatorSet2.playTogether(ObjectAnimator.ofFloat(radialProgressView2, (Property<RadialProgressView, Float>) property2, 0.0f), ObjectAnimator.ofFloat(this.f, (Property<i91, Float>) property2, 0.0f));
        }
        this.h.setDuration(180L);
        this.h.addListener(new a8((Object) this, z, (byte) 15));
        this.h.start();
    }

    @Override // gr5
    public final void b0() {
    }
}
