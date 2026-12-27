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
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public class cd2 extends e implements d06, a38 {
    public long A0;
    public TLRPC.Chat B0;
    public TLRPC.ChatFull C0;
    public TLRPC.TL_chatAdminRights D0;
    public TLRPC.TL_chatBannedRights E0;
    public TLRPC.TL_chatBannedRights F0;
    public final long G0;
    public LinearLayout H;
    public TLRPC.User H0;
    public EditTextBoldCursor I;
    public TLRPC.UserFull I0;
    public LinearLayout J;
    public boolean J0;
    public iva K;
    public boolean K0;
    public hod L;
    public boolean L0;
    public hod M;
    public boolean M0;
    public hod N;
    public boolean N0;
    public hod O;
    public boolean O0;
    public hod P;
    public e2c P0;
    public ck8 Q;
    public opc Q0;
    public hod R;
    public boolean R0;
    public hod S;
    public boolean S0;
    public hod T;
    public boolean T0;
    public xod U;
    public final ArrayList U0;
    public hod V;
    public final yc2 V0;
    public LinearLayout W;
    public qj9 W0;
    public LinearLayout X;
    public ValueAnimator X0;
    public hod Y;
    public hod Z;
    public q4b a;
    public hod a0;
    public df b;
    public hod b0;
    public UndoView c;
    public hod c0;
    public LinearLayout d;
    public hod d0;
    public ee0 e;
    public hod e0;
    public ya1 f;
    public hod f0;
    public zc2 g0;
    public AnimatorSet h;
    public FrameLayout h0;
    public fqd i0;
    public hod j0;
    public hod k0;
    public ks2 l0;
    public xod m0;
    public RadialProgressView n;
    public hod n0;
    public xod o0;
    public hod p0;
    public hod q0;
    public final je0 r;
    public hod r0;
    public final e06 s;
    public hod s0;
    public hod t0;
    public hod u0;
    public hod v0;
    public b14 w;
    public xod w0;
    public t1 x;
    public xod x0;
    public lga y;
    public hod y0;
    public TLRPC.FileLocation z0;

    public cd2(Bundle bundle) {
        super(bundle);
        this.U0 = new ArrayList();
        this.V0 = new yc2(this);
        this.r = new je0((krd) null);
        this.A0 = bundle.getLong("chat_id", 0L);
        this.G0 = bundle.getLong("user_id", 0L);
        if (this.A0 == 0) {
            this.s = new e06(0, false, false);
        } else {
            TLRPC.Chat O0 = getMessagesController().O0(Long.valueOf(this.A0));
            this.s = new e06((O0 == null || !yg2.V(O0)) ? 2 : 1, true, true);
        }
    }

    public static SpannableStringBuilder j0(String str) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        spannableStringBuilder.append((CharSequence) "  d");
        xn4 xn4Var = new xn4(10);
        xn4Var.a.setTypeface(an.r1("fonts/num.otf"));
        xn4Var.f = ord.v0(null, ord.uk, false);
        xn4Var.n = false;
        spannableStringBuilder.setSpan(xn4Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 0);
        return spannableStringBuilder;
    }

    public static String m0(TLRPC.User user) {
        String str = user.username;
        if (str != null) {
            return str;
        }
        ArrayList<cgc> arrayList = user.usernames;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            cgc cgcVar = arrayList.get(i);
            i++;
            cgc cgcVar2 = cgcVar;
            if (cgcVar2.active) {
                return cgcVar2.username;
            }
        }
        return null;
    }

    @Override // d06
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
            animatorSet3.playTogether(ObjectAnimator.ofFloat(radialProgressView3, (Property<RadialProgressView, Float>) property, 1.0f), ObjectAnimator.ofFloat(this.f, (Property<ya1, Float>) property, 1.0f));
        } else {
            Property property2 = View.ALPHA;
            animatorSet2.playTogether(ObjectAnimator.ofFloat(radialProgressView2, (Property<RadialProgressView, Float>) property2, 0.0f), ObjectAnimator.ofFloat(this.f, (Property<ya1, Float>) property2, 0.0f));
        }
        this.h.setDuration(180L);
        this.h.addListener(new a8((byte) 15, (Object) this, z));
        this.h.start();
    }

    public final void B0() {
        hod hodVar;
        hod hodVar2;
        sk8 sk8Var;
        int u0;
        ArrayList<Integer> arrayList;
        ck8 ck8Var = this.Q;
        if (ck8Var != null) {
            TLRPC.Chat chat = this.B0;
            hod hodVar3 = this.S;
            boolean z = (hodVar3 != null && hodVar3.getVisibility() == 0) || ((hodVar = this.V) != null && hodVar.getVisibility() == 0) || ((yg2.n0(this.B0) && yg2.N(this.B0)) || ((hodVar2 = this.R) != null && hodVar2.getVisibility() == 0));
            Paint paint = ck8Var.n;
            int i = ck8Var.a;
            krd krdVar = ck8Var.d;
            if (chat != null) {
                ck8Var.w = z;
                ck8Var.r = new eod(p24.m(chat.title, ord.i2.getFontMetricsInt(), false, null, 0), 13.0f, an.o());
                sk8 sk8Var2 = ck8Var.x;
                if (sk8Var2 != null) {
                    sk8Var2.e(null);
                }
                TLRPC.EmojiStatus emojiStatus = chat.emoji_status;
                if (emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) {
                    TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = (TLRPC.TL_emojiStatusCollectible) emojiStatus;
                    int i2 = sk8.j;
                    int i3 = tL_emojiStatusCollectible.center_color | (-16777216);
                    sk8Var = new sk8(i3, i3, i3, tL_emojiStatusCollectible.document_id);
                    ck8Var.x = sk8Var;
                } else {
                    if (yg2.I(chat) >= 0) {
                        sk8 c = sk8.c(i, yg2.I(chat));
                        c.a = an.M(11.0f);
                        c.d();
                        sk8Var = c;
                    } else {
                        sk8Var = null;
                    }
                    ck8Var.x = sk8Var;
                }
                if (sk8Var != null) {
                    sk8Var.e(ck8Var);
                }
                TLRPC.PeerColor peerColor = chat.color;
                if (peerColor instanceof TLRPC.TL_peerColorCollectible) {
                    TLRPC.TL_peerColorCollectible tL_peerColorCollectible = (TLRPC.TL_peerColorCollectible) peerColor;
                    boolean a = krdVar != null ? krdVar.a() : ord.I.o();
                    int i4 = (!a || (tL_peerColorCollectible.flags & 1) == 0) ? tL_peerColorCollectible.accent_color : tL_peerColorCollectible.dark_accent_color;
                    if (!a || (arrayList = tL_peerColorCollectible.dark_colors) == null) {
                        arrayList = tL_peerColorCollectible.colors;
                    }
                    int intValue = arrayList.get(0).intValue() | (-16777216);
                    int intValue2 = arrayList.size() >= 2 ? arrayList.get(1).intValue() | (-16777216) : intValue;
                    int intValue3 = arrayList.size() >= 3 ? arrayList.get(2).intValue() | (-16777216) : intValue;
                    ck8Var.r.m(i4);
                    paint.setColor(ord.q1(0.1f, i4));
                    sk8 sk8Var3 = new sk8(intValue, intValue2, intValue3, tL_peerColorCollectible.gift_emoji_id);
                    sk8Var3.a = an.M(11.0f);
                    sk8Var3.d();
                    ck8Var.y = sk8Var3;
                    sk8Var3.e(ck8Var);
                    return;
                }
                int F = yg2.F(chat);
                if (F < 7) {
                    int i5 = ord.l8[F];
                    ck8Var.s = i5;
                    u0 = ord.u0(i5, krdVar);
                } else {
                    bq7 bq7Var = kq7.w1(mfe.w0).K3;
                    aq7 d = bq7Var != null ? bq7Var.d(F) : null;
                    if (d != null) {
                        ck8Var.s = -1;
                        u0 = d.f();
                    } else {
                        int i6 = ord.l8[0];
                        ck8Var.s = i6;
                        u0 = ord.u0(i6, krdVar);
                    }
                }
                ck8Var.r.m(u0);
                paint.setColor(ord.q1(0.1f, u0));
                sk8 a2 = sk8.a(i, F);
                a2.a = an.M(11.0f);
                a2.d();
                ck8Var.y = a2;
                a2.e(ck8Var);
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
        TLRPC.ChatFull chatFull;
        String str2;
        int i6;
        String M0;
        hod hodVar;
        hod hodVar2;
        hod hodVar3;
        hod hodVar4;
        String str3;
        int i7;
        hod hodVar5;
        hod hodVar6;
        hod hodVar7;
        hod hodVar8;
        hod hodVar9;
        TLRPC.Chat O0;
        if (z && (O0 = getMessagesController().O0(Long.valueOf(this.A0))) != null) {
            this.B0 = O0;
        }
        boolean t0 = yg2.t0(this.B0);
        xod xodVar = this.U;
        if (xodVar != null) {
            xodVar.setVisibility((this.M == null && this.N == null && ((hodVar7 = this.O) == null || hodVar7.getVisibility() != 0) && (((hodVar8 = this.S) == null || hodVar8.getVisibility() != 0) && ((hodVar9 = this.L) == null || hodVar9.getVisibility() != 0))) ? 8 : 0);
        }
        hod hodVar10 = this.d0;
        if (hodVar10 != null) {
            hodVar10.setVisibility(yg2.T(this.B0) ? 0 : 8);
        }
        hod hodVar11 = this.O;
        if (hodVar11 != null) {
            TLRPC.ChatFull chatFull2 = this.C0;
            if (chatFull2 == null || (!this.N0 && chatFull2.linked_chat_id == 0)) {
                hodVar11.setVisibility(8);
            } else {
                hodVar11.setVisibility(0);
                if (this.C0.linked_chat_id == 0) {
                    this.O.u(qo6.M0(2131751312, "Discussion"), qo6.M0(2131751304, "DiscussionInfoShort"), false, R.drawable.msg_discuss, true);
                } else {
                    TLRPC.Chat O02 = getMessagesController().O0(Long.valueOf(this.C0.linked_chat_id));
                    if (O02 == null) {
                        this.O.setVisibility(8);
                    } else if (this.N0) {
                        String K = yg2.K(O02, false);
                        boolean isEmpty = TextUtils.isEmpty(K);
                        hod hodVar12 = this.O;
                        if (isEmpty) {
                            hodVar12.u(qo6.M0(2131751312, "Discussion"), O02.title, false, R.drawable.msg_discuss, true);
                        } else {
                            hodVar12.u(qo6.M0(2131751312, "Discussion"), w50.i("@", K), false, R.drawable.msg_discuss, true);
                        }
                    } else {
                        String K2 = yg2.K(O02, false);
                        boolean isEmpty2 = TextUtils.isEmpty(K2);
                        hod hodVar13 = this.O;
                        if (isEmpty2) {
                            String M02 = qo6.M0(2131748522, "LinkedChannel");
                            String str4 = O02.title;
                            hod hodVar14 = this.V;
                            hodVar13.u(M02, str4, false, R.drawable.msg_channel, hodVar14 != null && hodVar14.getVisibility() == 0);
                        } else {
                            String M03 = qo6.M0(2131748522, "LinkedChannel");
                            String i8 = w50.i("@", K2);
                            hod hodVar15 = this.V;
                            hodVar13.u(M03, i8, false, R.drawable.msg_channel, hodVar15 != null && hodVar15.getVisibility() == 0);
                        }
                    }
                }
            }
        }
        hod hodVar16 = this.L;
        if (hodVar16 != null) {
            TLRPC.ChatFull chatFull3 = this.C0;
            if (chatFull3 == null || !chatFull3.can_set_location) {
                hodVar16.setVisibility(8);
            } else {
                hodVar16.setVisibility(0);
                a2c a2cVar = this.C0.location;
                boolean z4 = a2cVar instanceof b2c;
                hod hodVar17 = this.L;
                if (z4) {
                    hodVar17.q(qo6.M0(2131753914, "AttachLocation"), ((b2c) a2cVar).address, z2, true);
                } else {
                    hodVar17.q(qo6.M0(2131753914, "AttachLocation"), "Unknown address", z2, true);
                }
            }
        }
        if (this.M != null) {
            TLRPC.ChatFull chatFull4 = this.C0;
            if (chatFull4 == null || !(chatFull4.location instanceof b2c)) {
                boolean z5 = this.B0.noforwards;
                if (this.N0) {
                    if (t0) {
                        str3 = "TypePublic";
                        i7 = 2131743369;
                    } else if (z5) {
                        str3 = "TypePrivateRestrictedForwards";
                        i7 = 2131743370;
                    } else {
                        str3 = "TypePrivate";
                        i7 = 2131743373;
                    }
                    M0 = qo6.M0(i7, str3);
                } else {
                    if (t0) {
                        str2 = "TypePublicGroup";
                        i6 = 2131743368;
                    } else if (z5) {
                        str2 = "TypePrivateGroupRestrictedForwards";
                        i6 = 2131743371;
                    } else {
                        str2 = "TypePrivateGroup";
                        i6 = 2131743372;
                    }
                    M0 = qo6.M0(i6, str2);
                }
                String str5 = M0;
                boolean z6 = this.N0;
                hod hodVar18 = this.M;
                if (z6) {
                    String M04 = qo6.M0(2131752201, "ChannelType");
                    hod hodVar19 = this.S;
                    hodVar18.u(M04, str5, false, R.drawable.msg_channel, (hodVar19 != null && hodVar19.getVisibility() == 0) || ((hodVar3 = this.O) != null && hodVar3.getVisibility() == 0) || ((hodVar4 = this.V) != null && hodVar4.getVisibility() == 0));
                } else {
                    String M05 = qo6.M0(2131749034, "GroupType");
                    hod hodVar20 = this.S;
                    hodVar18.u(M05, str5, false, R.drawable.msg_groups, (hodVar20 != null && hodVar20.getVisibility() == 0) || ((hodVar = this.O) != null && hodVar.getVisibility() == 0) || ((hodVar2 = this.V) != null && hodVar2.getVisibility() == 0));
                }
            } else {
                String M06 = !t0 ? qo6.M0(2131743378, "TypeLocationGroupEdit") : String.format(w50.k(new StringBuilder("https://"), getMessagesController().S2, "/%s"), yg2.K(this.B0, false));
                hod hodVar21 = this.M;
                String M07 = qo6.M0(2131743379, "TypeLocationGroup");
                hod hodVar22 = this.S;
                hodVar21.u(M07, M06, false, R.drawable.msg_channel, (hodVar22 != null && hodVar22.getVisibility() == 0) || ((hodVar5 = this.O) != null && hodVar5.getVisibility() == 0) || ((hodVar6 = this.V) != null && hodVar6.getVisibility() == 0));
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
            this.S.u(qo6.M0(2131752153, "ChatHistoryShort"), qo6.M0(i5, str), z2, R.drawable.msg_discuss, this.V != null);
            this.S.setEnabled(!this.J0);
            boolean z7 = (this.J0 || t0 || ((chatFull = this.C0) != null && (chatFull.linked_chat_id != 0 || (chatFull.location instanceof b2c)))) ? false : true;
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
                hod hodVar23 = this.S;
                if (z2) {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(hodVar23.getAlpha(), z7 ? 1.0f : 0.0f);
                    this.X0 = ofFloat;
                    ofFloat.addUpdateListener(new em(this, arrayList, (byte) 9));
                    this.X0.addListener(new oy(this, z7, arrayList, b));
                    this.X0.setDuration(320L);
                    this.X0.setInterpolator(d93.h);
                    this.X0.start();
                } else {
                    hodVar23.setAlpha(z7 ? 1.0f : 0.0f);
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
                hod hodVar24 = this.Z;
                if (hodVar24 != null) {
                    if (hodVar24.getParent() == null) {
                        i = 0;
                        this.W.addView(this.Z, this.W.indexOfChild(this.Y) + 1, tzg.o(-1, -2));
                    } else {
                        i = 0;
                    }
                    this.Z.setVisibility(this.C0.requests_pending > 0 ? i : 8);
                } else {
                    i = 0;
                }
                if (!this.N0 || yg2.Y(this.B0)) {
                    boolean T = yg2.T(this.B0);
                    hod hodVar25 = this.Y;
                    if (T) {
                        CharSequence M08 = qo6.M0(2131752308, "ChannelMembers");
                        Object[] objArr = new Object[1];
                        objArr[i] = Integer.valueOf(this.C0.participants_count);
                        hodVar25.u(M08, String.format("%d", objArr), false, R.drawable.msg_groups, true);
                    } else {
                        CharSequence M09 = qo6.M0(2131752308, "ChannelMembers");
                        Object[] objArr2 = new Object[1];
                        objArr2[i] = Integer.valueOf(this.C0.participants.participants.size());
                        hodVar25.u(M09, String.format("%d", objArr2), false, R.drawable.msg_groups, this.Z.getVisibility() == 0 ? 1 : i);
                    }
                    TLRPC.Chat chat = this.B0;
                    if (!chat.gigagroup || yg2.Y(chat)) {
                        int i13 = this.J0 ? 16 : 15;
                        TLRPC.TL_chatBannedRights tL_chatBannedRights = this.B0.default_banned_rights;
                        if (tL_chatBannedRights != null) {
                            int i14 = !tL_chatBannedRights.send_plain ? 1 : 0;
                            if (!tL_chatBannedRights.edit_rank) {
                                i14++;
                            }
                            i2 = hk2.w0(tL_chatBannedRights) + i14;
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
                        hod hodVar26 = this.c0;
                        String M010 = qo6.M0(2131752262, null);
                        Integer valueOf = Integer.valueOf(i2);
                        Integer valueOf2 = Integer.valueOf(i3);
                        Object[] objArr3 = new Object[2];
                        objArr3[i] = valueOf;
                        objArr3[1] = valueOf2;
                        hodVar26.u(M010, String.format("%d/%d", objArr3), z2, R.drawable.msg_permissions, true);
                        z3 = z2;
                    } else {
                        hod hodVar27 = this.c0;
                        CharSequence M011 = qo6.M0(2131752389, null);
                        TLRPC.ChatFull chatFull5 = this.C0;
                        Object[] objArr4 = new Object[1];
                        objArr4[i] = Integer.valueOf(Math.max(chatFull5.banned_count, chatFull5.kicked_count));
                        CharSequence format = String.format("%d", objArr4);
                        hod hodVar28 = this.d0;
                        hodVar27.u(M011, format, false, R.drawable.msg_user_remove, (hodVar28 == null || hodVar28.getVisibility() != 0) ? i : 1);
                        z3 = z2;
                    }
                    hod hodVar29 = this.Z;
                    if (hodVar29 != null) {
                        CharSequence M012 = qo6.M0(2131748274, "MemberRequests");
                        Object[] objArr5 = new Object[1];
                        objArr5[i] = Integer.valueOf(this.C0.requests_pending);
                        CharSequence format2 = String.format("%d", objArr5);
                        hod hodVar30 = this.d0;
                        hodVar29.u(M012, format2, false, R.drawable.msg_requests, (hodVar30 == null || hodVar30.getVisibility() != 0) ? i : 1);
                    }
                } else {
                    hod hodVar31 = this.Y;
                    String M013 = qo6.M0(2131752214, "ChannelSubscribers");
                    Object[] objArr6 = new Object[1];
                    objArr6[i] = Integer.valueOf(this.C0.participants_count);
                    hodVar31.u(M013, String.format("%d", objArr6), false, R.drawable.msg_groups, true);
                    hod hodVar32 = this.c0;
                    CharSequence M014 = qo6.M0(2131752389, null);
                    TLRPC.ChatFull chatFull6 = this.C0;
                    Object[] objArr7 = new Object[1];
                    objArr7[i] = Integer.valueOf(Math.max(chatFull6.banned_count, chatFull6.kicked_count));
                    CharSequence format3 = String.format("%d", objArr7);
                    hod hodVar33 = this.d0;
                    hodVar32.u(M014, format3, false, R.drawable.msg_user_remove, (hodVar33 == null || hodVar33.getVisibility() != 0) ? i : 1);
                    z3 = z2;
                }
                hod hodVar34 = this.b0;
                String M015 = qo6.M0(2131752454, "ChannelAdministrators");
                boolean T2 = yg2.T(this.B0);
                TLRPC.ChatFull chatFull7 = this.C0;
                if (T2) {
                    i4 = chatFull7.admins_count;
                } else if (chatFull7 == null) {
                    i4 = 1;
                } else {
                    int size = chatFull7.participants.participants.size();
                    int i15 = i;
                    int i16 = i15;
                    while (i15 < size) {
                        TLRPC.ChatParticipant chatParticipant = this.C0.participants.participants.get(i15);
                        if ((chatParticipant instanceof TLRPC.TL_chatParticipantAdmin) || (chatParticipant instanceof TLRPC.TL_chatParticipantCreator)) {
                            i16++;
                        }
                        i15++;
                    }
                    i4 = i16;
                }
                Object[] objArr8 = new Object[1];
                objArr8[i] = Integer.valueOf(i4);
                hodVar34.u(M015, String.format("%d", objArr8), false, R.drawable.msg_admins, true);
            } else {
                z3 = z2;
                i = 0;
                if (!this.N0 || yg2.Y(this.B0)) {
                    hod hodVar35 = this.Y;
                    String M016 = qo6.M0(2131752308, "ChannelMembers");
                    hod hodVar36 = this.d0;
                    hodVar35.o(R.drawable.msg_groups, M016, hodVar36 != null && hodVar36.getVisibility() == 0);
                    boolean z10 = this.B0.gigagroup;
                    hod hodVar37 = this.c0;
                    if (z10) {
                        String M017 = qo6.M0(2131752389, null);
                        hod hodVar38 = this.d0;
                        hodVar37.o(R.drawable.msg_chats_remove, M017, hodVar38 != null && hodVar38.getVisibility() == 0);
                    } else {
                        hodVar37.o(R.drawable.msg_permissions, qo6.M0(2131752262, null), true);
                    }
                } else {
                    this.Y.o(R.drawable.msg_groups, qo6.M0(2131752214, "ChannelSubscribers"), true);
                    hod hodVar39 = this.c0;
                    String M018 = qo6.M0(2131752389, null);
                    hod hodVar40 = this.d0;
                    hodVar39.o(R.drawable.msg_chats_remove, M018, hodVar40 != null && hodVar40.getVisibility() == 0);
                }
                this.b0.o(R.drawable.msg_admins, qo6.M0(2131752454, "ChannelAdministrators"), true);
            }
            this.T.setVisibility(yg2.w(1, this.B0) ? i : 8);
            F0(z3);
            if (this.C0 == null || !yg2.y(3, this.B0) || (t0 && this.B0.creator)) {
                this.a0.setVisibility(8);
            } else {
                int i17 = this.C0.invitesCount;
                hod hodVar41 = this.a0;
                if (i17 > 0) {
                    hodVar41.u(qo6.M0(2131748782, "InviteLinks"), Integer.toString(this.C0.invitesCount), false, R.drawable.msg_link2, true);
                } else {
                    hodVar41.u(qo6.M0(2131748782, "InviteLinks"), "1", false, R.drawable.msg_link2, true);
                }
            }
        }
        if (this.P != null) {
            G0(null);
        }
    }

    public final void D0(boolean z) {
        zp3 zp3Var;
        ro3 ro3Var;
        if (getParentLayout() != null) {
            List fragmentStack = getParentLayout().getFragmentStack();
            int i = 0;
            while (i < fragmentStack.size()) {
                if (fragmentStack.get(i) instanceof rx1) {
                    rx1 rx1Var = (rx1) fragmentStack.get(i);
                    if (rx1Var.getArguments().getLong("chat_id") == this.A0) {
                        ((ActionBarLayout) getParentLayout()).c0(rx1Var, false);
                        rx1Var.clearViews();
                        if (((ActionBarLayout) getParentLayout()).b(i, rx1Var)) {
                            e38.e().j(rx1Var.pa);
                        }
                        if (z && !this.L0) {
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", this.A0);
                            ((ActionBarLayout) getParentLayout()).b(i, new u3e(bundle));
                            i++;
                        }
                    }
                } else if (z && this.L0 && (fragmentStack.get(i) instanceof u3e)) {
                    u3e u3eVar = (u3e) fragmentStack.get(i);
                    if (u3eVar.e() != null && u3eVar.e().id == this.A0) {
                        ((ActionBarLayout) getParentLayout()).c0(u3eVar, false);
                        i--;
                    }
                } else if (z && this.L0 && (fragmentStack.get(i) instanceof zp3) && (zp3Var = (zp3) fragmentStack.get(i)) != null && (ro3Var = zp3Var.K3) != null && ro3Var.c()) {
                    zp3Var.K3.a();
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
            this.p0.u(qo6.M0(2131752948, null), "t.me/" + this.H0.username, false, R.drawable.msg_link2, true);
            return;
        }
        ArrayList<cgc> arrayList = this.H0.usernames;
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            cgc cgcVar = arrayList.get(i2);
            i2++;
            if (cgcVar.active) {
                i++;
            }
        }
        this.p0.u(qo6.M0(2131752947, null), qo6.a0(null, null, 2131752946, Integer.valueOf(i), Integer.valueOf(this.H0.usernames.size())), false, R.drawable.msg_link2, true);
    }

    public final void F0(boolean z) {
        String str;
        String str2;
        int i;
        TLRPC.ChatFull P0 = getMessagesController().P0(this.A0);
        boolean V = yg2.V(this.B0);
        e2c e2cVar = this.P0;
        if (e2cVar == null || (e2cVar instanceof g2c)) {
            String M0 = qo6.M0(2131745943, null);
            if (P0 == null || !P0.paid_reactions_available) {
                str = M0;
                this.T.u(qo6.M0(2131745951, null), str, z, R.drawable.msg_reactions2, true);
            }
            str2 = "1";
        } else if (e2cVar instanceof h2c) {
            h2c h2cVar = (h2c) e2cVar;
            int i2 = 0;
            for (0; i < h2cVar.reactions.size(); i + 1) {
                TLRPC.Reaction reaction = h2cVar.reactions.get(i);
                if (reaction instanceof TLRPC.TL_reactionEmoji) {
                    TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) getMediaDataController().r.get(((TLRPC.TL_reactionEmoji) reaction).emoticon);
                    if (tL_availableReaction != null) {
                        if (tL_availableReaction.inactive) {
                        }
                        i2++;
                    }
                } else {
                    i = reaction instanceof TLRPC.TL_reactionCustomEmoji ? 0 : i + 1;
                    i2++;
                }
            }
            if (V) {
                if (P0 != null && P0.paid_reactions_available) {
                    i2++;
                }
                str2 = i2 == 0 ? qo6.M0(2131745943, null) : String.valueOf(i2);
            } else {
                int min = Math.min(getMediaDataController().n.size(), i2);
                str2 = min == 0 ? qo6.M0(2131745943, null) : qo6.a0(null, null, 2131745948, Integer.valueOf(min), Integer.valueOf(getMediaDataController().n.size()));
            }
        } else {
            str2 = qo6.M0(2131745950, null);
        }
        str = str2;
        this.T.u(qo6.M0(2131745951, null), str, z, R.drawable.msg_reactions2, true);
    }

    public final void G0(Long l) {
        TLRPC.Chat chat = this.B0;
        if (chat == null || this.P == null) {
            return;
        }
        long j = 0;
        if (!(l != null ? l.longValue() >= 0 : chat.broadcast_messages_allowed)) {
            this.P.u(qo6.M0(2131746660, null), qo6.M0(2131746650, null), false, R.drawable.msg_markunread, true);
            return;
        }
        TLRPC.Chat O0 = getMessagesController().O0(Long.valueOf(this.B0.linked_monoforum_id));
        if (l != null) {
            j = l.longValue();
        } else if (O0 != null) {
            j = O0.send_paid_messages_stars;
        }
        this.P.u(qo6.M0(2131746660, null), wib.j1(false, qo6.a0(null, null, 2131746634, Long.valueOf(j)), 0.66f, null), false, R.drawable.msg_markunread, true);
    }

    @Override // d06
    public final void L(float f) {
        RadialProgressView radialProgressView = this.n;
        if (radialProgressView == null) {
            return;
        }
        radialProgressView.setProgress(f);
    }

    @Override // d06
    public final void U(boolean z, boolean z2) {
        RadialProgressView radialProgressView = this.n;
        if (radialProgressView == null) {
            return;
        }
        radialProgressView.setProgress(0.0f);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(ord.g6));
        hashSet.add(Integer.valueOf(ord.qj));
        hashSet.add(Integer.valueOf(ord.pj));
        hashSet.add(Integer.valueOf(ord.oj));
        hashSet.add(Integer.valueOf(ord.O7));
        hashSet.add(Integer.valueOf(ord.N7));
        hashSet.add(Integer.valueOf(ord.M7));
        hashSet.add(Integer.valueOf(ord.L7));
        hashSet.add(Integer.valueOf(ord.K7));
        hashSet.add(Integer.valueOf(ord.J7));
        hashSet.add(Integer.valueOf(ord.I7));
        hashSet.add(Integer.valueOf(ord.D7));
        hashSet.add(Integer.valueOf(ord.v6));
        hashSet.add(Integer.valueOf(ord.V6));
        hashSet.add(Integer.valueOf(ord.t6));
        hashSet.add(Integer.valueOf(ord.n8));
        hashSet.add(Integer.valueOf(ord.u8));
        hashSet.add(Integer.valueOf(ord.p8));
    }

    @Override // d06
    public final void b0(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, TLRPC.VideoSize videoSize) {
        an.h3(new al1(this, photoSize2, inputFile, inputFile2, videoSize, photoSize, d, str));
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
    /* JADX WARN: Removed duplicated region for block: B:261:0x1083  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x1090  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x10f2  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x111e  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x1126  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x10f7  */
    /* JADX WARN: Type inference failed for: r22v10 */
    /* JADX WARN: Type inference failed for: r22v12 */
    /* JADX WARN: Type inference failed for: r22v13 */
    /* JADX WARN: Type inference failed for: r22v4, types: [boolean] */
    @Override // org.telegram.ui.ActionBar.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View createView(Context context) {
        ?? r22;
        int i;
        int i2;
        Context context2;
        Integer num;
        final cd2 cd2Var;
        msd msdVar;
        int i3;
        int i4;
        Integer num2;
        boolean z;
        CharSequence j1;
        TL_bots.BotInfo botInfo;
        TL_bots.BotInfo botInfo2;
        TLRPC.Chat chat;
        TLRPC.User user;
        final cd2 cd2Var2;
        TLRPC.Chat chat2;
        TLRPC.ChatFull chatFull;
        long j;
        long j2;
        boolean z2;
        String format;
        int i5;
        boolean z3;
        hod hodVar;
        hod hodVar2;
        int i6;
        hod hodVar3;
        hod hodVar4;
        hod hodVar5;
        hod hodVar6;
        TLRPC.ChatFull chatFull2;
        int i7;
        Context context3;
        FrameLayout frameLayout;
        TLRPC.ChatFull chatFull3;
        final byte b = 1;
        setHasOwnBackground(true);
        b14 b14Var = this.w;
        if (b14Var != null) {
            b14Var.q();
        }
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setActionBarMenuOnItemClick(new u8(this, (byte) 25));
        z01 z01Var = new z01(this, context, (byte) 2);
        z01Var.setOnTouchListener(new q72((byte) 1));
        this.fragmentView = z01Var;
        t1 t1Var = new t1(context, (byte) 9);
        this.x = t1Var;
        lga lgaVar = new lga(context, this.x, this.resourceProvider, false);
        this.y = lgaVar;
        lgaVar.setFillViewport(true);
        this.y.setDrawBackground(true);
        z01Var.addView(this.y, tzg.c(-1.0f, -1));
        this.y.addView(t1Var, new FrameLayout.LayoutParams(-1, -2));
        t1Var.setOrientation(1);
        this.simpleActionBar.setTitle(qo6.L0(2131752346));
        LinearLayout linearLayout = new LinearLayout(context);
        this.d = linearLayout;
        linearLayout.setOrientation(1);
        LinearLayout linearLayout2 = this.d;
        int i8 = ord.X5;
        qsd.h(i8, null, linearLayout2);
        t1Var.addView(this.d, tzg.o(-1, -2));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.d.addView(frameLayout2, tzg.o(-1, -2));
        byte b2 = 3;
        ee0 ee0Var = new ee0(b2, context, this);
        this.e = ee0Var;
        ee0Var.setRoundRadius(this.J0 ? an.M(16.0f) : an.M(32.0f));
        if (this.H0 != null || yg2.d(this.B0)) {
            ee0 ee0Var2 = this.e;
            boolean z4 = qo6.a0;
            frameLayout2.addView(ee0Var2, tzg.d(64, 64.0f, (z4 ? 5 : 3) | 48, z4 ? 0.0f : 16.0f, 12.0f, z4 ? 16.0f : 0.0f, 8.0f));
            Paint paint = new Paint(1);
            paint.setColor(1426063360);
            ya1 ya1Var = new ya1(this, context, paint, b2);
            this.f = ya1Var;
            boolean z5 = qo6.a0;
            frameLayout2.addView(ya1Var, tzg.d(64, 64.0f, (z5 ? 5 : 3) | 48, z5 ? 0.0f : 16.0f, 12.0f, z5 ? 16.0f : 0.0f, 8.0f));
            RadialProgressView radialProgressView = new RadialProgressView(context);
            this.n = radialProgressView;
            radialProgressView.setSize(an.M(30.0f));
            this.n.setProgressColor(-1);
            this.n.setNoProgress(false);
            RadialProgressView radialProgressView2 = this.n;
            boolean z6 = qo6.a0;
            frameLayout2.addView(radialProgressView2, tzg.d(64, 64.0f, (z6 ? 5 : 3) | 48, z6 ? 0.0f : 16.0f, 12.0f, z6 ? 16.0f : 0.0f, 8.0f));
            A0(false, false);
            this.d.setOnClickListener(new View.OnClickListener(this) { // from class: oc2
                public final /* synthetic */ cd2 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b3 = b;
                    oz5 oz5Var = null;
                    byte b4 = 4;
                    cd2 cd2Var3 = this.b;
                    switch (b3) {
                        case 0:
                            Bundle i9 = de9.i(9, "chatMode");
                            i9.putLong("chat_id", cd2Var3.A0);
                            i9.putLong("welcome_messages_chat_id", cd2Var3.A0);
                            cd2Var3.presentFragment(new rx1(i9));
                            break;
                        case 1:
                            yc2 yc2Var = cd2Var3.V0;
                            long j3 = cd2Var3.G0;
                            if (!cd2Var3.s.g()) {
                                TLRPC.User b22 = j3 == 0 ? null : cd2Var3.getMessagesController().b2(Long.valueOf(j3));
                                if (b22 == null) {
                                    TLRPC.Chat O0 = cd2Var3.getMessagesController().O0(Long.valueOf(cd2Var3.A0));
                                    TLRPC.ChatPhoto chatPhoto = O0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.s0().U1(null, cd2Var3, null);
                                        TLRPC.ChatPhoto chatPhoto2 = O0.photo;
                                        int i10 = chatPhoto2.dc_id;
                                        if (i10 != 0) {
                                            chatPhoto2.photo_big.dc_id = i10;
                                        }
                                        TLRPC.ChatFull chatFull4 = cd2Var3.C0;
                                        if (chatFull4 != null) {
                                            TLRPC.Photo photo = chatFull4.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                oz5Var = oz5.j(cd2Var3.C0.chat_photo.video_sizes.get(0), cd2Var3.C0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.s0().n1(null, O0.photo.photo_big, null, oz5Var, null, null, null, 0, yc2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = b22.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.s0().U1(null, cd2Var3, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = b22.photo;
                                        int i11 = userProfilePhoto2.dc_id;
                                        if (i11 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i11;
                                        }
                                        PhotoViewer.s0().n1(null, b22.photo.photo_big, null, null, null, null, null, 0, yc2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", cd2Var3.A0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            hk2 hk2Var = new hk2(bundle);
                            hk2Var.J0(cd2Var3.C0);
                            cd2Var3.presentFragment(hk2Var);
                            break;
                        case 3:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", cd2Var3.A0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            hk2 hk2Var2 = new hk2(bundle2);
                            hk2Var2.J0(cd2Var3.C0);
                            cd2Var3.presentFragment(hk2Var2);
                            break;
                        case 4:
                            cd2Var3.presentFragment(new hx0(cd2Var3.A0));
                            break;
                        case 5:
                            cd2Var3.presentFragment(new lj1(-cd2Var3.A0));
                            break;
                        case 6:
                            cd2Var3.presentFragment(new ui1(cd2Var3.B0));
                            break;
                        case 7:
                            cd2Var3.presentFragment(elb.m0(cd2Var3.B0, false));
                            break;
                        case 8:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", cd2Var3.G0);
                            cd2Var3.presentFragment(new uh1(bundle3));
                            break;
                        case 9:
                            cd2Var3.presentFragment(new fc(cd2Var3.G0));
                            break;
                        case 10:
                            g31.u(view.getContext(), "https://t.me/BotFather?start=" + cd2.m0(cd2Var3.H0) + "-intro");
                            break;
                        case 11:
                            g31.u(view.getContext(), "https://t.me/BotFather?start=" + cd2.m0(cd2Var3.H0) + "-commands");
                            break;
                        case 12:
                            cd2Var3.v0();
                            break;
                        case 13:
                            g31.u(view.getContext(), "https://t.me/BotFather?start=" + cd2.m0(cd2Var3.H0));
                            break;
                        case 14:
                            cd2Var3.q0();
                            break;
                        case 15:
                            cd2 cd2Var4 = this.b;
                            dl.r(cd2Var4, false, cd2Var4.B0, null, false, true, true, false, new uc2(cd2Var4, (byte) 5));
                            break;
                        case 16:
                            if (an.L1(cd2Var3)) {
                                xp6 xp6Var = new xp6(4);
                                xp6Var.p0 = -cd2Var3.A0;
                                TLRPC.ChatFull chatFull5 = cd2Var3.C0;
                                if (chatFull5 != null) {
                                    a2c a2cVar = chatFull5.location;
                                    if (a2cVar instanceof b2c) {
                                        xp6Var.L0 = (b2c) a2cVar;
                                    }
                                }
                                xp6Var.P0 = new uc2(cd2Var3, (byte) 7);
                                cd2Var3.presentFragment(xp6Var);
                                break;
                            }
                            break;
                        case 17:
                            long j4 = cd2Var3.A0;
                            hod hodVar7 = cd2Var3.L;
                            qd2 qd2Var = new qd2(j4, hodVar7 != null && hodVar7.getVisibility() == 0);
                            TLRPC.ChatFull chatFull6 = cd2Var3.C0;
                            qd2Var.c0 = chatFull6;
                            if (chatFull6 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    qd2Var.p0 = tL_chatInviteExported;
                                } else {
                                    qd2Var.l0(false);
                                }
                            }
                            cd2Var3.presentFragment(qd2Var);
                            break;
                        case 18:
                            qd2 qd2Var2 = new qd2(cd2Var3.A0, false);
                            qd2Var2.u0 = true;
                            cd2Var3.presentFragment(qd2Var2);
                            break;
                        case 19:
                            long j5 = cd2Var3.A0;
                            le2 le2Var = new le2(null);
                            le2Var.w = new ArrayList();
                            le2Var.S = false;
                            le2Var.T = false;
                            le2Var.I = j5;
                            TLRPC.Chat O02 = le2Var.getMessagesController().O0(Long.valueOf(j5));
                            le2Var.f = O02;
                            le2Var.s = yg2.T(O02) && !le2Var.f.megagroup;
                            le2Var.h = cd2Var3.C0;
                            cd2Var3.presentFragment(le2Var);
                            break;
                        case 20:
                            g09 g09Var = new g09(cd2Var3.A0);
                            g09Var.s = new uc2(cd2Var3, b4);
                            cd2Var3.presentFragment(g09Var);
                            break;
                        case 21:
                            cd2Var3.n0();
                            break;
                        case 22:
                            ho5 ho5Var = new ho5(-cd2Var3.B0.id);
                            ho5Var.c = cd2Var3.Q0;
                            ho5Var.p0 = cd2Var3;
                            cd2Var3.presentFragment(ho5Var);
                            break;
                        case 23:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", cd2Var3.A0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(cd2Var3.N0 || cd2Var3.B0.gigagroup) || yg2.Y(cd2Var3.B0)) ? 3 : 0);
                            hk2 hk2Var3 = new hk2(bundle4);
                            hk2Var3.J0(cd2Var3.C0);
                            cd2Var3.presentFragment(hk2Var3);
                            break;
                        case 24:
                            jx6 jx6Var = new jx6(cd2Var3.A0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = cd2Var3.C0;
                            jx6Var.u0(chatFull7, chatFull7.exported_invite);
                            cd2Var3.presentFragment(jx6Var);
                            break;
                        default:
                            if (!yg2.V(cd2Var3.B0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", cd2Var3.A0);
                                ih2 ih2Var = new ih2(bundle5);
                                TLRPC.ChatFull chatFull8 = cd2Var3.C0;
                                ih2Var.b = chatFull8;
                                if (chatFull8 != null) {
                                    if (ih2Var.a == null) {
                                        ih2Var.a = ih2Var.getMessagesController().O0(Long.valueOf(ih2Var.c));
                                    }
                                    ih2Var.d = new ArrayList();
                                    e2c e2cVar = chatFull8.available_reactions;
                                    if (e2cVar instanceof f2c) {
                                        ih2Var.w = (byte) 0;
                                    } else if (e2cVar instanceof g2c) {
                                        ih2Var.w = (byte) 2;
                                    } else if (e2cVar instanceof h2c) {
                                        h2c h2cVar = (h2c) e2cVar;
                                        while (r9 < h2cVar.reactions.size()) {
                                            if (h2cVar.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                ih2Var.d.add(((TLRPC.TL_reactionEmoji) h2cVar.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        ih2Var.w = (byte) 1;
                                    }
                                }
                                cd2Var3.presentFragment(ih2Var);
                                break;
                            } else {
                                cd2Var3.presentFragment(new nc2(cd2Var3.A0, cd2Var3.C0));
                                break;
                            }
                    }
                }
            });
        } else {
            ee0 ee0Var3 = this.e;
            boolean z7 = qo6.a0;
            frameLayout2.addView(ee0Var3, tzg.d(64, 64.0f, (z7 ? 5 : 3) | 48, z7 ? 0.0f : 16.0f, 12.0f, z7 ? 16.0f : 0.0f, 12.0f));
        }
        b14 b14Var2 = new b14(context, z01Var, this);
        this.w = b14Var2;
        long j3 = this.G0;
        if (j3 != 0) {
            r22 = 0;
            b14Var2.setHint(qo6.L0(2131752967));
        } else if (this.N0) {
            b14Var2.setHint(qo6.M0(2131751047, "EnterChannelName"));
            r22 = false;
        } else {
            b14Var2.setHint(qo6.M0(2131749064, "GroupName"));
            r22 = false;
        }
        b14 b14Var3 = this.w;
        TLRPC.Chat chat3 = this.B0;
        b14Var3.setEnabled((chat3 != null || yg2.d(chat3)) ? true : r22);
        b14 b14Var4 = this.w;
        b14Var4.setFocusable(b14Var4.isEnabled());
        this.w.getEditText().addTextChangedListener(new d7(this, (byte) 10));
        InputFilter[] inputFilterArr = new InputFilter[1];
        inputFilterArr[r22] = new InputFilter.LengthFilter(128);
        this.w.setFilters(inputFilterArr);
        b14 b14Var5 = this.w;
        boolean z8 = qo6.a0;
        frameLayout2.addView(b14Var5, tzg.d(-1, -2.0f, 16, z8 ? 5.0f : 96.0f, 0.0f, z8 ? 96.0f : 5.0f, 0.0f));
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.H = linearLayout3;
        linearLayout3.setOrientation(1);
        t1Var.addView(this.H, tzg.o(-1, -2));
        final byte b3 = 12;
        if (this.H0 != null || yg2.d(this.B0)) {
            zc2 zc2Var = new zc2(context);
            this.g0 = zc2Var;
            qsd.Q(zc2Var, ord.L0(r22), null, qsd.M(ord.c6));
            this.g0.g(ord.p6, ord.o6);
            this.g0.setOnClickListener(new View.OnClickListener(this) { // from class: oc2
                public final /* synthetic */ cd2 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b32 = b3;
                    oz5 oz5Var = null;
                    byte b4 = 4;
                    cd2 cd2Var3 = this.b;
                    switch (b32) {
                        case 0:
                            Bundle i9 = de9.i(9, "chatMode");
                            i9.putLong("chat_id", cd2Var3.A0);
                            i9.putLong("welcome_messages_chat_id", cd2Var3.A0);
                            cd2Var3.presentFragment(new rx1(i9));
                            break;
                        case 1:
                            yc2 yc2Var = cd2Var3.V0;
                            long j32 = cd2Var3.G0;
                            if (!cd2Var3.s.g()) {
                                TLRPC.User b22 = j32 == 0 ? null : cd2Var3.getMessagesController().b2(Long.valueOf(j32));
                                if (b22 == null) {
                                    TLRPC.Chat O0 = cd2Var3.getMessagesController().O0(Long.valueOf(cd2Var3.A0));
                                    TLRPC.ChatPhoto chatPhoto = O0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.s0().U1(null, cd2Var3, null);
                                        TLRPC.ChatPhoto chatPhoto2 = O0.photo;
                                        int i10 = chatPhoto2.dc_id;
                                        if (i10 != 0) {
                                            chatPhoto2.photo_big.dc_id = i10;
                                        }
                                        TLRPC.ChatFull chatFull4 = cd2Var3.C0;
                                        if (chatFull4 != null) {
                                            TLRPC.Photo photo = chatFull4.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                oz5Var = oz5.j(cd2Var3.C0.chat_photo.video_sizes.get(0), cd2Var3.C0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.s0().n1(null, O0.photo.photo_big, null, oz5Var, null, null, null, 0, yc2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = b22.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.s0().U1(null, cd2Var3, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = b22.photo;
                                        int i11 = userProfilePhoto2.dc_id;
                                        if (i11 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i11;
                                        }
                                        PhotoViewer.s0().n1(null, b22.photo.photo_big, null, null, null, null, null, 0, yc2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", cd2Var3.A0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            hk2 hk2Var = new hk2(bundle);
                            hk2Var.J0(cd2Var3.C0);
                            cd2Var3.presentFragment(hk2Var);
                            break;
                        case 3:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", cd2Var3.A0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            hk2 hk2Var2 = new hk2(bundle2);
                            hk2Var2.J0(cd2Var3.C0);
                            cd2Var3.presentFragment(hk2Var2);
                            break;
                        case 4:
                            cd2Var3.presentFragment(new hx0(cd2Var3.A0));
                            break;
                        case 5:
                            cd2Var3.presentFragment(new lj1(-cd2Var3.A0));
                            break;
                        case 6:
                            cd2Var3.presentFragment(new ui1(cd2Var3.B0));
                            break;
                        case 7:
                            cd2Var3.presentFragment(elb.m0(cd2Var3.B0, false));
                            break;
                        case 8:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", cd2Var3.G0);
                            cd2Var3.presentFragment(new uh1(bundle3));
                            break;
                        case 9:
                            cd2Var3.presentFragment(new fc(cd2Var3.G0));
                            break;
                        case 10:
                            g31.u(view.getContext(), "https://t.me/BotFather?start=" + cd2.m0(cd2Var3.H0) + "-intro");
                            break;
                        case 11:
                            g31.u(view.getContext(), "https://t.me/BotFather?start=" + cd2.m0(cd2Var3.H0) + "-commands");
                            break;
                        case 12:
                            cd2Var3.v0();
                            break;
                        case 13:
                            g31.u(view.getContext(), "https://t.me/BotFather?start=" + cd2.m0(cd2Var3.H0));
                            break;
                        case 14:
                            cd2Var3.q0();
                            break;
                        case 15:
                            cd2 cd2Var4 = this.b;
                            dl.r(cd2Var4, false, cd2Var4.B0, null, false, true, true, false, new uc2(cd2Var4, (byte) 5));
                            break;
                        case 16:
                            if (an.L1(cd2Var3)) {
                                xp6 xp6Var = new xp6(4);
                                xp6Var.p0 = -cd2Var3.A0;
                                TLRPC.ChatFull chatFull5 = cd2Var3.C0;
                                if (chatFull5 != null) {
                                    a2c a2cVar = chatFull5.location;
                                    if (a2cVar instanceof b2c) {
                                        xp6Var.L0 = (b2c) a2cVar;
                                    }
                                }
                                xp6Var.P0 = new uc2(cd2Var3, (byte) 7);
                                cd2Var3.presentFragment(xp6Var);
                                break;
                            }
                            break;
                        case 17:
                            long j4 = cd2Var3.A0;
                            hod hodVar7 = cd2Var3.L;
                            qd2 qd2Var = new qd2(j4, hodVar7 != null && hodVar7.getVisibility() == 0);
                            TLRPC.ChatFull chatFull6 = cd2Var3.C0;
                            qd2Var.c0 = chatFull6;
                            if (chatFull6 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    qd2Var.p0 = tL_chatInviteExported;
                                } else {
                                    qd2Var.l0(false);
                                }
                            }
                            cd2Var3.presentFragment(qd2Var);
                            break;
                        case 18:
                            qd2 qd2Var2 = new qd2(cd2Var3.A0, false);
                            qd2Var2.u0 = true;
                            cd2Var3.presentFragment(qd2Var2);
                            break;
                        case 19:
                            long j5 = cd2Var3.A0;
                            le2 le2Var = new le2(null);
                            le2Var.w = new ArrayList();
                            le2Var.S = false;
                            le2Var.T = false;
                            le2Var.I = j5;
                            TLRPC.Chat O02 = le2Var.getMessagesController().O0(Long.valueOf(j5));
                            le2Var.f = O02;
                            le2Var.s = yg2.T(O02) && !le2Var.f.megagroup;
                            le2Var.h = cd2Var3.C0;
                            cd2Var3.presentFragment(le2Var);
                            break;
                        case 20:
                            g09 g09Var = new g09(cd2Var3.A0);
                            g09Var.s = new uc2(cd2Var3, b4);
                            cd2Var3.presentFragment(g09Var);
                            break;
                        case 21:
                            cd2Var3.n0();
                            break;
                        case 22:
                            ho5 ho5Var = new ho5(-cd2Var3.B0.id);
                            ho5Var.c = cd2Var3.Q0;
                            ho5Var.p0 = cd2Var3;
                            cd2Var3.presentFragment(ho5Var);
                            break;
                        case 23:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", cd2Var3.A0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(cd2Var3.N0 || cd2Var3.B0.gigagroup) || yg2.Y(cd2Var3.B0)) ? 3 : 0);
                            hk2 hk2Var3 = new hk2(bundle4);
                            hk2Var3.J0(cd2Var3.C0);
                            cd2Var3.presentFragment(hk2Var3);
                            break;
                        case 24:
                            jx6 jx6Var = new jx6(cd2Var3.A0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = cd2Var3.C0;
                            jx6Var.u0(chatFull7, chatFull7.exported_invite);
                            cd2Var3.presentFragment(jx6Var);
                            break;
                        default:
                            if (!yg2.V(cd2Var3.B0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", cd2Var3.A0);
                                ih2 ih2Var = new ih2(bundle5);
                                TLRPC.ChatFull chatFull8 = cd2Var3.C0;
                                ih2Var.b = chatFull8;
                                if (chatFull8 != null) {
                                    if (ih2Var.a == null) {
                                        ih2Var.a = ih2Var.getMessagesController().O0(Long.valueOf(ih2Var.c));
                                    }
                                    ih2Var.d = new ArrayList();
                                    e2c e2cVar = chatFull8.available_reactions;
                                    if (e2cVar instanceof f2c) {
                                        ih2Var.w = (byte) 0;
                                    } else if (e2cVar instanceof g2c) {
                                        ih2Var.w = (byte) 2;
                                    } else if (e2cVar instanceof h2c) {
                                        h2c h2cVar = (h2c) e2cVar;
                                        while (r9 < h2cVar.reactions.size()) {
                                            if (h2cVar.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                ih2Var.d.add(((TLRPC.TL_reactionEmoji) h2cVar.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        ih2Var.w = (byte) 1;
                                    }
                                }
                                cd2Var3.presentFragment(ih2Var);
                                break;
                            } else {
                                cd2Var3.presentFragment(new nc2(cd2Var3.A0, cd2Var3.C0));
                                break;
                            }
                    }
                }
            });
            this.H.addView(this.g0, tzg.o(-1, -2));
        }
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.I = editTextBoldCursor;
        editTextBoldCursor.setTextSize(1, 16.0f);
        qsd.E(this.I, ord.B6);
        EditTextBoldCursor editTextBoldCursor2 = this.I;
        int i9 = ord.A6;
        qsd.X(editTextBoldCursor2, i9, null);
        int i10 = r22;
        this.I.setPadding(i10, i10, i10, an.M(6.0f));
        this.I.setBackgroundDrawable(null);
        this.I.setGravity(qo6.a0 ? 5 : 3);
        this.I.setInputType(180225);
        this.I.setImeOptions(6);
        this.I.setEnabled(this.H0 != null || yg2.d(this.B0));
        EditTextBoldCursor editTextBoldCursor3 = this.I;
        editTextBoldCursor3.setFocusable(editTextBoldCursor3.isEnabled());
        this.I.setFilters(new InputFilter[]{new InputFilter.LengthFilter(e38.d4)});
        this.I.setHint(qo6.M0(2131751383, "DescriptionOptionalPlaceholder"));
        qsd.u(this.I, i9);
        this.I.setCursorSize(an.M(20.0f));
        this.I.setCursorWidth(1.5f);
        boolean isEnabled = this.I.isEnabled();
        LinearLayout linearLayout4 = this.H;
        EditTextBoldCursor editTextBoldCursor4 = this.I;
        if (isEnabled) {
            linearLayout4.addView(editTextBoldCursor4, tzg.k(23.0f, 15.0f, 23.0f, 9.0f, -1, -2));
        } else {
            linearLayout4.addView(editTextBoldCursor4, tzg.k(23.0f, 12.0f, 23.0f, 6.0f, -1, -2));
        }
        this.I.setOnEditorActionListener(new t6(this, (byte) 8));
        this.I.addTextChangedListener(new ad2());
        iva ivaVar = new iva(context);
        this.K = ivaVar;
        t1Var.addView(ivaVar, tzg.o(-1, -2));
        LinearLayout linearLayout5 = new LinearLayout(context);
        this.J = linearLayout5;
        linearLayout5.setOrientation(1);
        t1Var.addView(this.J, tzg.o(-1, -2));
        TLRPC.Chat chat4 = this.B0;
        if (chat4 != null) {
            if (chat4.megagroup && ((chatFull3 = this.C0) == null || chatFull3.can_set_location)) {
                hod hodVar7 = new hod(context);
                this.L = hodVar7;
                qsd.Q(hodVar7, ord.L0(true), qsd.M(i8), qsd.M(ord.c6));
                this.J.addView(this.L, tzg.o(-1, -2));
                final byte b4 = 16;
                this.L.setOnClickListener(new View.OnClickListener(this) { // from class: oc2
                    public final /* synthetic */ cd2 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b32 = b4;
                        oz5 oz5Var = null;
                        byte b42 = 4;
                        cd2 cd2Var3 = this.b;
                        switch (b32) {
                            case 0:
                                Bundle i92 = de9.i(9, "chatMode");
                                i92.putLong("chat_id", cd2Var3.A0);
                                i92.putLong("welcome_messages_chat_id", cd2Var3.A0);
                                cd2Var3.presentFragment(new rx1(i92));
                                break;
                            case 1:
                                yc2 yc2Var = cd2Var3.V0;
                                long j32 = cd2Var3.G0;
                                if (!cd2Var3.s.g()) {
                                    TLRPC.User b22 = j32 == 0 ? null : cd2Var3.getMessagesController().b2(Long.valueOf(j32));
                                    if (b22 == null) {
                                        TLRPC.Chat O0 = cd2Var3.getMessagesController().O0(Long.valueOf(cd2Var3.A0));
                                        TLRPC.ChatPhoto chatPhoto = O0.photo;
                                        if (chatPhoto != null && chatPhoto.photo_big != null) {
                                            PhotoViewer.s0().U1(null, cd2Var3, null);
                                            TLRPC.ChatPhoto chatPhoto2 = O0.photo;
                                            int i102 = chatPhoto2.dc_id;
                                            if (i102 != 0) {
                                                chatPhoto2.photo_big.dc_id = i102;
                                            }
                                            TLRPC.ChatFull chatFull4 = cd2Var3.C0;
                                            if (chatFull4 != null) {
                                                TLRPC.Photo photo = chatFull4.chat_photo;
                                                if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                    oz5Var = oz5.j(cd2Var3.C0.chat_photo.video_sizes.get(0), cd2Var3.C0.chat_photo);
                                                }
                                            }
                                            PhotoViewer.s0().n1(null, O0.photo.photo_big, null, oz5Var, null, null, null, 0, yc2Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    } else {
                                        TLRPC.UserProfilePhoto userProfilePhoto = b22.photo;
                                        if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                            PhotoViewer.s0().U1(null, cd2Var3, null);
                                            TLRPC.UserProfilePhoto userProfilePhoto2 = b22.photo;
                                            int i11 = userProfilePhoto2.dc_id;
                                            if (i11 != 0) {
                                                userProfilePhoto2.photo_big.dc_id = i11;
                                            }
                                            PhotoViewer.s0().n1(null, b22.photo.photo_big, null, null, null, null, null, 0, yc2Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    }
                                }
                                break;
                            case 2:
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", cd2Var3.A0);
                                bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                hk2 hk2Var = new hk2(bundle);
                                hk2Var.J0(cd2Var3.C0);
                                cd2Var3.presentFragment(hk2Var);
                                break;
                            case 3:
                                Bundle bundle2 = new Bundle();
                                bundle2.putLong("chat_id", cd2Var3.A0);
                                bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                hk2 hk2Var2 = new hk2(bundle2);
                                hk2Var2.J0(cd2Var3.C0);
                                cd2Var3.presentFragment(hk2Var2);
                                break;
                            case 4:
                                cd2Var3.presentFragment(new hx0(cd2Var3.A0));
                                break;
                            case 5:
                                cd2Var3.presentFragment(new lj1(-cd2Var3.A0));
                                break;
                            case 6:
                                cd2Var3.presentFragment(new ui1(cd2Var3.B0));
                                break;
                            case 7:
                                cd2Var3.presentFragment(elb.m0(cd2Var3.B0, false));
                                break;
                            case 8:
                                Bundle bundle3 = new Bundle();
                                bundle3.putLong("bot_id", cd2Var3.G0);
                                cd2Var3.presentFragment(new uh1(bundle3));
                                break;
                            case 9:
                                cd2Var3.presentFragment(new fc(cd2Var3.G0));
                                break;
                            case 10:
                                g31.u(view.getContext(), "https://t.me/BotFather?start=" + cd2.m0(cd2Var3.H0) + "-intro");
                                break;
                            case 11:
                                g31.u(view.getContext(), "https://t.me/BotFather?start=" + cd2.m0(cd2Var3.H0) + "-commands");
                                break;
                            case 12:
                                cd2Var3.v0();
                                break;
                            case 13:
                                g31.u(view.getContext(), "https://t.me/BotFather?start=" + cd2.m0(cd2Var3.H0));
                                break;
                            case 14:
                                cd2Var3.q0();
                                break;
                            case 15:
                                cd2 cd2Var4 = this.b;
                                dl.r(cd2Var4, false, cd2Var4.B0, null, false, true, true, false, new uc2(cd2Var4, (byte) 5));
                                break;
                            case 16:
                                if (an.L1(cd2Var3)) {
                                    xp6 xp6Var = new xp6(4);
                                    xp6Var.p0 = -cd2Var3.A0;
                                    TLRPC.ChatFull chatFull5 = cd2Var3.C0;
                                    if (chatFull5 != null) {
                                        a2c a2cVar = chatFull5.location;
                                        if (a2cVar instanceof b2c) {
                                            xp6Var.L0 = (b2c) a2cVar;
                                        }
                                    }
                                    xp6Var.P0 = new uc2(cd2Var3, (byte) 7);
                                    cd2Var3.presentFragment(xp6Var);
                                    break;
                                }
                                break;
                            case 17:
                                long j4 = cd2Var3.A0;
                                hod hodVar72 = cd2Var3.L;
                                qd2 qd2Var = new qd2(j4, hodVar72 != null && hodVar72.getVisibility() == 0);
                                TLRPC.ChatFull chatFull6 = cd2Var3.C0;
                                qd2Var.c0 = chatFull6;
                                if (chatFull6 != null) {
                                    TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                    if (tL_chatInviteExported != null) {
                                        qd2Var.p0 = tL_chatInviteExported;
                                    } else {
                                        qd2Var.l0(false);
                                    }
                                }
                                cd2Var3.presentFragment(qd2Var);
                                break;
                            case 18:
                                qd2 qd2Var2 = new qd2(cd2Var3.A0, false);
                                qd2Var2.u0 = true;
                                cd2Var3.presentFragment(qd2Var2);
                                break;
                            case 19:
                                long j5 = cd2Var3.A0;
                                le2 le2Var = new le2(null);
                                le2Var.w = new ArrayList();
                                le2Var.S = false;
                                le2Var.T = false;
                                le2Var.I = j5;
                                TLRPC.Chat O02 = le2Var.getMessagesController().O0(Long.valueOf(j5));
                                le2Var.f = O02;
                                le2Var.s = yg2.T(O02) && !le2Var.f.megagroup;
                                le2Var.h = cd2Var3.C0;
                                cd2Var3.presentFragment(le2Var);
                                break;
                            case 20:
                                g09 g09Var = new g09(cd2Var3.A0);
                                g09Var.s = new uc2(cd2Var3, b42);
                                cd2Var3.presentFragment(g09Var);
                                break;
                            case 21:
                                cd2Var3.n0();
                                break;
                            case 22:
                                ho5 ho5Var = new ho5(-cd2Var3.B0.id);
                                ho5Var.c = cd2Var3.Q0;
                                ho5Var.p0 = cd2Var3;
                                cd2Var3.presentFragment(ho5Var);
                                break;
                            case 23:
                                Bundle bundle4 = new Bundle();
                                bundle4.putLong("chat_id", cd2Var3.A0);
                                bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(cd2Var3.N0 || cd2Var3.B0.gigagroup) || yg2.Y(cd2Var3.B0)) ? 3 : 0);
                                hk2 hk2Var3 = new hk2(bundle4);
                                hk2Var3.J0(cd2Var3.C0);
                                cd2Var3.presentFragment(hk2Var3);
                                break;
                            case 24:
                                jx6 jx6Var = new jx6(cd2Var3.A0, 0, 0L);
                                TLRPC.ChatFull chatFull7 = cd2Var3.C0;
                                jx6Var.u0(chatFull7, chatFull7.exported_invite);
                                cd2Var3.presentFragment(jx6Var);
                                break;
                            default:
                                if (!yg2.V(cd2Var3.B0)) {
                                    Bundle bundle5 = new Bundle();
                                    bundle5.putLong("chat_id", cd2Var3.A0);
                                    ih2 ih2Var = new ih2(bundle5);
                                    TLRPC.ChatFull chatFull8 = cd2Var3.C0;
                                    ih2Var.b = chatFull8;
                                    if (chatFull8 != null) {
                                        if (ih2Var.a == null) {
                                            ih2Var.a = ih2Var.getMessagesController().O0(Long.valueOf(ih2Var.c));
                                        }
                                        ih2Var.d = new ArrayList();
                                        e2c e2cVar = chatFull8.available_reactions;
                                        if (e2cVar instanceof f2c) {
                                            ih2Var.w = (byte) 0;
                                        } else if (e2cVar instanceof g2c) {
                                            ih2Var.w = (byte) 2;
                                        } else if (e2cVar instanceof h2c) {
                                            h2c h2cVar = (h2c) e2cVar;
                                            while (r9 < h2cVar.reactions.size()) {
                                                if (h2cVar.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                    ih2Var.d.add(((TLRPC.TL_reactionEmoji) h2cVar.reactions.get(r9)).emoticon);
                                                }
                                                r9++;
                                            }
                                            ih2Var.w = (byte) 1;
                                        }
                                    }
                                    cd2Var3.presentFragment(ih2Var);
                                    break;
                                } else {
                                    cd2Var3.presentFragment(new nc2(cd2Var3.A0, cd2Var3.C0));
                                    break;
                                }
                        }
                    }
                });
            }
            TLRPC.Chat chat5 = this.B0;
            if (chat5.creator) {
                TLRPC.ChatFull chatFull4 = this.C0;
                if (chatFull4 == null || chatFull4.can_set_username) {
                    hod hodVar8 = new hod(context);
                    this.M = hodVar8;
                    qsd.Q(hodVar8, ord.L0(true), qsd.M(i8), qsd.M(ord.c6));
                    this.J.addView(this.M, tzg.o(-1, -2));
                    final byte b5 = 17;
                    this.M.setOnClickListener(new View.OnClickListener(this) { // from class: oc2
                        public final /* synthetic */ cd2 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b32 = b5;
                            oz5 oz5Var = null;
                            byte b42 = 4;
                            cd2 cd2Var3 = this.b;
                            switch (b32) {
                                case 0:
                                    Bundle i92 = de9.i(9, "chatMode");
                                    i92.putLong("chat_id", cd2Var3.A0);
                                    i92.putLong("welcome_messages_chat_id", cd2Var3.A0);
                                    cd2Var3.presentFragment(new rx1(i92));
                                    break;
                                case 1:
                                    yc2 yc2Var = cd2Var3.V0;
                                    long j32 = cd2Var3.G0;
                                    if (!cd2Var3.s.g()) {
                                        TLRPC.User b22 = j32 == 0 ? null : cd2Var3.getMessagesController().b2(Long.valueOf(j32));
                                        if (b22 == null) {
                                            TLRPC.Chat O0 = cd2Var3.getMessagesController().O0(Long.valueOf(cd2Var3.A0));
                                            TLRPC.ChatPhoto chatPhoto = O0.photo;
                                            if (chatPhoto != null && chatPhoto.photo_big != null) {
                                                PhotoViewer.s0().U1(null, cd2Var3, null);
                                                TLRPC.ChatPhoto chatPhoto2 = O0.photo;
                                                int i102 = chatPhoto2.dc_id;
                                                if (i102 != 0) {
                                                    chatPhoto2.photo_big.dc_id = i102;
                                                }
                                                TLRPC.ChatFull chatFull42 = cd2Var3.C0;
                                                if (chatFull42 != null) {
                                                    TLRPC.Photo photo = chatFull42.chat_photo;
                                                    if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                        oz5Var = oz5.j(cd2Var3.C0.chat_photo.video_sizes.get(0), cd2Var3.C0.chat_photo);
                                                    }
                                                }
                                                PhotoViewer.s0().n1(null, O0.photo.photo_big, null, oz5Var, null, null, null, 0, yc2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        } else {
                                            TLRPC.UserProfilePhoto userProfilePhoto = b22.photo;
                                            if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                PhotoViewer.s0().U1(null, cd2Var3, null);
                                                TLRPC.UserProfilePhoto userProfilePhoto2 = b22.photo;
                                                int i11 = userProfilePhoto2.dc_id;
                                                if (i11 != 0) {
                                                    userProfilePhoto2.photo_big.dc_id = i11;
                                                }
                                                PhotoViewer.s0().n1(null, b22.photo.photo_big, null, null, null, null, null, 0, yc2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        }
                                    }
                                    break;
                                case 2:
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("chat_id", cd2Var3.A0);
                                    bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                    hk2 hk2Var = new hk2(bundle);
                                    hk2Var.J0(cd2Var3.C0);
                                    cd2Var3.presentFragment(hk2Var);
                                    break;
                                case 3:
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putLong("chat_id", cd2Var3.A0);
                                    bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                    hk2 hk2Var2 = new hk2(bundle2);
                                    hk2Var2.J0(cd2Var3.C0);
                                    cd2Var3.presentFragment(hk2Var2);
                                    break;
                                case 4:
                                    cd2Var3.presentFragment(new hx0(cd2Var3.A0));
                                    break;
                                case 5:
                                    cd2Var3.presentFragment(new lj1(-cd2Var3.A0));
                                    break;
                                case 6:
                                    cd2Var3.presentFragment(new ui1(cd2Var3.B0));
                                    break;
                                case 7:
                                    cd2Var3.presentFragment(elb.m0(cd2Var3.B0, false));
                                    break;
                                case 8:
                                    Bundle bundle3 = new Bundle();
                                    bundle3.putLong("bot_id", cd2Var3.G0);
                                    cd2Var3.presentFragment(new uh1(bundle3));
                                    break;
                                case 9:
                                    cd2Var3.presentFragment(new fc(cd2Var3.G0));
                                    break;
                                case 10:
                                    g31.u(view.getContext(), "https://t.me/BotFather?start=" + cd2.m0(cd2Var3.H0) + "-intro");
                                    break;
                                case 11:
                                    g31.u(view.getContext(), "https://t.me/BotFather?start=" + cd2.m0(cd2Var3.H0) + "-commands");
                                    break;
                                case 12:
                                    cd2Var3.v0();
                                    break;
                                case 13:
                                    g31.u(view.getContext(), "https://t.me/BotFather?start=" + cd2.m0(cd2Var3.H0));
                                    break;
                                case 14:
                                    cd2Var3.q0();
                                    break;
                                case 15:
                                    cd2 cd2Var4 = this.b;
                                    dl.r(cd2Var4, false, cd2Var4.B0, null, false, true, true, false, new uc2(cd2Var4, (byte) 5));
                                    break;
                                case 16:
                                    if (an.L1(cd2Var3)) {
                                        xp6 xp6Var = new xp6(4);
                                        xp6Var.p0 = -cd2Var3.A0;
                                        TLRPC.ChatFull chatFull5 = cd2Var3.C0;
                                        if (chatFull5 != null) {
                                            a2c a2cVar = chatFull5.location;
                                            if (a2cVar instanceof b2c) {
                                                xp6Var.L0 = (b2c) a2cVar;
                                            }
                                        }
                                        xp6Var.P0 = new uc2(cd2Var3, (byte) 7);
                                        cd2Var3.presentFragment(xp6Var);
                                        break;
                                    }
                                    break;
                                case 17:
                                    long j4 = cd2Var3.A0;
                                    hod hodVar72 = cd2Var3.L;
                                    qd2 qd2Var = new qd2(j4, hodVar72 != null && hodVar72.getVisibility() == 0);
                                    TLRPC.ChatFull chatFull6 = cd2Var3.C0;
                                    qd2Var.c0 = chatFull6;
                                    if (chatFull6 != null) {
                                        TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                        if (tL_chatInviteExported != null) {
                                            qd2Var.p0 = tL_chatInviteExported;
                                        } else {
                                            qd2Var.l0(false);
                                        }
                                    }
                                    cd2Var3.presentFragment(qd2Var);
                                    break;
                                case 18:
                                    qd2 qd2Var2 = new qd2(cd2Var3.A0, false);
                                    qd2Var2.u0 = true;
                                    cd2Var3.presentFragment(qd2Var2);
                                    break;
                                case 19:
                                    long j5 = cd2Var3.A0;
                                    le2 le2Var = new le2(null);
                                    le2Var.w = new ArrayList();
                                    le2Var.S = false;
                                    le2Var.T = false;
                                    le2Var.I = j5;
                                    TLRPC.Chat O02 = le2Var.getMessagesController().O0(Long.valueOf(j5));
                                    le2Var.f = O02;
                                    le2Var.s = yg2.T(O02) && !le2Var.f.megagroup;
                                    le2Var.h = cd2Var3.C0;
                                    cd2Var3.presentFragment(le2Var);
                                    break;
                                case 20:
                                    g09 g09Var = new g09(cd2Var3.A0);
                                    g09Var.s = new uc2(cd2Var3, b42);
                                    cd2Var3.presentFragment(g09Var);
                                    break;
                                case 21:
                                    cd2Var3.n0();
                                    break;
                                case 22:
                                    ho5 ho5Var = new ho5(-cd2Var3.B0.id);
                                    ho5Var.c = cd2Var3.Q0;
                                    ho5Var.p0 = cd2Var3;
                                    cd2Var3.presentFragment(ho5Var);
                                    break;
                                case 23:
                                    Bundle bundle4 = new Bundle();
                                    bundle4.putLong("chat_id", cd2Var3.A0);
                                    bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(cd2Var3.N0 || cd2Var3.B0.gigagroup) || yg2.Y(cd2Var3.B0)) ? 3 : 0);
                                    hk2 hk2Var3 = new hk2(bundle4);
                                    hk2Var3.J0(cd2Var3.C0);
                                    cd2Var3.presentFragment(hk2Var3);
                                    break;
                                case 24:
                                    jx6 jx6Var = new jx6(cd2Var3.A0, 0, 0L);
                                    TLRPC.ChatFull chatFull7 = cd2Var3.C0;
                                    jx6Var.u0(chatFull7, chatFull7.exported_invite);
                                    cd2Var3.presentFragment(jx6Var);
                                    break;
                                default:
                                    if (!yg2.V(cd2Var3.B0)) {
                                        Bundle bundle5 = new Bundle();
                                        bundle5.putLong("chat_id", cd2Var3.A0);
                                        ih2 ih2Var = new ih2(bundle5);
                                        TLRPC.ChatFull chatFull8 = cd2Var3.C0;
                                        ih2Var.b = chatFull8;
                                        if (chatFull8 != null) {
                                            if (ih2Var.a == null) {
                                                ih2Var.a = ih2Var.getMessagesController().O0(Long.valueOf(ih2Var.c));
                                            }
                                            ih2Var.d = new ArrayList();
                                            e2c e2cVar = chatFull8.available_reactions;
                                            if (e2cVar instanceof f2c) {
                                                ih2Var.w = (byte) 0;
                                            } else if (e2cVar instanceof g2c) {
                                                ih2Var.w = (byte) 2;
                                            } else if (e2cVar instanceof h2c) {
                                                h2c h2cVar = (h2c) e2cVar;
                                                while (r9 < h2cVar.reactions.size()) {
                                                    if (h2cVar.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                        ih2Var.d.add(((TLRPC.TL_reactionEmoji) h2cVar.reactions.get(r9)).emoticon);
                                                    }
                                                    r9++;
                                                }
                                                ih2Var.w = (byte) 1;
                                            }
                                        }
                                        cd2Var3.presentFragment(ih2Var);
                                        break;
                                    } else {
                                        cd2Var3.presentFragment(new nc2(cd2Var3.A0, cd2Var3.C0));
                                        break;
                                    }
                            }
                        }
                    });
                }
            } else if (yg2.T(chat5) && yg2.N(this.B0) && qd2.m0(this.B0)) {
                hod hodVar9 = new hod(context);
                this.N = hodVar9;
                qsd.Q(hodVar9, ord.L0(true), qsd.M(i8), qsd.M(ord.c6));
                this.N.o(R.drawable.msg_link2, qo6.L0(2131752372), true);
                this.J.addView(this.N, tzg.o(-1, -2));
                final byte b6 = 18;
                this.N.setOnClickListener(new View.OnClickListener(this) { // from class: oc2
                    public final /* synthetic */ cd2 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b32 = b6;
                        oz5 oz5Var = null;
                        byte b42 = 4;
                        cd2 cd2Var3 = this.b;
                        switch (b32) {
                            case 0:
                                Bundle i92 = de9.i(9, "chatMode");
                                i92.putLong("chat_id", cd2Var3.A0);
                                i92.putLong("welcome_messages_chat_id", cd2Var3.A0);
                                cd2Var3.presentFragment(new rx1(i92));
                                break;
                            case 1:
                                yc2 yc2Var = cd2Var3.V0;
                                long j32 = cd2Var3.G0;
                                if (!cd2Var3.s.g()) {
                                    TLRPC.User b22 = j32 == 0 ? null : cd2Var3.getMessagesController().b2(Long.valueOf(j32));
                                    if (b22 == null) {
                                        TLRPC.Chat O0 = cd2Var3.getMessagesController().O0(Long.valueOf(cd2Var3.A0));
                                        TLRPC.ChatPhoto chatPhoto = O0.photo;
                                        if (chatPhoto != null && chatPhoto.photo_big != null) {
                                            PhotoViewer.s0().U1(null, cd2Var3, null);
                                            TLRPC.ChatPhoto chatPhoto2 = O0.photo;
                                            int i102 = chatPhoto2.dc_id;
                                            if (i102 != 0) {
                                                chatPhoto2.photo_big.dc_id = i102;
                                            }
                                            TLRPC.ChatFull chatFull42 = cd2Var3.C0;
                                            if (chatFull42 != null) {
                                                TLRPC.Photo photo = chatFull42.chat_photo;
                                                if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                    oz5Var = oz5.j(cd2Var3.C0.chat_photo.video_sizes.get(0), cd2Var3.C0.chat_photo);
                                                }
                                            }
                                            PhotoViewer.s0().n1(null, O0.photo.photo_big, null, oz5Var, null, null, null, 0, yc2Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    } else {
                                        TLRPC.UserProfilePhoto userProfilePhoto = b22.photo;
                                        if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                            PhotoViewer.s0().U1(null, cd2Var3, null);
                                            TLRPC.UserProfilePhoto userProfilePhoto2 = b22.photo;
                                            int i11 = userProfilePhoto2.dc_id;
                                            if (i11 != 0) {
                                                userProfilePhoto2.photo_big.dc_id = i11;
                                            }
                                            PhotoViewer.s0().n1(null, b22.photo.photo_big, null, null, null, null, null, 0, yc2Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    }
                                }
                                break;
                            case 2:
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", cd2Var3.A0);
                                bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                hk2 hk2Var = new hk2(bundle);
                                hk2Var.J0(cd2Var3.C0);
                                cd2Var3.presentFragment(hk2Var);
                                break;
                            case 3:
                                Bundle bundle2 = new Bundle();
                                bundle2.putLong("chat_id", cd2Var3.A0);
                                bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                hk2 hk2Var2 = new hk2(bundle2);
                                hk2Var2.J0(cd2Var3.C0);
                                cd2Var3.presentFragment(hk2Var2);
                                break;
                            case 4:
                                cd2Var3.presentFragment(new hx0(cd2Var3.A0));
                                break;
                            case 5:
                                cd2Var3.presentFragment(new lj1(-cd2Var3.A0));
                                break;
                            case 6:
                                cd2Var3.presentFragment(new ui1(cd2Var3.B0));
                                break;
                            case 7:
                                cd2Var3.presentFragment(elb.m0(cd2Var3.B0, false));
                                break;
                            case 8:
                                Bundle bundle3 = new Bundle();
                                bundle3.putLong("bot_id", cd2Var3.G0);
                                cd2Var3.presentFragment(new uh1(bundle3));
                                break;
                            case 9:
                                cd2Var3.presentFragment(new fc(cd2Var3.G0));
                                break;
                            case 10:
                                g31.u(view.getContext(), "https://t.me/BotFather?start=" + cd2.m0(cd2Var3.H0) + "-intro");
                                break;
                            case 11:
                                g31.u(view.getContext(), "https://t.me/BotFather?start=" + cd2.m0(cd2Var3.H0) + "-commands");
                                break;
                            case 12:
                                cd2Var3.v0();
                                break;
                            case 13:
                                g31.u(view.getContext(), "https://t.me/BotFather?start=" + cd2.m0(cd2Var3.H0));
                                break;
                            case 14:
                                cd2Var3.q0();
                                break;
                            case 15:
                                cd2 cd2Var4 = this.b;
                                dl.r(cd2Var4, false, cd2Var4.B0, null, false, true, true, false, new uc2(cd2Var4, (byte) 5));
                                break;
                            case 16:
                                if (an.L1(cd2Var3)) {
                                    xp6 xp6Var = new xp6(4);
                                    xp6Var.p0 = -cd2Var3.A0;
                                    TLRPC.ChatFull chatFull5 = cd2Var3.C0;
                                    if (chatFull5 != null) {
                                        a2c a2cVar = chatFull5.location;
                                        if (a2cVar instanceof b2c) {
                                            xp6Var.L0 = (b2c) a2cVar;
                                        }
                                    }
                                    xp6Var.P0 = new uc2(cd2Var3, (byte) 7);
                                    cd2Var3.presentFragment(xp6Var);
                                    break;
                                }
                                break;
                            case 17:
                                long j4 = cd2Var3.A0;
                                hod hodVar72 = cd2Var3.L;
                                qd2 qd2Var = new qd2(j4, hodVar72 != null && hodVar72.getVisibility() == 0);
                                TLRPC.ChatFull chatFull6 = cd2Var3.C0;
                                qd2Var.c0 = chatFull6;
                                if (chatFull6 != null) {
                                    TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                    if (tL_chatInviteExported != null) {
                                        qd2Var.p0 = tL_chatInviteExported;
                                    } else {
                                        qd2Var.l0(false);
                                    }
                                }
                                cd2Var3.presentFragment(qd2Var);
                                break;
                            case 18:
                                qd2 qd2Var2 = new qd2(cd2Var3.A0, false);
                                qd2Var2.u0 = true;
                                cd2Var3.presentFragment(qd2Var2);
                                break;
                            case 19:
                                long j5 = cd2Var3.A0;
                                le2 le2Var = new le2(null);
                                le2Var.w = new ArrayList();
                                le2Var.S = false;
                                le2Var.T = false;
                                le2Var.I = j5;
                                TLRPC.Chat O02 = le2Var.getMessagesController().O0(Long.valueOf(j5));
                                le2Var.f = O02;
                                le2Var.s = yg2.T(O02) && !le2Var.f.megagroup;
                                le2Var.h = cd2Var3.C0;
                                cd2Var3.presentFragment(le2Var);
                                break;
                            case 20:
                                g09 g09Var = new g09(cd2Var3.A0);
                                g09Var.s = new uc2(cd2Var3, b42);
                                cd2Var3.presentFragment(g09Var);
                                break;
                            case 21:
                                cd2Var3.n0();
                                break;
                            case 22:
                                ho5 ho5Var = new ho5(-cd2Var3.B0.id);
                                ho5Var.c = cd2Var3.Q0;
                                ho5Var.p0 = cd2Var3;
                                cd2Var3.presentFragment(ho5Var);
                                break;
                            case 23:
                                Bundle bundle4 = new Bundle();
                                bundle4.putLong("chat_id", cd2Var3.A0);
                                bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(cd2Var3.N0 || cd2Var3.B0.gigagroup) || yg2.Y(cd2Var3.B0)) ? 3 : 0);
                                hk2 hk2Var3 = new hk2(bundle4);
                                hk2Var3.J0(cd2Var3.C0);
                                cd2Var3.presentFragment(hk2Var3);
                                break;
                            case 24:
                                jx6 jx6Var = new jx6(cd2Var3.A0, 0, 0L);
                                TLRPC.ChatFull chatFull7 = cd2Var3.C0;
                                jx6Var.u0(chatFull7, chatFull7.exported_invite);
                                cd2Var3.presentFragment(jx6Var);
                                break;
                            default:
                                if (!yg2.V(cd2Var3.B0)) {
                                    Bundle bundle5 = new Bundle();
                                    bundle5.putLong("chat_id", cd2Var3.A0);
                                    ih2 ih2Var = new ih2(bundle5);
                                    TLRPC.ChatFull chatFull8 = cd2Var3.C0;
                                    ih2Var.b = chatFull8;
                                    if (chatFull8 != null) {
                                        if (ih2Var.a == null) {
                                            ih2Var.a = ih2Var.getMessagesController().O0(Long.valueOf(ih2Var.c));
                                        }
                                        ih2Var.d = new ArrayList();
                                        e2c e2cVar = chatFull8.available_reactions;
                                        if (e2cVar instanceof f2c) {
                                            ih2Var.w = (byte) 0;
                                        } else if (e2cVar instanceof g2c) {
                                            ih2Var.w = (byte) 2;
                                        } else if (e2cVar instanceof h2c) {
                                            h2c h2cVar = (h2c) e2cVar;
                                            while (r9 < h2cVar.reactions.size()) {
                                                if (h2cVar.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                    ih2Var.d.add(((TLRPC.TL_reactionEmoji) h2cVar.reactions.get(r9)).emoticon);
                                                }
                                                r9++;
                                            }
                                            ih2Var.w = (byte) 1;
                                        }
                                    }
                                    cd2Var3.presentFragment(ih2Var);
                                    break;
                                } else {
                                    cd2Var3.presentFragment(new nc2(cd2Var3.A0, cd2Var3.C0));
                                    break;
                                }
                        }
                    }
                });
            }
            if (yg2.T(this.B0) && ((this.N0 && yg2.y(1, this.B0)) || (!this.N0 && yg2.y(0, this.B0)))) {
                hod hodVar10 = new hod(context);
                this.O = hodVar10;
                qsd.Q(hodVar10, ord.L0(true), qsd.M(i8), qsd.M(ord.c6));
                this.J.addView(this.O, tzg.o(-1, -2));
                final byte b7 = 19;
                this.O.setOnClickListener(new View.OnClickListener(this) { // from class: oc2
                    public final /* synthetic */ cd2 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b32 = b7;
                        oz5 oz5Var = null;
                        byte b42 = 4;
                        cd2 cd2Var3 = this.b;
                        switch (b32) {
                            case 0:
                                Bundle i92 = de9.i(9, "chatMode");
                                i92.putLong("chat_id", cd2Var3.A0);
                                i92.putLong("welcome_messages_chat_id", cd2Var3.A0);
                                cd2Var3.presentFragment(new rx1(i92));
                                break;
                            case 1:
                                yc2 yc2Var = cd2Var3.V0;
                                long j32 = cd2Var3.G0;
                                if (!cd2Var3.s.g()) {
                                    TLRPC.User b22 = j32 == 0 ? null : cd2Var3.getMessagesController().b2(Long.valueOf(j32));
                                    if (b22 == null) {
                                        TLRPC.Chat O0 = cd2Var3.getMessagesController().O0(Long.valueOf(cd2Var3.A0));
                                        TLRPC.ChatPhoto chatPhoto = O0.photo;
                                        if (chatPhoto != null && chatPhoto.photo_big != null) {
                                            PhotoViewer.s0().U1(null, cd2Var3, null);
                                            TLRPC.ChatPhoto chatPhoto2 = O0.photo;
                                            int i102 = chatPhoto2.dc_id;
                                            if (i102 != 0) {
                                                chatPhoto2.photo_big.dc_id = i102;
                                            }
                                            TLRPC.ChatFull chatFull42 = cd2Var3.C0;
                                            if (chatFull42 != null) {
                                                TLRPC.Photo photo = chatFull42.chat_photo;
                                                if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                    oz5Var = oz5.j(cd2Var3.C0.chat_photo.video_sizes.get(0), cd2Var3.C0.chat_photo);
                                                }
                                            }
                                            PhotoViewer.s0().n1(null, O0.photo.photo_big, null, oz5Var, null, null, null, 0, yc2Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    } else {
                                        TLRPC.UserProfilePhoto userProfilePhoto = b22.photo;
                                        if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                            PhotoViewer.s0().U1(null, cd2Var3, null);
                                            TLRPC.UserProfilePhoto userProfilePhoto2 = b22.photo;
                                            int i11 = userProfilePhoto2.dc_id;
                                            if (i11 != 0) {
                                                userProfilePhoto2.photo_big.dc_id = i11;
                                            }
                                            PhotoViewer.s0().n1(null, b22.photo.photo_big, null, null, null, null, null, 0, yc2Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    }
                                }
                                break;
                            case 2:
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", cd2Var3.A0);
                                bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                hk2 hk2Var = new hk2(bundle);
                                hk2Var.J0(cd2Var3.C0);
                                cd2Var3.presentFragment(hk2Var);
                                break;
                            case 3:
                                Bundle bundle2 = new Bundle();
                                bundle2.putLong("chat_id", cd2Var3.A0);
                                bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                hk2 hk2Var2 = new hk2(bundle2);
                                hk2Var2.J0(cd2Var3.C0);
                                cd2Var3.presentFragment(hk2Var2);
                                break;
                            case 4:
                                cd2Var3.presentFragment(new hx0(cd2Var3.A0));
                                break;
                            case 5:
                                cd2Var3.presentFragment(new lj1(-cd2Var3.A0));
                                break;
                            case 6:
                                cd2Var3.presentFragment(new ui1(cd2Var3.B0));
                                break;
                            case 7:
                                cd2Var3.presentFragment(elb.m0(cd2Var3.B0, false));
                                break;
                            case 8:
                                Bundle bundle3 = new Bundle();
                                bundle3.putLong("bot_id", cd2Var3.G0);
                                cd2Var3.presentFragment(new uh1(bundle3));
                                break;
                            case 9:
                                cd2Var3.presentFragment(new fc(cd2Var3.G0));
                                break;
                            case 10:
                                g31.u(view.getContext(), "https://t.me/BotFather?start=" + cd2.m0(cd2Var3.H0) + "-intro");
                                break;
                            case 11:
                                g31.u(view.getContext(), "https://t.me/BotFather?start=" + cd2.m0(cd2Var3.H0) + "-commands");
                                break;
                            case 12:
                                cd2Var3.v0();
                                break;
                            case 13:
                                g31.u(view.getContext(), "https://t.me/BotFather?start=" + cd2.m0(cd2Var3.H0));
                                break;
                            case 14:
                                cd2Var3.q0();
                                break;
                            case 15:
                                cd2 cd2Var4 = this.b;
                                dl.r(cd2Var4, false, cd2Var4.B0, null, false, true, true, false, new uc2(cd2Var4, (byte) 5));
                                break;
                            case 16:
                                if (an.L1(cd2Var3)) {
                                    xp6 xp6Var = new xp6(4);
                                    xp6Var.p0 = -cd2Var3.A0;
                                    TLRPC.ChatFull chatFull5 = cd2Var3.C0;
                                    if (chatFull5 != null) {
                                        a2c a2cVar = chatFull5.location;
                                        if (a2cVar instanceof b2c) {
                                            xp6Var.L0 = (b2c) a2cVar;
                                        }
                                    }
                                    xp6Var.P0 = new uc2(cd2Var3, (byte) 7);
                                    cd2Var3.presentFragment(xp6Var);
                                    break;
                                }
                                break;
                            case 17:
                                long j4 = cd2Var3.A0;
                                hod hodVar72 = cd2Var3.L;
                                qd2 qd2Var = new qd2(j4, hodVar72 != null && hodVar72.getVisibility() == 0);
                                TLRPC.ChatFull chatFull6 = cd2Var3.C0;
                                qd2Var.c0 = chatFull6;
                                if (chatFull6 != null) {
                                    TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                    if (tL_chatInviteExported != null) {
                                        qd2Var.p0 = tL_chatInviteExported;
                                    } else {
                                        qd2Var.l0(false);
                                    }
                                }
                                cd2Var3.presentFragment(qd2Var);
                                break;
                            case 18:
                                qd2 qd2Var2 = new qd2(cd2Var3.A0, false);
                                qd2Var2.u0 = true;
                                cd2Var3.presentFragment(qd2Var2);
                                break;
                            case 19:
                                long j5 = cd2Var3.A0;
                                le2 le2Var = new le2(null);
                                le2Var.w = new ArrayList();
                                le2Var.S = false;
                                le2Var.T = false;
                                le2Var.I = j5;
                                TLRPC.Chat O02 = le2Var.getMessagesController().O0(Long.valueOf(j5));
                                le2Var.f = O02;
                                le2Var.s = yg2.T(O02) && !le2Var.f.megagroup;
                                le2Var.h = cd2Var3.C0;
                                cd2Var3.presentFragment(le2Var);
                                break;
                            case 20:
                                g09 g09Var = new g09(cd2Var3.A0);
                                g09Var.s = new uc2(cd2Var3, b42);
                                cd2Var3.presentFragment(g09Var);
                                break;
                            case 21:
                                cd2Var3.n0();
                                break;
                            case 22:
                                ho5 ho5Var = new ho5(-cd2Var3.B0.id);
                                ho5Var.c = cd2Var3.Q0;
                                ho5Var.p0 = cd2Var3;
                                cd2Var3.presentFragment(ho5Var);
                                break;
                            case 23:
                                Bundle bundle4 = new Bundle();
                                bundle4.putLong("chat_id", cd2Var3.A0);
                                bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(cd2Var3.N0 || cd2Var3.B0.gigagroup) || yg2.Y(cd2Var3.B0)) ? 3 : 0);
                                hk2 hk2Var3 = new hk2(bundle4);
                                hk2Var3.J0(cd2Var3.C0);
                                cd2Var3.presentFragment(hk2Var3);
                                break;
                            case 24:
                                jx6 jx6Var = new jx6(cd2Var3.A0, 0, 0L);
                                TLRPC.ChatFull chatFull7 = cd2Var3.C0;
                                jx6Var.u0(chatFull7, chatFull7.exported_invite);
                                cd2Var3.presentFragment(jx6Var);
                                break;
                            default:
                                if (!yg2.V(cd2Var3.B0)) {
                                    Bundle bundle5 = new Bundle();
                                    bundle5.putLong("chat_id", cd2Var3.A0);
                                    ih2 ih2Var = new ih2(bundle5);
                                    TLRPC.ChatFull chatFull8 = cd2Var3.C0;
                                    ih2Var.b = chatFull8;
                                    if (chatFull8 != null) {
                                        if (ih2Var.a == null) {
                                            ih2Var.a = ih2Var.getMessagesController().O0(Long.valueOf(ih2Var.c));
                                        }
                                        ih2Var.d = new ArrayList();
                                        e2c e2cVar = chatFull8.available_reactions;
                                        if (e2cVar instanceof f2c) {
                                            ih2Var.w = (byte) 0;
                                        } else if (e2cVar instanceof g2c) {
                                            ih2Var.w = (byte) 2;
                                        } else if (e2cVar instanceof h2c) {
                                            h2c h2cVar = (h2c) e2cVar;
                                            while (r9 < h2cVar.reactions.size()) {
                                                if (h2cVar.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                    ih2Var.d.add(((TLRPC.TL_reactionEmoji) h2cVar.reactions.get(r9)).emoticon);
                                                }
                                                r9++;
                                            }
                                            ih2Var.w = (byte) 1;
                                        }
                                    }
                                    cd2Var3.presentFragment(ih2Var);
                                    break;
                                } else {
                                    cd2Var3.presentFragment(new nc2(cd2Var3.A0, cd2Var3.C0));
                                    break;
                                }
                        }
                    }
                });
            }
            if (yg2.V(this.B0) && this.N0 && yg2.y(1, this.B0)) {
                hod hodVar11 = new hod(context);
                this.P = hodVar11;
                qsd.Q(hodVar11, ord.L0(true), qsd.M(i8), qsd.M(ord.c6));
                this.P.s(qo6.L0(2131746660), "", R.drawable.msg_markunread, true);
                i7 = -1;
                this.J.addView(this.P, tzg.o(-1, -2));
                final byte b8 = 20;
                this.P.setOnClickListener(new View.OnClickListener(this) { // from class: oc2
                    public final /* synthetic */ cd2 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b32 = b8;
                        oz5 oz5Var = null;
                        byte b42 = 4;
                        cd2 cd2Var3 = this.b;
                        switch (b32) {
                            case 0:
                                Bundle i92 = de9.i(9, "chatMode");
                                i92.putLong("chat_id", cd2Var3.A0);
                                i92.putLong("welcome_messages_chat_id", cd2Var3.A0);
                                cd2Var3.presentFragment(new rx1(i92));
                                break;
                            case 1:
                                yc2 yc2Var = cd2Var3.V0;
                                long j32 = cd2Var3.G0;
                                if (!cd2Var3.s.g()) {
                                    TLRPC.User b22 = j32 == 0 ? null : cd2Var3.getMessagesController().b2(Long.valueOf(j32));
                                    if (b22 == null) {
                                        TLRPC.Chat O0 = cd2Var3.getMessagesController().O0(Long.valueOf(cd2Var3.A0));
                                        TLRPC.ChatPhoto chatPhoto = O0.photo;
                                        if (chatPhoto != null && chatPhoto.photo_big != null) {
                                            PhotoViewer.s0().U1(null, cd2Var3, null);
                                            TLRPC.ChatPhoto chatPhoto2 = O0.photo;
                                            int i102 = chatPhoto2.dc_id;
                                            if (i102 != 0) {
                                                chatPhoto2.photo_big.dc_id = i102;
                                            }
                                            TLRPC.ChatFull chatFull42 = cd2Var3.C0;
                                            if (chatFull42 != null) {
                                                TLRPC.Photo photo = chatFull42.chat_photo;
                                                if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                    oz5Var = oz5.j(cd2Var3.C0.chat_photo.video_sizes.get(0), cd2Var3.C0.chat_photo);
                                                }
                                            }
                                            PhotoViewer.s0().n1(null, O0.photo.photo_big, null, oz5Var, null, null, null, 0, yc2Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    } else {
                                        TLRPC.UserProfilePhoto userProfilePhoto = b22.photo;
                                        if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                            PhotoViewer.s0().U1(null, cd2Var3, null);
                                            TLRPC.UserProfilePhoto userProfilePhoto2 = b22.photo;
                                            int i11 = userProfilePhoto2.dc_id;
                                            if (i11 != 0) {
                                                userProfilePhoto2.photo_big.dc_id = i11;
                                            }
                                            PhotoViewer.s0().n1(null, b22.photo.photo_big, null, null, null, null, null, 0, yc2Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    }
                                }
                                break;
                            case 2:
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", cd2Var3.A0);
                                bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                hk2 hk2Var = new hk2(bundle);
                                hk2Var.J0(cd2Var3.C0);
                                cd2Var3.presentFragment(hk2Var);
                                break;
                            case 3:
                                Bundle bundle2 = new Bundle();
                                bundle2.putLong("chat_id", cd2Var3.A0);
                                bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                hk2 hk2Var2 = new hk2(bundle2);
                                hk2Var2.J0(cd2Var3.C0);
                                cd2Var3.presentFragment(hk2Var2);
                                break;
                            case 4:
                                cd2Var3.presentFragment(new hx0(cd2Var3.A0));
                                break;
                            case 5:
                                cd2Var3.presentFragment(new lj1(-cd2Var3.A0));
                                break;
                            case 6:
                                cd2Var3.presentFragment(new ui1(cd2Var3.B0));
                                break;
                            case 7:
                                cd2Var3.presentFragment(elb.m0(cd2Var3.B0, false));
                                break;
                            case 8:
                                Bundle bundle3 = new Bundle();
                                bundle3.putLong("bot_id", cd2Var3.G0);
                                cd2Var3.presentFragment(new uh1(bundle3));
                                break;
                            case 9:
                                cd2Var3.presentFragment(new fc(cd2Var3.G0));
                                break;
                            case 10:
                                g31.u(view.getContext(), "https://t.me/BotFather?start=" + cd2.m0(cd2Var3.H0) + "-intro");
                                break;
                            case 11:
                                g31.u(view.getContext(), "https://t.me/BotFather?start=" + cd2.m0(cd2Var3.H0) + "-commands");
                                break;
                            case 12:
                                cd2Var3.v0();
                                break;
                            case 13:
                                g31.u(view.getContext(), "https://t.me/BotFather?start=" + cd2.m0(cd2Var3.H0));
                                break;
                            case 14:
                                cd2Var3.q0();
                                break;
                            case 15:
                                cd2 cd2Var4 = this.b;
                                dl.r(cd2Var4, false, cd2Var4.B0, null, false, true, true, false, new uc2(cd2Var4, (byte) 5));
                                break;
                            case 16:
                                if (an.L1(cd2Var3)) {
                                    xp6 xp6Var = new xp6(4);
                                    xp6Var.p0 = -cd2Var3.A0;
                                    TLRPC.ChatFull chatFull5 = cd2Var3.C0;
                                    if (chatFull5 != null) {
                                        a2c a2cVar = chatFull5.location;
                                        if (a2cVar instanceof b2c) {
                                            xp6Var.L0 = (b2c) a2cVar;
                                        }
                                    }
                                    xp6Var.P0 = new uc2(cd2Var3, (byte) 7);
                                    cd2Var3.presentFragment(xp6Var);
                                    break;
                                }
                                break;
                            case 17:
                                long j4 = cd2Var3.A0;
                                hod hodVar72 = cd2Var3.L;
                                qd2 qd2Var = new qd2(j4, hodVar72 != null && hodVar72.getVisibility() == 0);
                                TLRPC.ChatFull chatFull6 = cd2Var3.C0;
                                qd2Var.c0 = chatFull6;
                                if (chatFull6 != null) {
                                    TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                    if (tL_chatInviteExported != null) {
                                        qd2Var.p0 = tL_chatInviteExported;
                                    } else {
                                        qd2Var.l0(false);
                                    }
                                }
                                cd2Var3.presentFragment(qd2Var);
                                break;
                            case 18:
                                qd2 qd2Var2 = new qd2(cd2Var3.A0, false);
                                qd2Var2.u0 = true;
                                cd2Var3.presentFragment(qd2Var2);
                                break;
                            case 19:
                                long j5 = cd2Var3.A0;
                                le2 le2Var = new le2(null);
                                le2Var.w = new ArrayList();
                                le2Var.S = false;
                                le2Var.T = false;
                                le2Var.I = j5;
                                TLRPC.Chat O02 = le2Var.getMessagesController().O0(Long.valueOf(j5));
                                le2Var.f = O02;
                                le2Var.s = yg2.T(O02) && !le2Var.f.megagroup;
                                le2Var.h = cd2Var3.C0;
                                cd2Var3.presentFragment(le2Var);
                                break;
                            case 20:
                                g09 g09Var = new g09(cd2Var3.A0);
                                g09Var.s = new uc2(cd2Var3, b42);
                                cd2Var3.presentFragment(g09Var);
                                break;
                            case 21:
                                cd2Var3.n0();
                                break;
                            case 22:
                                ho5 ho5Var = new ho5(-cd2Var3.B0.id);
                                ho5Var.c = cd2Var3.Q0;
                                ho5Var.p0 = cd2Var3;
                                cd2Var3.presentFragment(ho5Var);
                                break;
                            case 23:
                                Bundle bundle4 = new Bundle();
                                bundle4.putLong("chat_id", cd2Var3.A0);
                                bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(cd2Var3.N0 || cd2Var3.B0.gigagroup) || yg2.Y(cd2Var3.B0)) ? 3 : 0);
                                hk2 hk2Var3 = new hk2(bundle4);
                                hk2Var3.J0(cd2Var3.C0);
                                cd2Var3.presentFragment(hk2Var3);
                                break;
                            case 24:
                                jx6 jx6Var = new jx6(cd2Var3.A0, 0, 0L);
                                TLRPC.ChatFull chatFull7 = cd2Var3.C0;
                                jx6Var.u0(chatFull7, chatFull7.exported_invite);
                                cd2Var3.presentFragment(jx6Var);
                                break;
                            default:
                                if (!yg2.V(cd2Var3.B0)) {
                                    Bundle bundle5 = new Bundle();
                                    bundle5.putLong("chat_id", cd2Var3.A0);
                                    ih2 ih2Var = new ih2(bundle5);
                                    TLRPC.ChatFull chatFull8 = cd2Var3.C0;
                                    ih2Var.b = chatFull8;
                                    if (chatFull8 != null) {
                                        if (ih2Var.a == null) {
                                            ih2Var.a = ih2Var.getMessagesController().O0(Long.valueOf(ih2Var.c));
                                        }
                                        ih2Var.d = new ArrayList();
                                        e2c e2cVar = chatFull8.available_reactions;
                                        if (e2cVar instanceof f2c) {
                                            ih2Var.w = (byte) 0;
                                        } else if (e2cVar instanceof g2c) {
                                            ih2Var.w = (byte) 2;
                                        } else if (e2cVar instanceof h2c) {
                                            h2c h2cVar = (h2c) e2cVar;
                                            while (r9 < h2cVar.reactions.size()) {
                                                if (h2cVar.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                    ih2Var.d.add(((TLRPC.TL_reactionEmoji) h2cVar.reactions.get(r9)).emoticon);
                                                }
                                                r9++;
                                            }
                                            ih2Var.w = (byte) 1;
                                        }
                                    }
                                    cd2Var3.presentFragment(ih2Var);
                                    break;
                                } else {
                                    cd2Var3.presentFragment(new nc2(cd2Var3.A0, cd2Var3.C0));
                                    break;
                                }
                        }
                    }
                });
            } else {
                i7 = -1;
            }
            if (yg2.V(this.B0) && yg2.d(this.B0)) {
                i = i8;
                i2 = -2;
                ck8 ck8Var = new ck8(this.currentAccount, -this.B0.id, getResourceProvider(), context);
                this.Q = ck8Var;
                qsd.Q(ck8Var, ord.L0(true), qsd.M(i), qsd.M(ord.c6));
                this.J.addView(this.Q, tzg.o(i7, -2));
                final byte b9 = 21;
                this.Q.setOnClickListener(new View.OnClickListener(this) { // from class: oc2
                    public final /* synthetic */ cd2 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b32 = b9;
                        oz5 oz5Var = null;
                        byte b42 = 4;
                        cd2 cd2Var3 = this.b;
                        switch (b32) {
                            case 0:
                                Bundle i92 = de9.i(9, "chatMode");
                                i92.putLong("chat_id", cd2Var3.A0);
                                i92.putLong("welcome_messages_chat_id", cd2Var3.A0);
                                cd2Var3.presentFragment(new rx1(i92));
                                break;
                            case 1:
                                yc2 yc2Var = cd2Var3.V0;
                                long j32 = cd2Var3.G0;
                                if (!cd2Var3.s.g()) {
                                    TLRPC.User b22 = j32 == 0 ? null : cd2Var3.getMessagesController().b2(Long.valueOf(j32));
                                    if (b22 == null) {
                                        TLRPC.Chat O0 = cd2Var3.getMessagesController().O0(Long.valueOf(cd2Var3.A0));
                                        TLRPC.ChatPhoto chatPhoto = O0.photo;
                                        if (chatPhoto != null && chatPhoto.photo_big != null) {
                                            PhotoViewer.s0().U1(null, cd2Var3, null);
                                            TLRPC.ChatPhoto chatPhoto2 = O0.photo;
                                            int i102 = chatPhoto2.dc_id;
                                            if (i102 != 0) {
                                                chatPhoto2.photo_big.dc_id = i102;
                                            }
                                            TLRPC.ChatFull chatFull42 = cd2Var3.C0;
                                            if (chatFull42 != null) {
                                                TLRPC.Photo photo = chatFull42.chat_photo;
                                                if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                    oz5Var = oz5.j(cd2Var3.C0.chat_photo.video_sizes.get(0), cd2Var3.C0.chat_photo);
                                                }
                                            }
                                            PhotoViewer.s0().n1(null, O0.photo.photo_big, null, oz5Var, null, null, null, 0, yc2Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    } else {
                                        TLRPC.UserProfilePhoto userProfilePhoto = b22.photo;
                                        if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                            PhotoViewer.s0().U1(null, cd2Var3, null);
                                            TLRPC.UserProfilePhoto userProfilePhoto2 = b22.photo;
                                            int i11 = userProfilePhoto2.dc_id;
                                            if (i11 != 0) {
                                                userProfilePhoto2.photo_big.dc_id = i11;
                                            }
                                            PhotoViewer.s0().n1(null, b22.photo.photo_big, null, null, null, null, null, 0, yc2Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    }
                                }
                                break;
                            case 2:
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", cd2Var3.A0);
                                bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                hk2 hk2Var = new hk2(bundle);
                                hk2Var.J0(cd2Var3.C0);
                                cd2Var3.presentFragment(hk2Var);
                                break;
                            case 3:
                                Bundle bundle2 = new Bundle();
                                bundle2.putLong("chat_id", cd2Var3.A0);
                                bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                hk2 hk2Var2 = new hk2(bundle2);
                                hk2Var2.J0(cd2Var3.C0);
                                cd2Var3.presentFragment(hk2Var2);
                                break;
                            case 4:
                                cd2Var3.presentFragment(new hx0(cd2Var3.A0));
                                break;
                            case 5:
                                cd2Var3.presentFragment(new lj1(-cd2Var3.A0));
                                break;
                            case 6:
                                cd2Var3.presentFragment(new ui1(cd2Var3.B0));
                                break;
                            case 7:
                                cd2Var3.presentFragment(elb.m0(cd2Var3.B0, false));
                                break;
                            case 8:
                                Bundle bundle3 = new Bundle();
                                bundle3.putLong("bot_id", cd2Var3.G0);
                                cd2Var3.presentFragment(new uh1(bundle3));
                                break;
                            case 9:
                                cd2Var3.presentFragment(new fc(cd2Var3.G0));
                                break;
                            case 10:
                                g31.u(view.getContext(), "https://t.me/BotFather?start=" + cd2.m0(cd2Var3.H0) + "-intro");
                                break;
                            case 11:
                                g31.u(view.getContext(), "https://t.me/BotFather?start=" + cd2.m0(cd2Var3.H0) + "-commands");
                                break;
                            case 12:
                                cd2Var3.v0();
                                break;
                            case 13:
                                g31.u(view.getContext(), "https://t.me/BotFather?start=" + cd2.m0(cd2Var3.H0));
                                break;
                            case 14:
                                cd2Var3.q0();
                                break;
                            case 15:
                                cd2 cd2Var4 = this.b;
                                dl.r(cd2Var4, false, cd2Var4.B0, null, false, true, true, false, new uc2(cd2Var4, (byte) 5));
                                break;
                            case 16:
                                if (an.L1(cd2Var3)) {
                                    xp6 xp6Var = new xp6(4);
                                    xp6Var.p0 = -cd2Var3.A0;
                                    TLRPC.ChatFull chatFull5 = cd2Var3.C0;
                                    if (chatFull5 != null) {
                                        a2c a2cVar = chatFull5.location;
                                        if (a2cVar instanceof b2c) {
                                            xp6Var.L0 = (b2c) a2cVar;
                                        }
                                    }
                                    xp6Var.P0 = new uc2(cd2Var3, (byte) 7);
                                    cd2Var3.presentFragment(xp6Var);
                                    break;
                                }
                                break;
                            case 17:
                                long j4 = cd2Var3.A0;
                                hod hodVar72 = cd2Var3.L;
                                qd2 qd2Var = new qd2(j4, hodVar72 != null && hodVar72.getVisibility() == 0);
                                TLRPC.ChatFull chatFull6 = cd2Var3.C0;
                                qd2Var.c0 = chatFull6;
                                if (chatFull6 != null) {
                                    TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                    if (tL_chatInviteExported != null) {
                                        qd2Var.p0 = tL_chatInviteExported;
                                    } else {
                                        qd2Var.l0(false);
                                    }
                                }
                                cd2Var3.presentFragment(qd2Var);
                                break;
                            case 18:
                                qd2 qd2Var2 = new qd2(cd2Var3.A0, false);
                                qd2Var2.u0 = true;
                                cd2Var3.presentFragment(qd2Var2);
                                break;
                            case 19:
                                long j5 = cd2Var3.A0;
                                le2 le2Var = new le2(null);
                                le2Var.w = new ArrayList();
                                le2Var.S = false;
                                le2Var.T = false;
                                le2Var.I = j5;
                                TLRPC.Chat O02 = le2Var.getMessagesController().O0(Long.valueOf(j5));
                                le2Var.f = O02;
                                le2Var.s = yg2.T(O02) && !le2Var.f.megagroup;
                                le2Var.h = cd2Var3.C0;
                                cd2Var3.presentFragment(le2Var);
                                break;
                            case 20:
                                g09 g09Var = new g09(cd2Var3.A0);
                                g09Var.s = new uc2(cd2Var3, b42);
                                cd2Var3.presentFragment(g09Var);
                                break;
                            case 21:
                                cd2Var3.n0();
                                break;
                            case 22:
                                ho5 ho5Var = new ho5(-cd2Var3.B0.id);
                                ho5Var.c = cd2Var3.Q0;
                                ho5Var.p0 = cd2Var3;
                                cd2Var3.presentFragment(ho5Var);
                                break;
                            case 23:
                                Bundle bundle4 = new Bundle();
                                bundle4.putLong("chat_id", cd2Var3.A0);
                                bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(cd2Var3.N0 || cd2Var3.B0.gigagroup) || yg2.Y(cd2Var3.B0)) ? 3 : 0);
                                hk2 hk2Var3 = new hk2(bundle4);
                                hk2Var3.J0(cd2Var3.C0);
                                cd2Var3.presentFragment(hk2Var3);
                                break;
                            case 24:
                                jx6 jx6Var = new jx6(cd2Var3.A0, 0, 0L);
                                TLRPC.ChatFull chatFull7 = cd2Var3.C0;
                                jx6Var.u0(chatFull7, chatFull7.exported_invite);
                                cd2Var3.presentFragment(jx6Var);
                                break;
                            default:
                                if (!yg2.V(cd2Var3.B0)) {
                                    Bundle bundle5 = new Bundle();
                                    bundle5.putLong("chat_id", cd2Var3.A0);
                                    ih2 ih2Var = new ih2(bundle5);
                                    TLRPC.ChatFull chatFull8 = cd2Var3.C0;
                                    ih2Var.b = chatFull8;
                                    if (chatFull8 != null) {
                                        if (ih2Var.a == null) {
                                            ih2Var.a = ih2Var.getMessagesController().O0(Long.valueOf(ih2Var.c));
                                        }
                                        ih2Var.d = new ArrayList();
                                        e2c e2cVar = chatFull8.available_reactions;
                                        if (e2cVar instanceof f2c) {
                                            ih2Var.w = (byte) 0;
                                        } else if (e2cVar instanceof g2c) {
                                            ih2Var.w = (byte) 2;
                                        } else if (e2cVar instanceof h2c) {
                                            h2c h2cVar = (h2c) e2cVar;
                                            while (r9 < h2cVar.reactions.size()) {
                                                if (h2cVar.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                    ih2Var.d.add(((TLRPC.TL_reactionEmoji) h2cVar.reactions.get(r9)).emoticon);
                                                }
                                                r9++;
                                            }
                                            ih2Var.w = (byte) 1;
                                        }
                                    }
                                    cd2Var3.presentFragment(ih2Var);
                                    break;
                                } else {
                                    cd2Var3.presentFragment(new nc2(cd2Var3.A0, cd2Var3.C0));
                                    break;
                                }
                        }
                    }
                });
            } else {
                i = i8;
                i2 = -2;
            }
            if (!yg2.V(this.B0) || yg2.Y(this.B0)) {
                context3 = context;
                frameLayout = frameLayout2;
                num = 1;
                cd2Var = this;
            } else {
                long j4 = -this.B0.id;
                num = 1;
                hod hodVar12 = new hod(23, this.resourceProvider, context, false, true);
                context3 = context;
                this.R = hodVar12;
                qsd.Q(hodVar12, ord.L0(true), qsd.M(i), qsd.M(ord.c6));
                this.R.n(R.drawable.msg_translate, qo6.L0(2131752394), this.B0.autotranslation);
                final byte b10 = 0;
                getMessagesController().I0().a(j4, new qhe(this) { // from class: pc2
                    public final /* synthetic */ cd2 b;

                    {
                        this.b = this;
                    }

                    @Override // qhe
                    public final void a(Object obj) {
                        byte b11 = b10;
                        cd2 cd2Var3 = this.b;
                        opc opcVar = (opc) obj;
                        switch (b11) {
                            case 0:
                                if (opcVar != null) {
                                    cd2Var3.R.getCheckBox().setIcon(opcVar.level < cd2Var3.getMessagesController().r4.l2.f() ? R.drawable.permission_locked : 0);
                                    break;
                                }
                                break;
                            default:
                                cd2Var3.Q0 = opcVar;
                                break;
                        }
                    }
                });
                this.J.addView(this.R, tzg.o(-1, i2));
                frameLayout = frameLayout2;
                cd2Var = this;
                this.R.setOnClickListener(new xh(this, new boolean[]{false}, j4, (byte) 2));
            }
            if (!cd2Var.N0 && yg2.w(2, cd2Var.B0) && (yg2.T(cd2Var.B0) || cd2Var.B0.creator)) {
                hod hodVar13 = new hod(context3);
                cd2Var.S = hodVar13;
                qsd.Q(hodVar13, ord.L0(true), qsd.M(i), qsd.M(ord.c6));
                cd2Var.J.addView(cd2Var.S, tzg.o(-1, i2));
                cd2Var.S.setOnClickListener(new pe1((Object) cd2Var, (Object) context3, (byte) 15));
            }
            if (yg2.n0(cd2Var.B0) && yg2.N(cd2Var.B0) && !yg2.Y(cd2Var.B0)) {
                final byte b11 = 1;
                kq7.w1(cd2Var.currentAccount).I0().a(-cd2Var.B0.id, new qhe(cd2Var) { // from class: pc2
                    public final /* synthetic */ cd2 b;

                    {
                        this.b = cd2Var;
                    }

                    @Override // qhe
                    public final void a(Object obj) {
                        byte b112 = b11;
                        cd2 cd2Var3 = this.b;
                        opc opcVar = (opc) obj;
                        switch (b112) {
                            case 0:
                                if (opcVar != null) {
                                    cd2Var3.R.getCheckBox().setIcon(opcVar.level < cd2Var3.getMessagesController().r4.l2.f() ? R.drawable.permission_locked : 0);
                                    break;
                                }
                                break;
                            default:
                                cd2Var3.Q0 = opcVar;
                                break;
                        }
                    }
                });
                ck8 ck8Var2 = new ck8(cd2Var.currentAccount, -cd2Var.B0.id, cd2Var.getResourceProvider(), context3);
                cd2Var.Q = ck8Var2;
                qsd.Q(ck8Var2, ord.L0(true), qsd.M(i), qsd.M(ord.c6));
                cd2Var.J.addView(cd2Var.Q, tzg.o(-1, i2));
                final byte b12 = 22;
                cd2Var.Q.setOnClickListener(new View.OnClickListener(cd2Var) { // from class: oc2
                    public final /* synthetic */ cd2 b;

                    {
                        this.b = cd2Var;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b32 = b12;
                        oz5 oz5Var = null;
                        byte b42 = 4;
                        cd2 cd2Var3 = this.b;
                        switch (b32) {
                            case 0:
                                Bundle i92 = de9.i(9, "chatMode");
                                i92.putLong("chat_id", cd2Var3.A0);
                                i92.putLong("welcome_messages_chat_id", cd2Var3.A0);
                                cd2Var3.presentFragment(new rx1(i92));
                                break;
                            case 1:
                                yc2 yc2Var = cd2Var3.V0;
                                long j32 = cd2Var3.G0;
                                if (!cd2Var3.s.g()) {
                                    TLRPC.User b22 = j32 == 0 ? null : cd2Var3.getMessagesController().b2(Long.valueOf(j32));
                                    if (b22 == null) {
                                        TLRPC.Chat O0 = cd2Var3.getMessagesController().O0(Long.valueOf(cd2Var3.A0));
                                        TLRPC.ChatPhoto chatPhoto = O0.photo;
                                        if (chatPhoto != null && chatPhoto.photo_big != null) {
                                            PhotoViewer.s0().U1(null, cd2Var3, null);
                                            TLRPC.ChatPhoto chatPhoto2 = O0.photo;
                                            int i102 = chatPhoto2.dc_id;
                                            if (i102 != 0) {
                                                chatPhoto2.photo_big.dc_id = i102;
                                            }
                                            TLRPC.ChatFull chatFull42 = cd2Var3.C0;
                                            if (chatFull42 != null) {
                                                TLRPC.Photo photo = chatFull42.chat_photo;
                                                if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                    oz5Var = oz5.j(cd2Var3.C0.chat_photo.video_sizes.get(0), cd2Var3.C0.chat_photo);
                                                }
                                            }
                                            PhotoViewer.s0().n1(null, O0.photo.photo_big, null, oz5Var, null, null, null, 0, yc2Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    } else {
                                        TLRPC.UserProfilePhoto userProfilePhoto = b22.photo;
                                        if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                            PhotoViewer.s0().U1(null, cd2Var3, null);
                                            TLRPC.UserProfilePhoto userProfilePhoto2 = b22.photo;
                                            int i11 = userProfilePhoto2.dc_id;
                                            if (i11 != 0) {
                                                userProfilePhoto2.photo_big.dc_id = i11;
                                            }
                                            PhotoViewer.s0().n1(null, b22.photo.photo_big, null, null, null, null, null, 0, yc2Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    }
                                }
                                break;
                            case 2:
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", cd2Var3.A0);
                                bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                hk2 hk2Var = new hk2(bundle);
                                hk2Var.J0(cd2Var3.C0);
                                cd2Var3.presentFragment(hk2Var);
                                break;
                            case 3:
                                Bundle bundle2 = new Bundle();
                                bundle2.putLong("chat_id", cd2Var3.A0);
                                bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                hk2 hk2Var2 = new hk2(bundle2);
                                hk2Var2.J0(cd2Var3.C0);
                                cd2Var3.presentFragment(hk2Var2);
                                break;
                            case 4:
                                cd2Var3.presentFragment(new hx0(cd2Var3.A0));
                                break;
                            case 5:
                                cd2Var3.presentFragment(new lj1(-cd2Var3.A0));
                                break;
                            case 6:
                                cd2Var3.presentFragment(new ui1(cd2Var3.B0));
                                break;
                            case 7:
                                cd2Var3.presentFragment(elb.m0(cd2Var3.B0, false));
                                break;
                            case 8:
                                Bundle bundle3 = new Bundle();
                                bundle3.putLong("bot_id", cd2Var3.G0);
                                cd2Var3.presentFragment(new uh1(bundle3));
                                break;
                            case 9:
                                cd2Var3.presentFragment(new fc(cd2Var3.G0));
                                break;
                            case 10:
                                g31.u(view.getContext(), "https://t.me/BotFather?start=" + cd2.m0(cd2Var3.H0) + "-intro");
                                break;
                            case 11:
                                g31.u(view.getContext(), "https://t.me/BotFather?start=" + cd2.m0(cd2Var3.H0) + "-commands");
                                break;
                            case 12:
                                cd2Var3.v0();
                                break;
                            case 13:
                                g31.u(view.getContext(), "https://t.me/BotFather?start=" + cd2.m0(cd2Var3.H0));
                                break;
                            case 14:
                                cd2Var3.q0();
                                break;
                            case 15:
                                cd2 cd2Var4 = this.b;
                                dl.r(cd2Var4, false, cd2Var4.B0, null, false, true, true, false, new uc2(cd2Var4, (byte) 5));
                                break;
                            case 16:
                                if (an.L1(cd2Var3)) {
                                    xp6 xp6Var = new xp6(4);
                                    xp6Var.p0 = -cd2Var3.A0;
                                    TLRPC.ChatFull chatFull5 = cd2Var3.C0;
                                    if (chatFull5 != null) {
                                        a2c a2cVar = chatFull5.location;
                                        if (a2cVar instanceof b2c) {
                                            xp6Var.L0 = (b2c) a2cVar;
                                        }
                                    }
                                    xp6Var.P0 = new uc2(cd2Var3, (byte) 7);
                                    cd2Var3.presentFragment(xp6Var);
                                    break;
                                }
                                break;
                            case 17:
                                long j42 = cd2Var3.A0;
                                hod hodVar72 = cd2Var3.L;
                                qd2 qd2Var = new qd2(j42, hodVar72 != null && hodVar72.getVisibility() == 0);
                                TLRPC.ChatFull chatFull6 = cd2Var3.C0;
                                qd2Var.c0 = chatFull6;
                                if (chatFull6 != null) {
                                    TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                    if (tL_chatInviteExported != null) {
                                        qd2Var.p0 = tL_chatInviteExported;
                                    } else {
                                        qd2Var.l0(false);
                                    }
                                }
                                cd2Var3.presentFragment(qd2Var);
                                break;
                            case 18:
                                qd2 qd2Var2 = new qd2(cd2Var3.A0, false);
                                qd2Var2.u0 = true;
                                cd2Var3.presentFragment(qd2Var2);
                                break;
                            case 19:
                                long j5 = cd2Var3.A0;
                                le2 le2Var = new le2(null);
                                le2Var.w = new ArrayList();
                                le2Var.S = false;
                                le2Var.T = false;
                                le2Var.I = j5;
                                TLRPC.Chat O02 = le2Var.getMessagesController().O0(Long.valueOf(j5));
                                le2Var.f = O02;
                                le2Var.s = yg2.T(O02) && !le2Var.f.megagroup;
                                le2Var.h = cd2Var3.C0;
                                cd2Var3.presentFragment(le2Var);
                                break;
                            case 20:
                                g09 g09Var = new g09(cd2Var3.A0);
                                g09Var.s = new uc2(cd2Var3, b42);
                                cd2Var3.presentFragment(g09Var);
                                break;
                            case 21:
                                cd2Var3.n0();
                                break;
                            case 22:
                                ho5 ho5Var = new ho5(-cd2Var3.B0.id);
                                ho5Var.c = cd2Var3.Q0;
                                ho5Var.p0 = cd2Var3;
                                cd2Var3.presentFragment(ho5Var);
                                break;
                            case 23:
                                Bundle bundle4 = new Bundle();
                                bundle4.putLong("chat_id", cd2Var3.A0);
                                bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(cd2Var3.N0 || cd2Var3.B0.gigagroup) || yg2.Y(cd2Var3.B0)) ? 3 : 0);
                                hk2 hk2Var3 = new hk2(bundle4);
                                hk2Var3.J0(cd2Var3.C0);
                                cd2Var3.presentFragment(hk2Var3);
                                break;
                            case 24:
                                jx6 jx6Var = new jx6(cd2Var3.A0, 0, 0L);
                                TLRPC.ChatFull chatFull7 = cd2Var3.C0;
                                jx6Var.u0(chatFull7, chatFull7.exported_invite);
                                cd2Var3.presentFragment(jx6Var);
                                break;
                            default:
                                if (!yg2.V(cd2Var3.B0)) {
                                    Bundle bundle5 = new Bundle();
                                    bundle5.putLong("chat_id", cd2Var3.A0);
                                    ih2 ih2Var = new ih2(bundle5);
                                    TLRPC.ChatFull chatFull8 = cd2Var3.C0;
                                    ih2Var.b = chatFull8;
                                    if (chatFull8 != null) {
                                        if (ih2Var.a == null) {
                                            ih2Var.a = ih2Var.getMessagesController().O0(Long.valueOf(ih2Var.c));
                                        }
                                        ih2Var.d = new ArrayList();
                                        e2c e2cVar = chatFull8.available_reactions;
                                        if (e2cVar instanceof f2c) {
                                            ih2Var.w = (byte) 0;
                                        } else if (e2cVar instanceof g2c) {
                                            ih2Var.w = (byte) 2;
                                        } else if (e2cVar instanceof h2c) {
                                            h2c h2cVar = (h2c) e2cVar;
                                            while (r9 < h2cVar.reactions.size()) {
                                                if (h2cVar.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                    ih2Var.d.add(((TLRPC.TL_reactionEmoji) h2cVar.reactions.get(r9)).emoticon);
                                                }
                                                r9++;
                                            }
                                            ih2Var.w = (byte) 1;
                                        }
                                    }
                                    cd2Var3.presentFragment(ih2Var);
                                    break;
                                } else {
                                    cd2Var3.presentFragment(new nc2(cd2Var3.A0, cd2Var3.C0));
                                    break;
                                }
                        }
                    }
                });
            }
            if (cd2Var.N0 || !cd2Var.B0.creator) {
                context2 = context;
            } else {
                hod hodVar14 = new hod(23, null, context, false, true);
                context2 = context;
                cd2Var.V = hodVar14;
                qsd.Q(hodVar14, ord.L0(true), qsd.M(i), qsd.M(ord.c6));
                cd2Var.V.n(R.drawable.msg_topics, qo6.L0(2131752206), cd2Var.J0);
                cd2Var.V.getCheckBox().setIcon(cd2Var.K0 ? 0 : R.drawable.permission_locked);
                cd2Var.J.addView(cd2Var.V, tzg.c(-2.0f, -1));
                cd2Var.V.setOnClickListener(new pe1((Object) cd2Var, (Object) frameLayout, (byte) 16));
            }
            cd2Var.B0();
        } else {
            i = i8;
            i2 = -2;
            context2 = context;
            num = 1;
            cd2Var = this;
        }
        cd2Var.simpleActionBar.E();
        if (cd2Var.H0 == null && !yg2.d(cd2Var.B0) && cd2Var.S == null) {
            msdVar = null;
        } else {
            msdVar = null;
            cd2Var.a = cd2Var.simpleActionBar.D(1, qo6.L0(2131745508), null, null);
        }
        if (cd2Var.L == null && cd2Var.S == null && cd2Var.M == null && cd2Var.N == null && cd2Var.O == null && cd2Var.V == null) {
            i3 = -1;
        } else {
            xod xodVar = new xod(12, cd2Var.resourceProvider, context2);
            cd2Var.U = xodVar;
            if (cd2Var.V != null) {
                xodVar.setText(qo6.L0(2131750506));
            } else {
                xodVar.setFixedSize(12);
            }
            i3 = -1;
            t1Var.addView(cd2Var.U, tzg.o(-1, i2));
        }
        LinearLayout linearLayout6 = new LinearLayout(context2);
        cd2Var.W = linearLayout6;
        linearLayout6.setOrientation(1);
        t1Var.addView(cd2Var.W, tzg.o(i3, i2));
        if (cd2Var.B0 != null) {
            hod hodVar15 = new hod(context2);
            cd2Var.c0 = hodVar15;
            e4a L0 = ord.L0(false);
            int i11 = ord.c6;
            qsd.Q(hodVar15, L0, msdVar, qsd.M(i11));
            hod hodVar16 = cd2Var.c0;
            if (!yg2.T(cd2Var.B0)) {
                TLRPC.Chat chat6 = cd2Var.B0;
                if (!chat6.creator && (!yg2.N(chat6) || !yg2.d(cd2Var.B0))) {
                    i5 = 8;
                    hodVar16.setVisibility(i5);
                    final byte b13 = 23;
                    cd2Var.c0.setOnClickListener(new View.OnClickListener(cd2Var) { // from class: oc2
                        public final /* synthetic */ cd2 b;

                        {
                            this.b = cd2Var;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b32 = b13;
                            oz5 oz5Var = null;
                            byte b42 = 4;
                            cd2 cd2Var3 = this.b;
                            switch (b32) {
                                case 0:
                                    Bundle i92 = de9.i(9, "chatMode");
                                    i92.putLong("chat_id", cd2Var3.A0);
                                    i92.putLong("welcome_messages_chat_id", cd2Var3.A0);
                                    cd2Var3.presentFragment(new rx1(i92));
                                    break;
                                case 1:
                                    yc2 yc2Var = cd2Var3.V0;
                                    long j32 = cd2Var3.G0;
                                    if (!cd2Var3.s.g()) {
                                        TLRPC.User b22 = j32 == 0 ? null : cd2Var3.getMessagesController().b2(Long.valueOf(j32));
                                        if (b22 == null) {
                                            TLRPC.Chat O0 = cd2Var3.getMessagesController().O0(Long.valueOf(cd2Var3.A0));
                                            TLRPC.ChatPhoto chatPhoto = O0.photo;
                                            if (chatPhoto != null && chatPhoto.photo_big != null) {
                                                PhotoViewer.s0().U1(null, cd2Var3, null);
                                                TLRPC.ChatPhoto chatPhoto2 = O0.photo;
                                                int i102 = chatPhoto2.dc_id;
                                                if (i102 != 0) {
                                                    chatPhoto2.photo_big.dc_id = i102;
                                                }
                                                TLRPC.ChatFull chatFull42 = cd2Var3.C0;
                                                if (chatFull42 != null) {
                                                    TLRPC.Photo photo = chatFull42.chat_photo;
                                                    if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                        oz5Var = oz5.j(cd2Var3.C0.chat_photo.video_sizes.get(0), cd2Var3.C0.chat_photo);
                                                    }
                                                }
                                                PhotoViewer.s0().n1(null, O0.photo.photo_big, null, oz5Var, null, null, null, 0, yc2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        } else {
                                            TLRPC.UserProfilePhoto userProfilePhoto = b22.photo;
                                            if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                PhotoViewer.s0().U1(null, cd2Var3, null);
                                                TLRPC.UserProfilePhoto userProfilePhoto2 = b22.photo;
                                                int i112 = userProfilePhoto2.dc_id;
                                                if (i112 != 0) {
                                                    userProfilePhoto2.photo_big.dc_id = i112;
                                                }
                                                PhotoViewer.s0().n1(null, b22.photo.photo_big, null, null, null, null, null, 0, yc2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        }
                                    }
                                    break;
                                case 2:
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("chat_id", cd2Var3.A0);
                                    bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                    hk2 hk2Var = new hk2(bundle);
                                    hk2Var.J0(cd2Var3.C0);
                                    cd2Var3.presentFragment(hk2Var);
                                    break;
                                case 3:
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putLong("chat_id", cd2Var3.A0);
                                    bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                    hk2 hk2Var2 = new hk2(bundle2);
                                    hk2Var2.J0(cd2Var3.C0);
                                    cd2Var3.presentFragment(hk2Var2);
                                    break;
                                case 4:
                                    cd2Var3.presentFragment(new hx0(cd2Var3.A0));
                                    break;
                                case 5:
                                    cd2Var3.presentFragment(new lj1(-cd2Var3.A0));
                                    break;
                                case 6:
                                    cd2Var3.presentFragment(new ui1(cd2Var3.B0));
                                    break;
                                case 7:
                                    cd2Var3.presentFragment(elb.m0(cd2Var3.B0, false));
                                    break;
                                case 8:
                                    Bundle bundle3 = new Bundle();
                                    bundle3.putLong("bot_id", cd2Var3.G0);
                                    cd2Var3.presentFragment(new uh1(bundle3));
                                    break;
                                case 9:
                                    cd2Var3.presentFragment(new fc(cd2Var3.G0));
                                    break;
                                case 10:
                                    g31.u(view.getContext(), "https://t.me/BotFather?start=" + cd2.m0(cd2Var3.H0) + "-intro");
                                    break;
                                case 11:
                                    g31.u(view.getContext(), "https://t.me/BotFather?start=" + cd2.m0(cd2Var3.H0) + "-commands");
                                    break;
                                case 12:
                                    cd2Var3.v0();
                                    break;
                                case 13:
                                    g31.u(view.getContext(), "https://t.me/BotFather?start=" + cd2.m0(cd2Var3.H0));
                                    break;
                                case 14:
                                    cd2Var3.q0();
                                    break;
                                case 15:
                                    cd2 cd2Var4 = this.b;
                                    dl.r(cd2Var4, false, cd2Var4.B0, null, false, true, true, false, new uc2(cd2Var4, (byte) 5));
                                    break;
                                case 16:
                                    if (an.L1(cd2Var3)) {
                                        xp6 xp6Var = new xp6(4);
                                        xp6Var.p0 = -cd2Var3.A0;
                                        TLRPC.ChatFull chatFull5 = cd2Var3.C0;
                                        if (chatFull5 != null) {
                                            a2c a2cVar = chatFull5.location;
                                            if (a2cVar instanceof b2c) {
                                                xp6Var.L0 = (b2c) a2cVar;
                                            }
                                        }
                                        xp6Var.P0 = new uc2(cd2Var3, (byte) 7);
                                        cd2Var3.presentFragment(xp6Var);
                                        break;
                                    }
                                    break;
                                case 17:
                                    long j42 = cd2Var3.A0;
                                    hod hodVar72 = cd2Var3.L;
                                    qd2 qd2Var = new qd2(j42, hodVar72 != null && hodVar72.getVisibility() == 0);
                                    TLRPC.ChatFull chatFull6 = cd2Var3.C0;
                                    qd2Var.c0 = chatFull6;
                                    if (chatFull6 != null) {
                                        TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                        if (tL_chatInviteExported != null) {
                                            qd2Var.p0 = tL_chatInviteExported;
                                        } else {
                                            qd2Var.l0(false);
                                        }
                                    }
                                    cd2Var3.presentFragment(qd2Var);
                                    break;
                                case 18:
                                    qd2 qd2Var2 = new qd2(cd2Var3.A0, false);
                                    qd2Var2.u0 = true;
                                    cd2Var3.presentFragment(qd2Var2);
                                    break;
                                case 19:
                                    long j5 = cd2Var3.A0;
                                    le2 le2Var = new le2(null);
                                    le2Var.w = new ArrayList();
                                    le2Var.S = false;
                                    le2Var.T = false;
                                    le2Var.I = j5;
                                    TLRPC.Chat O02 = le2Var.getMessagesController().O0(Long.valueOf(j5));
                                    le2Var.f = O02;
                                    le2Var.s = yg2.T(O02) && !le2Var.f.megagroup;
                                    le2Var.h = cd2Var3.C0;
                                    cd2Var3.presentFragment(le2Var);
                                    break;
                                case 20:
                                    g09 g09Var = new g09(cd2Var3.A0);
                                    g09Var.s = new uc2(cd2Var3, b42);
                                    cd2Var3.presentFragment(g09Var);
                                    break;
                                case 21:
                                    cd2Var3.n0();
                                    break;
                                case 22:
                                    ho5 ho5Var = new ho5(-cd2Var3.B0.id);
                                    ho5Var.c = cd2Var3.Q0;
                                    ho5Var.p0 = cd2Var3;
                                    cd2Var3.presentFragment(ho5Var);
                                    break;
                                case 23:
                                    Bundle bundle4 = new Bundle();
                                    bundle4.putLong("chat_id", cd2Var3.A0);
                                    bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(cd2Var3.N0 || cd2Var3.B0.gigagroup) || yg2.Y(cd2Var3.B0)) ? 3 : 0);
                                    hk2 hk2Var3 = new hk2(bundle4);
                                    hk2Var3.J0(cd2Var3.C0);
                                    cd2Var3.presentFragment(hk2Var3);
                                    break;
                                case 24:
                                    jx6 jx6Var = new jx6(cd2Var3.A0, 0, 0L);
                                    TLRPC.ChatFull chatFull7 = cd2Var3.C0;
                                    jx6Var.u0(chatFull7, chatFull7.exported_invite);
                                    cd2Var3.presentFragment(jx6Var);
                                    break;
                                default:
                                    if (!yg2.V(cd2Var3.B0)) {
                                        Bundle bundle5 = new Bundle();
                                        bundle5.putLong("chat_id", cd2Var3.A0);
                                        ih2 ih2Var = new ih2(bundle5);
                                        TLRPC.ChatFull chatFull8 = cd2Var3.C0;
                                        ih2Var.b = chatFull8;
                                        if (chatFull8 != null) {
                                            if (ih2Var.a == null) {
                                                ih2Var.a = ih2Var.getMessagesController().O0(Long.valueOf(ih2Var.c));
                                            }
                                            ih2Var.d = new ArrayList();
                                            e2c e2cVar = chatFull8.available_reactions;
                                            if (e2cVar instanceof f2c) {
                                                ih2Var.w = (byte) 0;
                                            } else if (e2cVar instanceof g2c) {
                                                ih2Var.w = (byte) 2;
                                            } else if (e2cVar instanceof h2c) {
                                                h2c h2cVar = (h2c) e2cVar;
                                                while (r9 < h2cVar.reactions.size()) {
                                                    if (h2cVar.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                        ih2Var.d.add(((TLRPC.TL_reactionEmoji) h2cVar.reactions.get(r9)).emoticon);
                                                    }
                                                    r9++;
                                                }
                                                ih2Var.w = (byte) 1;
                                            }
                                        }
                                        cd2Var3.presentFragment(ih2Var);
                                        break;
                                    } else {
                                        cd2Var3.presentFragment(new nc2(cd2Var3.A0, cd2Var3.C0));
                                        break;
                                    }
                            }
                        }
                    });
                    hod hodVar17 = new hod(context2);
                    cd2Var.a0 = hodVar17;
                    qsd.Q(hodVar17, ord.L0(false), msdVar, qsd.M(i11));
                    final byte b14 = 24;
                    cd2Var.a0.setOnClickListener(new View.OnClickListener(cd2Var) { // from class: oc2
                        public final /* synthetic */ cd2 b;

                        {
                            this.b = cd2Var;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b32 = b14;
                            oz5 oz5Var = null;
                            byte b42 = 4;
                            cd2 cd2Var3 = this.b;
                            switch (b32) {
                                case 0:
                                    Bundle i92 = de9.i(9, "chatMode");
                                    i92.putLong("chat_id", cd2Var3.A0);
                                    i92.putLong("welcome_messages_chat_id", cd2Var3.A0);
                                    cd2Var3.presentFragment(new rx1(i92));
                                    break;
                                case 1:
                                    yc2 yc2Var = cd2Var3.V0;
                                    long j32 = cd2Var3.G0;
                                    if (!cd2Var3.s.g()) {
                                        TLRPC.User b22 = j32 == 0 ? null : cd2Var3.getMessagesController().b2(Long.valueOf(j32));
                                        if (b22 == null) {
                                            TLRPC.Chat O0 = cd2Var3.getMessagesController().O0(Long.valueOf(cd2Var3.A0));
                                            TLRPC.ChatPhoto chatPhoto = O0.photo;
                                            if (chatPhoto != null && chatPhoto.photo_big != null) {
                                                PhotoViewer.s0().U1(null, cd2Var3, null);
                                                TLRPC.ChatPhoto chatPhoto2 = O0.photo;
                                                int i102 = chatPhoto2.dc_id;
                                                if (i102 != 0) {
                                                    chatPhoto2.photo_big.dc_id = i102;
                                                }
                                                TLRPC.ChatFull chatFull42 = cd2Var3.C0;
                                                if (chatFull42 != null) {
                                                    TLRPC.Photo photo = chatFull42.chat_photo;
                                                    if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                        oz5Var = oz5.j(cd2Var3.C0.chat_photo.video_sizes.get(0), cd2Var3.C0.chat_photo);
                                                    }
                                                }
                                                PhotoViewer.s0().n1(null, O0.photo.photo_big, null, oz5Var, null, null, null, 0, yc2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        } else {
                                            TLRPC.UserProfilePhoto userProfilePhoto = b22.photo;
                                            if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                PhotoViewer.s0().U1(null, cd2Var3, null);
                                                TLRPC.UserProfilePhoto userProfilePhoto2 = b22.photo;
                                                int i112 = userProfilePhoto2.dc_id;
                                                if (i112 != 0) {
                                                    userProfilePhoto2.photo_big.dc_id = i112;
                                                }
                                                PhotoViewer.s0().n1(null, b22.photo.photo_big, null, null, null, null, null, 0, yc2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        }
                                    }
                                    break;
                                case 2:
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("chat_id", cd2Var3.A0);
                                    bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                    hk2 hk2Var = new hk2(bundle);
                                    hk2Var.J0(cd2Var3.C0);
                                    cd2Var3.presentFragment(hk2Var);
                                    break;
                                case 3:
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putLong("chat_id", cd2Var3.A0);
                                    bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                    hk2 hk2Var2 = new hk2(bundle2);
                                    hk2Var2.J0(cd2Var3.C0);
                                    cd2Var3.presentFragment(hk2Var2);
                                    break;
                                case 4:
                                    cd2Var3.presentFragment(new hx0(cd2Var3.A0));
                                    break;
                                case 5:
                                    cd2Var3.presentFragment(new lj1(-cd2Var3.A0));
                                    break;
                                case 6:
                                    cd2Var3.presentFragment(new ui1(cd2Var3.B0));
                                    break;
                                case 7:
                                    cd2Var3.presentFragment(elb.m0(cd2Var3.B0, false));
                                    break;
                                case 8:
                                    Bundle bundle3 = new Bundle();
                                    bundle3.putLong("bot_id", cd2Var3.G0);
                                    cd2Var3.presentFragment(new uh1(bundle3));
                                    break;
                                case 9:
                                    cd2Var3.presentFragment(new fc(cd2Var3.G0));
                                    break;
                                case 10:
                                    g31.u(view.getContext(), "https://t.me/BotFather?start=" + cd2.m0(cd2Var3.H0) + "-intro");
                                    break;
                                case 11:
                                    g31.u(view.getContext(), "https://t.me/BotFather?start=" + cd2.m0(cd2Var3.H0) + "-commands");
                                    break;
                                case 12:
                                    cd2Var3.v0();
                                    break;
                                case 13:
                                    g31.u(view.getContext(), "https://t.me/BotFather?start=" + cd2.m0(cd2Var3.H0));
                                    break;
                                case 14:
                                    cd2Var3.q0();
                                    break;
                                case 15:
                                    cd2 cd2Var4 = this.b;
                                    dl.r(cd2Var4, false, cd2Var4.B0, null, false, true, true, false, new uc2(cd2Var4, (byte) 5));
                                    break;
                                case 16:
                                    if (an.L1(cd2Var3)) {
                                        xp6 xp6Var = new xp6(4);
                                        xp6Var.p0 = -cd2Var3.A0;
                                        TLRPC.ChatFull chatFull5 = cd2Var3.C0;
                                        if (chatFull5 != null) {
                                            a2c a2cVar = chatFull5.location;
                                            if (a2cVar instanceof b2c) {
                                                xp6Var.L0 = (b2c) a2cVar;
                                            }
                                        }
                                        xp6Var.P0 = new uc2(cd2Var3, (byte) 7);
                                        cd2Var3.presentFragment(xp6Var);
                                        break;
                                    }
                                    break;
                                case 17:
                                    long j42 = cd2Var3.A0;
                                    hod hodVar72 = cd2Var3.L;
                                    qd2 qd2Var = new qd2(j42, hodVar72 != null && hodVar72.getVisibility() == 0);
                                    TLRPC.ChatFull chatFull6 = cd2Var3.C0;
                                    qd2Var.c0 = chatFull6;
                                    if (chatFull6 != null) {
                                        TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                        if (tL_chatInviteExported != null) {
                                            qd2Var.p0 = tL_chatInviteExported;
                                        } else {
                                            qd2Var.l0(false);
                                        }
                                    }
                                    cd2Var3.presentFragment(qd2Var);
                                    break;
                                case 18:
                                    qd2 qd2Var2 = new qd2(cd2Var3.A0, false);
                                    qd2Var2.u0 = true;
                                    cd2Var3.presentFragment(qd2Var2);
                                    break;
                                case 19:
                                    long j5 = cd2Var3.A0;
                                    le2 le2Var = new le2(null);
                                    le2Var.w = new ArrayList();
                                    le2Var.S = false;
                                    le2Var.T = false;
                                    le2Var.I = j5;
                                    TLRPC.Chat O02 = le2Var.getMessagesController().O0(Long.valueOf(j5));
                                    le2Var.f = O02;
                                    le2Var.s = yg2.T(O02) && !le2Var.f.megagroup;
                                    le2Var.h = cd2Var3.C0;
                                    cd2Var3.presentFragment(le2Var);
                                    break;
                                case 20:
                                    g09 g09Var = new g09(cd2Var3.A0);
                                    g09Var.s = new uc2(cd2Var3, b42);
                                    cd2Var3.presentFragment(g09Var);
                                    break;
                                case 21:
                                    cd2Var3.n0();
                                    break;
                                case 22:
                                    ho5 ho5Var = new ho5(-cd2Var3.B0.id);
                                    ho5Var.c = cd2Var3.Q0;
                                    ho5Var.p0 = cd2Var3;
                                    cd2Var3.presentFragment(ho5Var);
                                    break;
                                case 23:
                                    Bundle bundle4 = new Bundle();
                                    bundle4.putLong("chat_id", cd2Var3.A0);
                                    bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(cd2Var3.N0 || cd2Var3.B0.gigagroup) || yg2.Y(cd2Var3.B0)) ? 3 : 0);
                                    hk2 hk2Var3 = new hk2(bundle4);
                                    hk2Var3.J0(cd2Var3.C0);
                                    cd2Var3.presentFragment(hk2Var3);
                                    break;
                                case 24:
                                    jx6 jx6Var = new jx6(cd2Var3.A0, 0, 0L);
                                    TLRPC.ChatFull chatFull7 = cd2Var3.C0;
                                    jx6Var.u0(chatFull7, chatFull7.exported_invite);
                                    cd2Var3.presentFragment(jx6Var);
                                    break;
                                default:
                                    if (!yg2.V(cd2Var3.B0)) {
                                        Bundle bundle5 = new Bundle();
                                        bundle5.putLong("chat_id", cd2Var3.A0);
                                        ih2 ih2Var = new ih2(bundle5);
                                        TLRPC.ChatFull chatFull8 = cd2Var3.C0;
                                        ih2Var.b = chatFull8;
                                        if (chatFull8 != null) {
                                            if (ih2Var.a == null) {
                                                ih2Var.a = ih2Var.getMessagesController().O0(Long.valueOf(ih2Var.c));
                                            }
                                            ih2Var.d = new ArrayList();
                                            e2c e2cVar = chatFull8.available_reactions;
                                            if (e2cVar instanceof f2c) {
                                                ih2Var.w = (byte) 0;
                                            } else if (e2cVar instanceof g2c) {
                                                ih2Var.w = (byte) 2;
                                            } else if (e2cVar instanceof h2c) {
                                                h2c h2cVar = (h2c) e2cVar;
                                                while (r9 < h2cVar.reactions.size()) {
                                                    if (h2cVar.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                        ih2Var.d.add(((TLRPC.TL_reactionEmoji) h2cVar.reactions.get(r9)).emoticon);
                                                    }
                                                    r9++;
                                                }
                                                ih2Var.w = (byte) 1;
                                            }
                                        }
                                        cd2Var3.presentFragment(ih2Var);
                                        break;
                                    } else {
                                        cd2Var3.presentFragment(new nc2(cd2Var3.A0, cd2Var3.C0));
                                        break;
                                    }
                            }
                        }
                    });
                    hod hodVar18 = new hod(context2);
                    cd2Var.T = hodVar18;
                    qsd.Q(hodVar18, ord.L0(false), msdVar, qsd.M(i11));
                    final byte b15 = 25;
                    cd2Var.T.setOnClickListener(new View.OnClickListener(cd2Var) { // from class: oc2
                        public final /* synthetic */ cd2 b;

                        {
                            this.b = cd2Var;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b32 = b15;
                            oz5 oz5Var = null;
                            byte b42 = 4;
                            cd2 cd2Var3 = this.b;
                            switch (b32) {
                                case 0:
                                    Bundle i92 = de9.i(9, "chatMode");
                                    i92.putLong("chat_id", cd2Var3.A0);
                                    i92.putLong("welcome_messages_chat_id", cd2Var3.A0);
                                    cd2Var3.presentFragment(new rx1(i92));
                                    break;
                                case 1:
                                    yc2 yc2Var = cd2Var3.V0;
                                    long j32 = cd2Var3.G0;
                                    if (!cd2Var3.s.g()) {
                                        TLRPC.User b22 = j32 == 0 ? null : cd2Var3.getMessagesController().b2(Long.valueOf(j32));
                                        if (b22 == null) {
                                            TLRPC.Chat O0 = cd2Var3.getMessagesController().O0(Long.valueOf(cd2Var3.A0));
                                            TLRPC.ChatPhoto chatPhoto = O0.photo;
                                            if (chatPhoto != null && chatPhoto.photo_big != null) {
                                                PhotoViewer.s0().U1(null, cd2Var3, null);
                                                TLRPC.ChatPhoto chatPhoto2 = O0.photo;
                                                int i102 = chatPhoto2.dc_id;
                                                if (i102 != 0) {
                                                    chatPhoto2.photo_big.dc_id = i102;
                                                }
                                                TLRPC.ChatFull chatFull42 = cd2Var3.C0;
                                                if (chatFull42 != null) {
                                                    TLRPC.Photo photo = chatFull42.chat_photo;
                                                    if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                        oz5Var = oz5.j(cd2Var3.C0.chat_photo.video_sizes.get(0), cd2Var3.C0.chat_photo);
                                                    }
                                                }
                                                PhotoViewer.s0().n1(null, O0.photo.photo_big, null, oz5Var, null, null, null, 0, yc2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        } else {
                                            TLRPC.UserProfilePhoto userProfilePhoto = b22.photo;
                                            if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                PhotoViewer.s0().U1(null, cd2Var3, null);
                                                TLRPC.UserProfilePhoto userProfilePhoto2 = b22.photo;
                                                int i112 = userProfilePhoto2.dc_id;
                                                if (i112 != 0) {
                                                    userProfilePhoto2.photo_big.dc_id = i112;
                                                }
                                                PhotoViewer.s0().n1(null, b22.photo.photo_big, null, null, null, null, null, 0, yc2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        }
                                    }
                                    break;
                                case 2:
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("chat_id", cd2Var3.A0);
                                    bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                    hk2 hk2Var = new hk2(bundle);
                                    hk2Var.J0(cd2Var3.C0);
                                    cd2Var3.presentFragment(hk2Var);
                                    break;
                                case 3:
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putLong("chat_id", cd2Var3.A0);
                                    bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                    hk2 hk2Var2 = new hk2(bundle2);
                                    hk2Var2.J0(cd2Var3.C0);
                                    cd2Var3.presentFragment(hk2Var2);
                                    break;
                                case 4:
                                    cd2Var3.presentFragment(new hx0(cd2Var3.A0));
                                    break;
                                case 5:
                                    cd2Var3.presentFragment(new lj1(-cd2Var3.A0));
                                    break;
                                case 6:
                                    cd2Var3.presentFragment(new ui1(cd2Var3.B0));
                                    break;
                                case 7:
                                    cd2Var3.presentFragment(elb.m0(cd2Var3.B0, false));
                                    break;
                                case 8:
                                    Bundle bundle3 = new Bundle();
                                    bundle3.putLong("bot_id", cd2Var3.G0);
                                    cd2Var3.presentFragment(new uh1(bundle3));
                                    break;
                                case 9:
                                    cd2Var3.presentFragment(new fc(cd2Var3.G0));
                                    break;
                                case 10:
                                    g31.u(view.getContext(), "https://t.me/BotFather?start=" + cd2.m0(cd2Var3.H0) + "-intro");
                                    break;
                                case 11:
                                    g31.u(view.getContext(), "https://t.me/BotFather?start=" + cd2.m0(cd2Var3.H0) + "-commands");
                                    break;
                                case 12:
                                    cd2Var3.v0();
                                    break;
                                case 13:
                                    g31.u(view.getContext(), "https://t.me/BotFather?start=" + cd2.m0(cd2Var3.H0));
                                    break;
                                case 14:
                                    cd2Var3.q0();
                                    break;
                                case 15:
                                    cd2 cd2Var4 = this.b;
                                    dl.r(cd2Var4, false, cd2Var4.B0, null, false, true, true, false, new uc2(cd2Var4, (byte) 5));
                                    break;
                                case 16:
                                    if (an.L1(cd2Var3)) {
                                        xp6 xp6Var = new xp6(4);
                                        xp6Var.p0 = -cd2Var3.A0;
                                        TLRPC.ChatFull chatFull5 = cd2Var3.C0;
                                        if (chatFull5 != null) {
                                            a2c a2cVar = chatFull5.location;
                                            if (a2cVar instanceof b2c) {
                                                xp6Var.L0 = (b2c) a2cVar;
                                            }
                                        }
                                        xp6Var.P0 = new uc2(cd2Var3, (byte) 7);
                                        cd2Var3.presentFragment(xp6Var);
                                        break;
                                    }
                                    break;
                                case 17:
                                    long j42 = cd2Var3.A0;
                                    hod hodVar72 = cd2Var3.L;
                                    qd2 qd2Var = new qd2(j42, hodVar72 != null && hodVar72.getVisibility() == 0);
                                    TLRPC.ChatFull chatFull6 = cd2Var3.C0;
                                    qd2Var.c0 = chatFull6;
                                    if (chatFull6 != null) {
                                        TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                        if (tL_chatInviteExported != null) {
                                            qd2Var.p0 = tL_chatInviteExported;
                                        } else {
                                            qd2Var.l0(false);
                                        }
                                    }
                                    cd2Var3.presentFragment(qd2Var);
                                    break;
                                case 18:
                                    qd2 qd2Var2 = new qd2(cd2Var3.A0, false);
                                    qd2Var2.u0 = true;
                                    cd2Var3.presentFragment(qd2Var2);
                                    break;
                                case 19:
                                    long j5 = cd2Var3.A0;
                                    le2 le2Var = new le2(null);
                                    le2Var.w = new ArrayList();
                                    le2Var.S = false;
                                    le2Var.T = false;
                                    le2Var.I = j5;
                                    TLRPC.Chat O02 = le2Var.getMessagesController().O0(Long.valueOf(j5));
                                    le2Var.f = O02;
                                    le2Var.s = yg2.T(O02) && !le2Var.f.megagroup;
                                    le2Var.h = cd2Var3.C0;
                                    cd2Var3.presentFragment(le2Var);
                                    break;
                                case 20:
                                    g09 g09Var = new g09(cd2Var3.A0);
                                    g09Var.s = new uc2(cd2Var3, b42);
                                    cd2Var3.presentFragment(g09Var);
                                    break;
                                case 21:
                                    cd2Var3.n0();
                                    break;
                                case 22:
                                    ho5 ho5Var = new ho5(-cd2Var3.B0.id);
                                    ho5Var.c = cd2Var3.Q0;
                                    ho5Var.p0 = cd2Var3;
                                    cd2Var3.presentFragment(ho5Var);
                                    break;
                                case 23:
                                    Bundle bundle4 = new Bundle();
                                    bundle4.putLong("chat_id", cd2Var3.A0);
                                    bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(cd2Var3.N0 || cd2Var3.B0.gigagroup) || yg2.Y(cd2Var3.B0)) ? 3 : 0);
                                    hk2 hk2Var3 = new hk2(bundle4);
                                    hk2Var3.J0(cd2Var3.C0);
                                    cd2Var3.presentFragment(hk2Var3);
                                    break;
                                case 24:
                                    jx6 jx6Var = new jx6(cd2Var3.A0, 0, 0L);
                                    TLRPC.ChatFull chatFull7 = cd2Var3.C0;
                                    jx6Var.u0(chatFull7, chatFull7.exported_invite);
                                    cd2Var3.presentFragment(jx6Var);
                                    break;
                                default:
                                    if (!yg2.V(cd2Var3.B0)) {
                                        Bundle bundle5 = new Bundle();
                                        bundle5.putLong("chat_id", cd2Var3.A0);
                                        ih2 ih2Var = new ih2(bundle5);
                                        TLRPC.ChatFull chatFull8 = cd2Var3.C0;
                                        ih2Var.b = chatFull8;
                                        if (chatFull8 != null) {
                                            if (ih2Var.a == null) {
                                                ih2Var.a = ih2Var.getMessagesController().O0(Long.valueOf(ih2Var.c));
                                            }
                                            ih2Var.d = new ArrayList();
                                            e2c e2cVar = chatFull8.available_reactions;
                                            if (e2cVar instanceof f2c) {
                                                ih2Var.w = (byte) 0;
                                            } else if (e2cVar instanceof g2c) {
                                                ih2Var.w = (byte) 2;
                                            } else if (e2cVar instanceof h2c) {
                                                h2c h2cVar = (h2c) e2cVar;
                                                while (r9 < h2cVar.reactions.size()) {
                                                    if (h2cVar.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                        ih2Var.d.add(((TLRPC.TL_reactionEmoji) h2cVar.reactions.get(r9)).emoticon);
                                                    }
                                                    r9++;
                                                }
                                                ih2Var.w = (byte) 1;
                                            }
                                        }
                                        cd2Var3.presentFragment(ih2Var);
                                        break;
                                    } else {
                                        cd2Var3.presentFragment(new nc2(cd2Var3.A0, cd2Var3.C0));
                                        break;
                                    }
                            }
                        }
                    });
                    if (yg2.y(28, cd2Var.B0)) {
                        z3 = false;
                    } else {
                        hod hodVar19 = new hod(context2);
                        cd2Var.j0 = hodVar19;
                        z3 = false;
                        qsd.Q(hodVar19, ord.L0(false), msdVar, qsd.M(i11));
                        hod hodVar20 = cd2Var.j0;
                        final boolean z9 = false ? 1 : 0;
                        hodVar20.setOnClickListener(new View.OnClickListener(cd2Var) { // from class: oc2
                            public final /* synthetic */ cd2 b;

                            {
                                this.b = cd2Var;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                byte b32 = z9;
                                oz5 oz5Var = null;
                                byte b42 = 4;
                                cd2 cd2Var3 = this.b;
                                switch (b32) {
                                    case 0:
                                        Bundle i92 = de9.i(9, "chatMode");
                                        i92.putLong("chat_id", cd2Var3.A0);
                                        i92.putLong("welcome_messages_chat_id", cd2Var3.A0);
                                        cd2Var3.presentFragment(new rx1(i92));
                                        break;
                                    case 1:
                                        yc2 yc2Var = cd2Var3.V0;
                                        long j32 = cd2Var3.G0;
                                        if (!cd2Var3.s.g()) {
                                            TLRPC.User b22 = j32 == 0 ? null : cd2Var3.getMessagesController().b2(Long.valueOf(j32));
                                            if (b22 == null) {
                                                TLRPC.Chat O0 = cd2Var3.getMessagesController().O0(Long.valueOf(cd2Var3.A0));
                                                TLRPC.ChatPhoto chatPhoto = O0.photo;
                                                if (chatPhoto != null && chatPhoto.photo_big != null) {
                                                    PhotoViewer.s0().U1(null, cd2Var3, null);
                                                    TLRPC.ChatPhoto chatPhoto2 = O0.photo;
                                                    int i102 = chatPhoto2.dc_id;
                                                    if (i102 != 0) {
                                                        chatPhoto2.photo_big.dc_id = i102;
                                                    }
                                                    TLRPC.ChatFull chatFull42 = cd2Var3.C0;
                                                    if (chatFull42 != null) {
                                                        TLRPC.Photo photo = chatFull42.chat_photo;
                                                        if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                            oz5Var = oz5.j(cd2Var3.C0.chat_photo.video_sizes.get(0), cd2Var3.C0.chat_photo);
                                                        }
                                                    }
                                                    PhotoViewer.s0().n1(null, O0.photo.photo_big, null, oz5Var, null, null, null, 0, yc2Var, null, 0L, 0L, 0L, true, null, null);
                                                    break;
                                                }
                                            } else {
                                                TLRPC.UserProfilePhoto userProfilePhoto = b22.photo;
                                                if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                    PhotoViewer.s0().U1(null, cd2Var3, null);
                                                    TLRPC.UserProfilePhoto userProfilePhoto2 = b22.photo;
                                                    int i112 = userProfilePhoto2.dc_id;
                                                    if (i112 != 0) {
                                                        userProfilePhoto2.photo_big.dc_id = i112;
                                                    }
                                                    PhotoViewer.s0().n1(null, b22.photo.photo_big, null, null, null, null, null, 0, yc2Var, null, 0L, 0L, 0L, true, null, null);
                                                    break;
                                                }
                                            }
                                        }
                                        break;
                                    case 2:
                                        Bundle bundle = new Bundle();
                                        bundle.putLong("chat_id", cd2Var3.A0);
                                        bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                        hk2 hk2Var = new hk2(bundle);
                                        hk2Var.J0(cd2Var3.C0);
                                        cd2Var3.presentFragment(hk2Var);
                                        break;
                                    case 3:
                                        Bundle bundle2 = new Bundle();
                                        bundle2.putLong("chat_id", cd2Var3.A0);
                                        bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                        hk2 hk2Var2 = new hk2(bundle2);
                                        hk2Var2.J0(cd2Var3.C0);
                                        cd2Var3.presentFragment(hk2Var2);
                                        break;
                                    case 4:
                                        cd2Var3.presentFragment(new hx0(cd2Var3.A0));
                                        break;
                                    case 5:
                                        cd2Var3.presentFragment(new lj1(-cd2Var3.A0));
                                        break;
                                    case 6:
                                        cd2Var3.presentFragment(new ui1(cd2Var3.B0));
                                        break;
                                    case 7:
                                        cd2Var3.presentFragment(elb.m0(cd2Var3.B0, false));
                                        break;
                                    case 8:
                                        Bundle bundle3 = new Bundle();
                                        bundle3.putLong("bot_id", cd2Var3.G0);
                                        cd2Var3.presentFragment(new uh1(bundle3));
                                        break;
                                    case 9:
                                        cd2Var3.presentFragment(new fc(cd2Var3.G0));
                                        break;
                                    case 10:
                                        g31.u(view.getContext(), "https://t.me/BotFather?start=" + cd2.m0(cd2Var3.H0) + "-intro");
                                        break;
                                    case 11:
                                        g31.u(view.getContext(), "https://t.me/BotFather?start=" + cd2.m0(cd2Var3.H0) + "-commands");
                                        break;
                                    case 12:
                                        cd2Var3.v0();
                                        break;
                                    case 13:
                                        g31.u(view.getContext(), "https://t.me/BotFather?start=" + cd2.m0(cd2Var3.H0));
                                        break;
                                    case 14:
                                        cd2Var3.q0();
                                        break;
                                    case 15:
                                        cd2 cd2Var4 = this.b;
                                        dl.r(cd2Var4, false, cd2Var4.B0, null, false, true, true, false, new uc2(cd2Var4, (byte) 5));
                                        break;
                                    case 16:
                                        if (an.L1(cd2Var3)) {
                                            xp6 xp6Var = new xp6(4);
                                            xp6Var.p0 = -cd2Var3.A0;
                                            TLRPC.ChatFull chatFull5 = cd2Var3.C0;
                                            if (chatFull5 != null) {
                                                a2c a2cVar = chatFull5.location;
                                                if (a2cVar instanceof b2c) {
                                                    xp6Var.L0 = (b2c) a2cVar;
                                                }
                                            }
                                            xp6Var.P0 = new uc2(cd2Var3, (byte) 7);
                                            cd2Var3.presentFragment(xp6Var);
                                            break;
                                        }
                                        break;
                                    case 17:
                                        long j42 = cd2Var3.A0;
                                        hod hodVar72 = cd2Var3.L;
                                        qd2 qd2Var = new qd2(j42, hodVar72 != null && hodVar72.getVisibility() == 0);
                                        TLRPC.ChatFull chatFull6 = cd2Var3.C0;
                                        qd2Var.c0 = chatFull6;
                                        if (chatFull6 != null) {
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                            if (tL_chatInviteExported != null) {
                                                qd2Var.p0 = tL_chatInviteExported;
                                            } else {
                                                qd2Var.l0(false);
                                            }
                                        }
                                        cd2Var3.presentFragment(qd2Var);
                                        break;
                                    case 18:
                                        qd2 qd2Var2 = new qd2(cd2Var3.A0, false);
                                        qd2Var2.u0 = true;
                                        cd2Var3.presentFragment(qd2Var2);
                                        break;
                                    case 19:
                                        long j5 = cd2Var3.A0;
                                        le2 le2Var = new le2(null);
                                        le2Var.w = new ArrayList();
                                        le2Var.S = false;
                                        le2Var.T = false;
                                        le2Var.I = j5;
                                        TLRPC.Chat O02 = le2Var.getMessagesController().O0(Long.valueOf(j5));
                                        le2Var.f = O02;
                                        le2Var.s = yg2.T(O02) && !le2Var.f.megagroup;
                                        le2Var.h = cd2Var3.C0;
                                        cd2Var3.presentFragment(le2Var);
                                        break;
                                    case 20:
                                        g09 g09Var = new g09(cd2Var3.A0);
                                        g09Var.s = new uc2(cd2Var3, b42);
                                        cd2Var3.presentFragment(g09Var);
                                        break;
                                    case 21:
                                        cd2Var3.n0();
                                        break;
                                    case 22:
                                        ho5 ho5Var = new ho5(-cd2Var3.B0.id);
                                        ho5Var.c = cd2Var3.Q0;
                                        ho5Var.p0 = cd2Var3;
                                        cd2Var3.presentFragment(ho5Var);
                                        break;
                                    case 23:
                                        Bundle bundle4 = new Bundle();
                                        bundle4.putLong("chat_id", cd2Var3.A0);
                                        bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(cd2Var3.N0 || cd2Var3.B0.gigagroup) || yg2.Y(cd2Var3.B0)) ? 3 : 0);
                                        hk2 hk2Var3 = new hk2(bundle4);
                                        hk2Var3.J0(cd2Var3.C0);
                                        cd2Var3.presentFragment(hk2Var3);
                                        break;
                                    case 24:
                                        jx6 jx6Var = new jx6(cd2Var3.A0, 0, 0L);
                                        TLRPC.ChatFull chatFull7 = cd2Var3.C0;
                                        jx6Var.u0(chatFull7, chatFull7.exported_invite);
                                        cd2Var3.presentFragment(jx6Var);
                                        break;
                                    default:
                                        if (!yg2.V(cd2Var3.B0)) {
                                            Bundle bundle5 = new Bundle();
                                            bundle5.putLong("chat_id", cd2Var3.A0);
                                            ih2 ih2Var = new ih2(bundle5);
                                            TLRPC.ChatFull chatFull8 = cd2Var3.C0;
                                            ih2Var.b = chatFull8;
                                            if (chatFull8 != null) {
                                                if (ih2Var.a == null) {
                                                    ih2Var.a = ih2Var.getMessagesController().O0(Long.valueOf(ih2Var.c));
                                                }
                                                ih2Var.d = new ArrayList();
                                                e2c e2cVar = chatFull8.available_reactions;
                                                if (e2cVar instanceof f2c) {
                                                    ih2Var.w = (byte) 0;
                                                } else if (e2cVar instanceof g2c) {
                                                    ih2Var.w = (byte) 2;
                                                } else if (e2cVar instanceof h2c) {
                                                    h2c h2cVar = (h2c) e2cVar;
                                                    while (r9 < h2cVar.reactions.size()) {
                                                        if (h2cVar.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                            ih2Var.d.add(((TLRPC.TL_reactionEmoji) h2cVar.reactions.get(r9)).emoticon);
                                                        }
                                                        r9++;
                                                    }
                                                    ih2Var.w = (byte) 1;
                                                }
                                            }
                                            cd2Var3.presentFragment(ih2Var);
                                            break;
                                        } else {
                                            cd2Var3.presentFragment(new nc2(cd2Var3.A0, cd2Var3.C0));
                                            break;
                                        }
                                }
                            }
                        });
                        cd2Var.l0();
                    }
                    hod hodVar21 = new hod(context2);
                    cd2Var.b0 = hodVar21;
                    qsd.Q(hodVar21, ord.L0(z3), msdVar, qsd.M(i11));
                    final byte b16 = 2;
                    cd2Var.b0.setOnClickListener(new View.OnClickListener(cd2Var) { // from class: oc2
                        public final /* synthetic */ cd2 b;

                        {
                            this.b = cd2Var;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b32 = b16;
                            oz5 oz5Var = null;
                            byte b42 = 4;
                            cd2 cd2Var3 = this.b;
                            switch (b32) {
                                case 0:
                                    Bundle i92 = de9.i(9, "chatMode");
                                    i92.putLong("chat_id", cd2Var3.A0);
                                    i92.putLong("welcome_messages_chat_id", cd2Var3.A0);
                                    cd2Var3.presentFragment(new rx1(i92));
                                    break;
                                case 1:
                                    yc2 yc2Var = cd2Var3.V0;
                                    long j32 = cd2Var3.G0;
                                    if (!cd2Var3.s.g()) {
                                        TLRPC.User b22 = j32 == 0 ? null : cd2Var3.getMessagesController().b2(Long.valueOf(j32));
                                        if (b22 == null) {
                                            TLRPC.Chat O0 = cd2Var3.getMessagesController().O0(Long.valueOf(cd2Var3.A0));
                                            TLRPC.ChatPhoto chatPhoto = O0.photo;
                                            if (chatPhoto != null && chatPhoto.photo_big != null) {
                                                PhotoViewer.s0().U1(null, cd2Var3, null);
                                                TLRPC.ChatPhoto chatPhoto2 = O0.photo;
                                                int i102 = chatPhoto2.dc_id;
                                                if (i102 != 0) {
                                                    chatPhoto2.photo_big.dc_id = i102;
                                                }
                                                TLRPC.ChatFull chatFull42 = cd2Var3.C0;
                                                if (chatFull42 != null) {
                                                    TLRPC.Photo photo = chatFull42.chat_photo;
                                                    if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                        oz5Var = oz5.j(cd2Var3.C0.chat_photo.video_sizes.get(0), cd2Var3.C0.chat_photo);
                                                    }
                                                }
                                                PhotoViewer.s0().n1(null, O0.photo.photo_big, null, oz5Var, null, null, null, 0, yc2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        } else {
                                            TLRPC.UserProfilePhoto userProfilePhoto = b22.photo;
                                            if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                PhotoViewer.s0().U1(null, cd2Var3, null);
                                                TLRPC.UserProfilePhoto userProfilePhoto2 = b22.photo;
                                                int i112 = userProfilePhoto2.dc_id;
                                                if (i112 != 0) {
                                                    userProfilePhoto2.photo_big.dc_id = i112;
                                                }
                                                PhotoViewer.s0().n1(null, b22.photo.photo_big, null, null, null, null, null, 0, yc2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        }
                                    }
                                    break;
                                case 2:
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("chat_id", cd2Var3.A0);
                                    bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                    hk2 hk2Var = new hk2(bundle);
                                    hk2Var.J0(cd2Var3.C0);
                                    cd2Var3.presentFragment(hk2Var);
                                    break;
                                case 3:
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putLong("chat_id", cd2Var3.A0);
                                    bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                    hk2 hk2Var2 = new hk2(bundle2);
                                    hk2Var2.J0(cd2Var3.C0);
                                    cd2Var3.presentFragment(hk2Var2);
                                    break;
                                case 4:
                                    cd2Var3.presentFragment(new hx0(cd2Var3.A0));
                                    break;
                                case 5:
                                    cd2Var3.presentFragment(new lj1(-cd2Var3.A0));
                                    break;
                                case 6:
                                    cd2Var3.presentFragment(new ui1(cd2Var3.B0));
                                    break;
                                case 7:
                                    cd2Var3.presentFragment(elb.m0(cd2Var3.B0, false));
                                    break;
                                case 8:
                                    Bundle bundle3 = new Bundle();
                                    bundle3.putLong("bot_id", cd2Var3.G0);
                                    cd2Var3.presentFragment(new uh1(bundle3));
                                    break;
                                case 9:
                                    cd2Var3.presentFragment(new fc(cd2Var3.G0));
                                    break;
                                case 10:
                                    g31.u(view.getContext(), "https://t.me/BotFather?start=" + cd2.m0(cd2Var3.H0) + "-intro");
                                    break;
                                case 11:
                                    g31.u(view.getContext(), "https://t.me/BotFather?start=" + cd2.m0(cd2Var3.H0) + "-commands");
                                    break;
                                case 12:
                                    cd2Var3.v0();
                                    break;
                                case 13:
                                    g31.u(view.getContext(), "https://t.me/BotFather?start=" + cd2.m0(cd2Var3.H0));
                                    break;
                                case 14:
                                    cd2Var3.q0();
                                    break;
                                case 15:
                                    cd2 cd2Var4 = this.b;
                                    dl.r(cd2Var4, false, cd2Var4.B0, null, false, true, true, false, new uc2(cd2Var4, (byte) 5));
                                    break;
                                case 16:
                                    if (an.L1(cd2Var3)) {
                                        xp6 xp6Var = new xp6(4);
                                        xp6Var.p0 = -cd2Var3.A0;
                                        TLRPC.ChatFull chatFull5 = cd2Var3.C0;
                                        if (chatFull5 != null) {
                                            a2c a2cVar = chatFull5.location;
                                            if (a2cVar instanceof b2c) {
                                                xp6Var.L0 = (b2c) a2cVar;
                                            }
                                        }
                                        xp6Var.P0 = new uc2(cd2Var3, (byte) 7);
                                        cd2Var3.presentFragment(xp6Var);
                                        break;
                                    }
                                    break;
                                case 17:
                                    long j42 = cd2Var3.A0;
                                    hod hodVar72 = cd2Var3.L;
                                    qd2 qd2Var = new qd2(j42, hodVar72 != null && hodVar72.getVisibility() == 0);
                                    TLRPC.ChatFull chatFull6 = cd2Var3.C0;
                                    qd2Var.c0 = chatFull6;
                                    if (chatFull6 != null) {
                                        TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                        if (tL_chatInviteExported != null) {
                                            qd2Var.p0 = tL_chatInviteExported;
                                        } else {
                                            qd2Var.l0(false);
                                        }
                                    }
                                    cd2Var3.presentFragment(qd2Var);
                                    break;
                                case 18:
                                    qd2 qd2Var2 = new qd2(cd2Var3.A0, false);
                                    qd2Var2.u0 = true;
                                    cd2Var3.presentFragment(qd2Var2);
                                    break;
                                case 19:
                                    long j5 = cd2Var3.A0;
                                    le2 le2Var = new le2(null);
                                    le2Var.w = new ArrayList();
                                    le2Var.S = false;
                                    le2Var.T = false;
                                    le2Var.I = j5;
                                    TLRPC.Chat O02 = le2Var.getMessagesController().O0(Long.valueOf(j5));
                                    le2Var.f = O02;
                                    le2Var.s = yg2.T(O02) && !le2Var.f.megagroup;
                                    le2Var.h = cd2Var3.C0;
                                    cd2Var3.presentFragment(le2Var);
                                    break;
                                case 20:
                                    g09 g09Var = new g09(cd2Var3.A0);
                                    g09Var.s = new uc2(cd2Var3, b42);
                                    cd2Var3.presentFragment(g09Var);
                                    break;
                                case 21:
                                    cd2Var3.n0();
                                    break;
                                case 22:
                                    ho5 ho5Var = new ho5(-cd2Var3.B0.id);
                                    ho5Var.c = cd2Var3.Q0;
                                    ho5Var.p0 = cd2Var3;
                                    cd2Var3.presentFragment(ho5Var);
                                    break;
                                case 23:
                                    Bundle bundle4 = new Bundle();
                                    bundle4.putLong("chat_id", cd2Var3.A0);
                                    bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(cd2Var3.N0 || cd2Var3.B0.gigagroup) || yg2.Y(cd2Var3.B0)) ? 3 : 0);
                                    hk2 hk2Var3 = new hk2(bundle4);
                                    hk2Var3.J0(cd2Var3.C0);
                                    cd2Var3.presentFragment(hk2Var3);
                                    break;
                                case 24:
                                    jx6 jx6Var = new jx6(cd2Var3.A0, 0, 0L);
                                    TLRPC.ChatFull chatFull7 = cd2Var3.C0;
                                    jx6Var.u0(chatFull7, chatFull7.exported_invite);
                                    cd2Var3.presentFragment(jx6Var);
                                    break;
                                default:
                                    if (!yg2.V(cd2Var3.B0)) {
                                        Bundle bundle5 = new Bundle();
                                        bundle5.putLong("chat_id", cd2Var3.A0);
                                        ih2 ih2Var = new ih2(bundle5);
                                        TLRPC.ChatFull chatFull8 = cd2Var3.C0;
                                        ih2Var.b = chatFull8;
                                        if (chatFull8 != null) {
                                            if (ih2Var.a == null) {
                                                ih2Var.a = ih2Var.getMessagesController().O0(Long.valueOf(ih2Var.c));
                                            }
                                            ih2Var.d = new ArrayList();
                                            e2c e2cVar = chatFull8.available_reactions;
                                            if (e2cVar instanceof f2c) {
                                                ih2Var.w = (byte) 0;
                                            } else if (e2cVar instanceof g2c) {
                                                ih2Var.w = (byte) 2;
                                            } else if (e2cVar instanceof h2c) {
                                                h2c h2cVar = (h2c) e2cVar;
                                                while (r9 < h2cVar.reactions.size()) {
                                                    if (h2cVar.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                        ih2Var.d.add(((TLRPC.TL_reactionEmoji) h2cVar.reactions.get(r9)).emoticon);
                                                    }
                                                    r9++;
                                                }
                                                ih2Var.w = (byte) 1;
                                            }
                                        }
                                        cd2Var3.presentFragment(ih2Var);
                                        break;
                                    } else {
                                        cd2Var3.presentFragment(new nc2(cd2Var3.A0, cd2Var3.C0));
                                        break;
                                    }
                            }
                        }
                    });
                    hod hodVar22 = new hod(context2);
                    cd2Var.Y = hodVar22;
                    qsd.Q(hodVar22, ord.L0(z3), msdVar, qsd.M(i11));
                    final byte b17 = 3;
                    cd2Var.Y.setOnClickListener(new View.OnClickListener(cd2Var) { // from class: oc2
                        public final /* synthetic */ cd2 b;

                        {
                            this.b = cd2Var;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b32 = b17;
                            oz5 oz5Var = null;
                            byte b42 = 4;
                            cd2 cd2Var3 = this.b;
                            switch (b32) {
                                case 0:
                                    Bundle i92 = de9.i(9, "chatMode");
                                    i92.putLong("chat_id", cd2Var3.A0);
                                    i92.putLong("welcome_messages_chat_id", cd2Var3.A0);
                                    cd2Var3.presentFragment(new rx1(i92));
                                    break;
                                case 1:
                                    yc2 yc2Var = cd2Var3.V0;
                                    long j32 = cd2Var3.G0;
                                    if (!cd2Var3.s.g()) {
                                        TLRPC.User b22 = j32 == 0 ? null : cd2Var3.getMessagesController().b2(Long.valueOf(j32));
                                        if (b22 == null) {
                                            TLRPC.Chat O0 = cd2Var3.getMessagesController().O0(Long.valueOf(cd2Var3.A0));
                                            TLRPC.ChatPhoto chatPhoto = O0.photo;
                                            if (chatPhoto != null && chatPhoto.photo_big != null) {
                                                PhotoViewer.s0().U1(null, cd2Var3, null);
                                                TLRPC.ChatPhoto chatPhoto2 = O0.photo;
                                                int i102 = chatPhoto2.dc_id;
                                                if (i102 != 0) {
                                                    chatPhoto2.photo_big.dc_id = i102;
                                                }
                                                TLRPC.ChatFull chatFull42 = cd2Var3.C0;
                                                if (chatFull42 != null) {
                                                    TLRPC.Photo photo = chatFull42.chat_photo;
                                                    if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                        oz5Var = oz5.j(cd2Var3.C0.chat_photo.video_sizes.get(0), cd2Var3.C0.chat_photo);
                                                    }
                                                }
                                                PhotoViewer.s0().n1(null, O0.photo.photo_big, null, oz5Var, null, null, null, 0, yc2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        } else {
                                            TLRPC.UserProfilePhoto userProfilePhoto = b22.photo;
                                            if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                PhotoViewer.s0().U1(null, cd2Var3, null);
                                                TLRPC.UserProfilePhoto userProfilePhoto2 = b22.photo;
                                                int i112 = userProfilePhoto2.dc_id;
                                                if (i112 != 0) {
                                                    userProfilePhoto2.photo_big.dc_id = i112;
                                                }
                                                PhotoViewer.s0().n1(null, b22.photo.photo_big, null, null, null, null, null, 0, yc2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        }
                                    }
                                    break;
                                case 2:
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("chat_id", cd2Var3.A0);
                                    bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                    hk2 hk2Var = new hk2(bundle);
                                    hk2Var.J0(cd2Var3.C0);
                                    cd2Var3.presentFragment(hk2Var);
                                    break;
                                case 3:
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putLong("chat_id", cd2Var3.A0);
                                    bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                    hk2 hk2Var2 = new hk2(bundle2);
                                    hk2Var2.J0(cd2Var3.C0);
                                    cd2Var3.presentFragment(hk2Var2);
                                    break;
                                case 4:
                                    cd2Var3.presentFragment(new hx0(cd2Var3.A0));
                                    break;
                                case 5:
                                    cd2Var3.presentFragment(new lj1(-cd2Var3.A0));
                                    break;
                                case 6:
                                    cd2Var3.presentFragment(new ui1(cd2Var3.B0));
                                    break;
                                case 7:
                                    cd2Var3.presentFragment(elb.m0(cd2Var3.B0, false));
                                    break;
                                case 8:
                                    Bundle bundle3 = new Bundle();
                                    bundle3.putLong("bot_id", cd2Var3.G0);
                                    cd2Var3.presentFragment(new uh1(bundle3));
                                    break;
                                case 9:
                                    cd2Var3.presentFragment(new fc(cd2Var3.G0));
                                    break;
                                case 10:
                                    g31.u(view.getContext(), "https://t.me/BotFather?start=" + cd2.m0(cd2Var3.H0) + "-intro");
                                    break;
                                case 11:
                                    g31.u(view.getContext(), "https://t.me/BotFather?start=" + cd2.m0(cd2Var3.H0) + "-commands");
                                    break;
                                case 12:
                                    cd2Var3.v0();
                                    break;
                                case 13:
                                    g31.u(view.getContext(), "https://t.me/BotFather?start=" + cd2.m0(cd2Var3.H0));
                                    break;
                                case 14:
                                    cd2Var3.q0();
                                    break;
                                case 15:
                                    cd2 cd2Var4 = this.b;
                                    dl.r(cd2Var4, false, cd2Var4.B0, null, false, true, true, false, new uc2(cd2Var4, (byte) 5));
                                    break;
                                case 16:
                                    if (an.L1(cd2Var3)) {
                                        xp6 xp6Var = new xp6(4);
                                        xp6Var.p0 = -cd2Var3.A0;
                                        TLRPC.ChatFull chatFull5 = cd2Var3.C0;
                                        if (chatFull5 != null) {
                                            a2c a2cVar = chatFull5.location;
                                            if (a2cVar instanceof b2c) {
                                                xp6Var.L0 = (b2c) a2cVar;
                                            }
                                        }
                                        xp6Var.P0 = new uc2(cd2Var3, (byte) 7);
                                        cd2Var3.presentFragment(xp6Var);
                                        break;
                                    }
                                    break;
                                case 17:
                                    long j42 = cd2Var3.A0;
                                    hod hodVar72 = cd2Var3.L;
                                    qd2 qd2Var = new qd2(j42, hodVar72 != null && hodVar72.getVisibility() == 0);
                                    TLRPC.ChatFull chatFull6 = cd2Var3.C0;
                                    qd2Var.c0 = chatFull6;
                                    if (chatFull6 != null) {
                                        TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                        if (tL_chatInviteExported != null) {
                                            qd2Var.p0 = tL_chatInviteExported;
                                        } else {
                                            qd2Var.l0(false);
                                        }
                                    }
                                    cd2Var3.presentFragment(qd2Var);
                                    break;
                                case 18:
                                    qd2 qd2Var2 = new qd2(cd2Var3.A0, false);
                                    qd2Var2.u0 = true;
                                    cd2Var3.presentFragment(qd2Var2);
                                    break;
                                case 19:
                                    long j5 = cd2Var3.A0;
                                    le2 le2Var = new le2(null);
                                    le2Var.w = new ArrayList();
                                    le2Var.S = false;
                                    le2Var.T = false;
                                    le2Var.I = j5;
                                    TLRPC.Chat O02 = le2Var.getMessagesController().O0(Long.valueOf(j5));
                                    le2Var.f = O02;
                                    le2Var.s = yg2.T(O02) && !le2Var.f.megagroup;
                                    le2Var.h = cd2Var3.C0;
                                    cd2Var3.presentFragment(le2Var);
                                    break;
                                case 20:
                                    g09 g09Var = new g09(cd2Var3.A0);
                                    g09Var.s = new uc2(cd2Var3, b42);
                                    cd2Var3.presentFragment(g09Var);
                                    break;
                                case 21:
                                    cd2Var3.n0();
                                    break;
                                case 22:
                                    ho5 ho5Var = new ho5(-cd2Var3.B0.id);
                                    ho5Var.c = cd2Var3.Q0;
                                    ho5Var.p0 = cd2Var3;
                                    cd2Var3.presentFragment(ho5Var);
                                    break;
                                case 23:
                                    Bundle bundle4 = new Bundle();
                                    bundle4.putLong("chat_id", cd2Var3.A0);
                                    bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(cd2Var3.N0 || cd2Var3.B0.gigagroup) || yg2.Y(cd2Var3.B0)) ? 3 : 0);
                                    hk2 hk2Var3 = new hk2(bundle4);
                                    hk2Var3.J0(cd2Var3.C0);
                                    cd2Var3.presentFragment(hk2Var3);
                                    break;
                                case 24:
                                    jx6 jx6Var = new jx6(cd2Var3.A0, 0, 0L);
                                    TLRPC.ChatFull chatFull7 = cd2Var3.C0;
                                    jx6Var.u0(chatFull7, chatFull7.exported_invite);
                                    cd2Var3.presentFragment(jx6Var);
                                    break;
                                default:
                                    if (!yg2.V(cd2Var3.B0)) {
                                        Bundle bundle5 = new Bundle();
                                        bundle5.putLong("chat_id", cd2Var3.A0);
                                        ih2 ih2Var = new ih2(bundle5);
                                        TLRPC.ChatFull chatFull8 = cd2Var3.C0;
                                        ih2Var.b = chatFull8;
                                        if (chatFull8 != null) {
                                            if (ih2Var.a == null) {
                                                ih2Var.a = ih2Var.getMessagesController().O0(Long.valueOf(ih2Var.c));
                                            }
                                            ih2Var.d = new ArrayList();
                                            e2c e2cVar = chatFull8.available_reactions;
                                            if (e2cVar instanceof f2c) {
                                                ih2Var.w = (byte) 0;
                                            } else if (e2cVar instanceof g2c) {
                                                ih2Var.w = (byte) 2;
                                            } else if (e2cVar instanceof h2c) {
                                                h2c h2cVar = (h2c) e2cVar;
                                                while (r9 < h2cVar.reactions.size()) {
                                                    if (h2cVar.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                        ih2Var.d.add(((TLRPC.TL_reactionEmoji) h2cVar.reactions.get(r9)).emoticon);
                                                    }
                                                    r9++;
                                                }
                                                ih2Var.w = (byte) 1;
                                            }
                                        }
                                        cd2Var3.presentFragment(ih2Var);
                                        break;
                                    } else {
                                        cd2Var3.presentFragment(new nc2(cd2Var3.A0, cd2Var3.C0));
                                        break;
                                    }
                            }
                        }
                    });
                    if (!yg2.V(cd2Var.B0)) {
                        hod hodVar23 = new hod(context2);
                        cd2Var.Z = hodVar23;
                        qsd.Q(hodVar23, ord.L0(false), msdVar, qsd.M(i11));
                        final byte b18 = 4;
                        cd2Var.Z.setOnClickListener(new View.OnClickListener(cd2Var) { // from class: oc2
                            public final /* synthetic */ cd2 b;

                            {
                                this.b = cd2Var;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                byte b32 = b18;
                                oz5 oz5Var = null;
                                byte b42 = 4;
                                cd2 cd2Var3 = this.b;
                                switch (b32) {
                                    case 0:
                                        Bundle i92 = de9.i(9, "chatMode");
                                        i92.putLong("chat_id", cd2Var3.A0);
                                        i92.putLong("welcome_messages_chat_id", cd2Var3.A0);
                                        cd2Var3.presentFragment(new rx1(i92));
                                        break;
                                    case 1:
                                        yc2 yc2Var = cd2Var3.V0;
                                        long j32 = cd2Var3.G0;
                                        if (!cd2Var3.s.g()) {
                                            TLRPC.User b22 = j32 == 0 ? null : cd2Var3.getMessagesController().b2(Long.valueOf(j32));
                                            if (b22 == null) {
                                                TLRPC.Chat O0 = cd2Var3.getMessagesController().O0(Long.valueOf(cd2Var3.A0));
                                                TLRPC.ChatPhoto chatPhoto = O0.photo;
                                                if (chatPhoto != null && chatPhoto.photo_big != null) {
                                                    PhotoViewer.s0().U1(null, cd2Var3, null);
                                                    TLRPC.ChatPhoto chatPhoto2 = O0.photo;
                                                    int i102 = chatPhoto2.dc_id;
                                                    if (i102 != 0) {
                                                        chatPhoto2.photo_big.dc_id = i102;
                                                    }
                                                    TLRPC.ChatFull chatFull42 = cd2Var3.C0;
                                                    if (chatFull42 != null) {
                                                        TLRPC.Photo photo = chatFull42.chat_photo;
                                                        if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                            oz5Var = oz5.j(cd2Var3.C0.chat_photo.video_sizes.get(0), cd2Var3.C0.chat_photo);
                                                        }
                                                    }
                                                    PhotoViewer.s0().n1(null, O0.photo.photo_big, null, oz5Var, null, null, null, 0, yc2Var, null, 0L, 0L, 0L, true, null, null);
                                                    break;
                                                }
                                            } else {
                                                TLRPC.UserProfilePhoto userProfilePhoto = b22.photo;
                                                if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                    PhotoViewer.s0().U1(null, cd2Var3, null);
                                                    TLRPC.UserProfilePhoto userProfilePhoto2 = b22.photo;
                                                    int i112 = userProfilePhoto2.dc_id;
                                                    if (i112 != 0) {
                                                        userProfilePhoto2.photo_big.dc_id = i112;
                                                    }
                                                    PhotoViewer.s0().n1(null, b22.photo.photo_big, null, null, null, null, null, 0, yc2Var, null, 0L, 0L, 0L, true, null, null);
                                                    break;
                                                }
                                            }
                                        }
                                        break;
                                    case 2:
                                        Bundle bundle = new Bundle();
                                        bundle.putLong("chat_id", cd2Var3.A0);
                                        bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                        hk2 hk2Var = new hk2(bundle);
                                        hk2Var.J0(cd2Var3.C0);
                                        cd2Var3.presentFragment(hk2Var);
                                        break;
                                    case 3:
                                        Bundle bundle2 = new Bundle();
                                        bundle2.putLong("chat_id", cd2Var3.A0);
                                        bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                        hk2 hk2Var2 = new hk2(bundle2);
                                        hk2Var2.J0(cd2Var3.C0);
                                        cd2Var3.presentFragment(hk2Var2);
                                        break;
                                    case 4:
                                        cd2Var3.presentFragment(new hx0(cd2Var3.A0));
                                        break;
                                    case 5:
                                        cd2Var3.presentFragment(new lj1(-cd2Var3.A0));
                                        break;
                                    case 6:
                                        cd2Var3.presentFragment(new ui1(cd2Var3.B0));
                                        break;
                                    case 7:
                                        cd2Var3.presentFragment(elb.m0(cd2Var3.B0, false));
                                        break;
                                    case 8:
                                        Bundle bundle3 = new Bundle();
                                        bundle3.putLong("bot_id", cd2Var3.G0);
                                        cd2Var3.presentFragment(new uh1(bundle3));
                                        break;
                                    case 9:
                                        cd2Var3.presentFragment(new fc(cd2Var3.G0));
                                        break;
                                    case 10:
                                        g31.u(view.getContext(), "https://t.me/BotFather?start=" + cd2.m0(cd2Var3.H0) + "-intro");
                                        break;
                                    case 11:
                                        g31.u(view.getContext(), "https://t.me/BotFather?start=" + cd2.m0(cd2Var3.H0) + "-commands");
                                        break;
                                    case 12:
                                        cd2Var3.v0();
                                        break;
                                    case 13:
                                        g31.u(view.getContext(), "https://t.me/BotFather?start=" + cd2.m0(cd2Var3.H0));
                                        break;
                                    case 14:
                                        cd2Var3.q0();
                                        break;
                                    case 15:
                                        cd2 cd2Var4 = this.b;
                                        dl.r(cd2Var4, false, cd2Var4.B0, null, false, true, true, false, new uc2(cd2Var4, (byte) 5));
                                        break;
                                    case 16:
                                        if (an.L1(cd2Var3)) {
                                            xp6 xp6Var = new xp6(4);
                                            xp6Var.p0 = -cd2Var3.A0;
                                            TLRPC.ChatFull chatFull5 = cd2Var3.C0;
                                            if (chatFull5 != null) {
                                                a2c a2cVar = chatFull5.location;
                                                if (a2cVar instanceof b2c) {
                                                    xp6Var.L0 = (b2c) a2cVar;
                                                }
                                            }
                                            xp6Var.P0 = new uc2(cd2Var3, (byte) 7);
                                            cd2Var3.presentFragment(xp6Var);
                                            break;
                                        }
                                        break;
                                    case 17:
                                        long j42 = cd2Var3.A0;
                                        hod hodVar72 = cd2Var3.L;
                                        qd2 qd2Var = new qd2(j42, hodVar72 != null && hodVar72.getVisibility() == 0);
                                        TLRPC.ChatFull chatFull6 = cd2Var3.C0;
                                        qd2Var.c0 = chatFull6;
                                        if (chatFull6 != null) {
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                            if (tL_chatInviteExported != null) {
                                                qd2Var.p0 = tL_chatInviteExported;
                                            } else {
                                                qd2Var.l0(false);
                                            }
                                        }
                                        cd2Var3.presentFragment(qd2Var);
                                        break;
                                    case 18:
                                        qd2 qd2Var2 = new qd2(cd2Var3.A0, false);
                                        qd2Var2.u0 = true;
                                        cd2Var3.presentFragment(qd2Var2);
                                        break;
                                    case 19:
                                        long j5 = cd2Var3.A0;
                                        le2 le2Var = new le2(null);
                                        le2Var.w = new ArrayList();
                                        le2Var.S = false;
                                        le2Var.T = false;
                                        le2Var.I = j5;
                                        TLRPC.Chat O02 = le2Var.getMessagesController().O0(Long.valueOf(j5));
                                        le2Var.f = O02;
                                        le2Var.s = yg2.T(O02) && !le2Var.f.megagroup;
                                        le2Var.h = cd2Var3.C0;
                                        cd2Var3.presentFragment(le2Var);
                                        break;
                                    case 20:
                                        g09 g09Var = new g09(cd2Var3.A0);
                                        g09Var.s = new uc2(cd2Var3, b42);
                                        cd2Var3.presentFragment(g09Var);
                                        break;
                                    case 21:
                                        cd2Var3.n0();
                                        break;
                                    case 22:
                                        ho5 ho5Var = new ho5(-cd2Var3.B0.id);
                                        ho5Var.c = cd2Var3.Q0;
                                        ho5Var.p0 = cd2Var3;
                                        cd2Var3.presentFragment(ho5Var);
                                        break;
                                    case 23:
                                        Bundle bundle4 = new Bundle();
                                        bundle4.putLong("chat_id", cd2Var3.A0);
                                        bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(cd2Var3.N0 || cd2Var3.B0.gigagroup) || yg2.Y(cd2Var3.B0)) ? 3 : 0);
                                        hk2 hk2Var3 = new hk2(bundle4);
                                        hk2Var3.J0(cd2Var3.C0);
                                        cd2Var3.presentFragment(hk2Var3);
                                        break;
                                    case 24:
                                        jx6 jx6Var = new jx6(cd2Var3.A0, 0, 0L);
                                        TLRPC.ChatFull chatFull7 = cd2Var3.C0;
                                        jx6Var.u0(chatFull7, chatFull7.exported_invite);
                                        cd2Var3.presentFragment(jx6Var);
                                        break;
                                    default:
                                        if (!yg2.V(cd2Var3.B0)) {
                                            Bundle bundle5 = new Bundle();
                                            bundle5.putLong("chat_id", cd2Var3.A0);
                                            ih2 ih2Var = new ih2(bundle5);
                                            TLRPC.ChatFull chatFull8 = cd2Var3.C0;
                                            ih2Var.b = chatFull8;
                                            if (chatFull8 != null) {
                                                if (ih2Var.a == null) {
                                                    ih2Var.a = ih2Var.getMessagesController().O0(Long.valueOf(ih2Var.c));
                                                }
                                                ih2Var.d = new ArrayList();
                                                e2c e2cVar = chatFull8.available_reactions;
                                                if (e2cVar instanceof f2c) {
                                                    ih2Var.w = (byte) 0;
                                                } else if (e2cVar instanceof g2c) {
                                                    ih2Var.w = (byte) 2;
                                                } else if (e2cVar instanceof h2c) {
                                                    h2c h2cVar = (h2c) e2cVar;
                                                    while (r9 < h2cVar.reactions.size()) {
                                                        if (h2cVar.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                            ih2Var.d.add(((TLRPC.TL_reactionEmoji) h2cVar.reactions.get(r9)).emoticon);
                                                        }
                                                        r9++;
                                                    }
                                                    ih2Var.w = (byte) 1;
                                                }
                                            }
                                            cd2Var3.presentFragment(ih2Var);
                                            break;
                                        } else {
                                            cd2Var3.presentFragment(new nc2(cd2Var3.A0, cd2Var3.C0));
                                            break;
                                        }
                                }
                            }
                        });
                    }
                    hod hodVar24 = new hod(context2);
                    cd2Var.e0 = hodVar24;
                    hodVar24.o(R.drawable.menu_feature_premium, j0(qo6.L0(2131752408)), false);
                    qsd.Q(cd2Var.e0, ord.L0(false), msdVar, qsd.M(i11));
                    final byte b19 = 5;
                    cd2Var.e0.setOnClickListener(new View.OnClickListener(cd2Var) { // from class: oc2
                        public final /* synthetic */ cd2 b;

                        {
                            this.b = cd2Var;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b32 = b19;
                            oz5 oz5Var = null;
                            byte b42 = 4;
                            cd2 cd2Var3 = this.b;
                            switch (b32) {
                                case 0:
                                    Bundle i92 = de9.i(9, "chatMode");
                                    i92.putLong("chat_id", cd2Var3.A0);
                                    i92.putLong("welcome_messages_chat_id", cd2Var3.A0);
                                    cd2Var3.presentFragment(new rx1(i92));
                                    break;
                                case 1:
                                    yc2 yc2Var = cd2Var3.V0;
                                    long j32 = cd2Var3.G0;
                                    if (!cd2Var3.s.g()) {
                                        TLRPC.User b22 = j32 == 0 ? null : cd2Var3.getMessagesController().b2(Long.valueOf(j32));
                                        if (b22 == null) {
                                            TLRPC.Chat O0 = cd2Var3.getMessagesController().O0(Long.valueOf(cd2Var3.A0));
                                            TLRPC.ChatPhoto chatPhoto = O0.photo;
                                            if (chatPhoto != null && chatPhoto.photo_big != null) {
                                                PhotoViewer.s0().U1(null, cd2Var3, null);
                                                TLRPC.ChatPhoto chatPhoto2 = O0.photo;
                                                int i102 = chatPhoto2.dc_id;
                                                if (i102 != 0) {
                                                    chatPhoto2.photo_big.dc_id = i102;
                                                }
                                                TLRPC.ChatFull chatFull42 = cd2Var3.C0;
                                                if (chatFull42 != null) {
                                                    TLRPC.Photo photo = chatFull42.chat_photo;
                                                    if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                        oz5Var = oz5.j(cd2Var3.C0.chat_photo.video_sizes.get(0), cd2Var3.C0.chat_photo);
                                                    }
                                                }
                                                PhotoViewer.s0().n1(null, O0.photo.photo_big, null, oz5Var, null, null, null, 0, yc2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        } else {
                                            TLRPC.UserProfilePhoto userProfilePhoto = b22.photo;
                                            if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                PhotoViewer.s0().U1(null, cd2Var3, null);
                                                TLRPC.UserProfilePhoto userProfilePhoto2 = b22.photo;
                                                int i112 = userProfilePhoto2.dc_id;
                                                if (i112 != 0) {
                                                    userProfilePhoto2.photo_big.dc_id = i112;
                                                }
                                                PhotoViewer.s0().n1(null, b22.photo.photo_big, null, null, null, null, null, 0, yc2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        }
                                    }
                                    break;
                                case 2:
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("chat_id", cd2Var3.A0);
                                    bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                    hk2 hk2Var = new hk2(bundle);
                                    hk2Var.J0(cd2Var3.C0);
                                    cd2Var3.presentFragment(hk2Var);
                                    break;
                                case 3:
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putLong("chat_id", cd2Var3.A0);
                                    bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                    hk2 hk2Var2 = new hk2(bundle2);
                                    hk2Var2.J0(cd2Var3.C0);
                                    cd2Var3.presentFragment(hk2Var2);
                                    break;
                                case 4:
                                    cd2Var3.presentFragment(new hx0(cd2Var3.A0));
                                    break;
                                case 5:
                                    cd2Var3.presentFragment(new lj1(-cd2Var3.A0));
                                    break;
                                case 6:
                                    cd2Var3.presentFragment(new ui1(cd2Var3.B0));
                                    break;
                                case 7:
                                    cd2Var3.presentFragment(elb.m0(cd2Var3.B0, false));
                                    break;
                                case 8:
                                    Bundle bundle3 = new Bundle();
                                    bundle3.putLong("bot_id", cd2Var3.G0);
                                    cd2Var3.presentFragment(new uh1(bundle3));
                                    break;
                                case 9:
                                    cd2Var3.presentFragment(new fc(cd2Var3.G0));
                                    break;
                                case 10:
                                    g31.u(view.getContext(), "https://t.me/BotFather?start=" + cd2.m0(cd2Var3.H0) + "-intro");
                                    break;
                                case 11:
                                    g31.u(view.getContext(), "https://t.me/BotFather?start=" + cd2.m0(cd2Var3.H0) + "-commands");
                                    break;
                                case 12:
                                    cd2Var3.v0();
                                    break;
                                case 13:
                                    g31.u(view.getContext(), "https://t.me/BotFather?start=" + cd2.m0(cd2Var3.H0));
                                    break;
                                case 14:
                                    cd2Var3.q0();
                                    break;
                                case 15:
                                    cd2 cd2Var4 = this.b;
                                    dl.r(cd2Var4, false, cd2Var4.B0, null, false, true, true, false, new uc2(cd2Var4, (byte) 5));
                                    break;
                                case 16:
                                    if (an.L1(cd2Var3)) {
                                        xp6 xp6Var = new xp6(4);
                                        xp6Var.p0 = -cd2Var3.A0;
                                        TLRPC.ChatFull chatFull5 = cd2Var3.C0;
                                        if (chatFull5 != null) {
                                            a2c a2cVar = chatFull5.location;
                                            if (a2cVar instanceof b2c) {
                                                xp6Var.L0 = (b2c) a2cVar;
                                            }
                                        }
                                        xp6Var.P0 = new uc2(cd2Var3, (byte) 7);
                                        cd2Var3.presentFragment(xp6Var);
                                        break;
                                    }
                                    break;
                                case 17:
                                    long j42 = cd2Var3.A0;
                                    hod hodVar72 = cd2Var3.L;
                                    qd2 qd2Var = new qd2(j42, hodVar72 != null && hodVar72.getVisibility() == 0);
                                    TLRPC.ChatFull chatFull6 = cd2Var3.C0;
                                    qd2Var.c0 = chatFull6;
                                    if (chatFull6 != null) {
                                        TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                        if (tL_chatInviteExported != null) {
                                            qd2Var.p0 = tL_chatInviteExported;
                                        } else {
                                            qd2Var.l0(false);
                                        }
                                    }
                                    cd2Var3.presentFragment(qd2Var);
                                    break;
                                case 18:
                                    qd2 qd2Var2 = new qd2(cd2Var3.A0, false);
                                    qd2Var2.u0 = true;
                                    cd2Var3.presentFragment(qd2Var2);
                                    break;
                                case 19:
                                    long j5 = cd2Var3.A0;
                                    le2 le2Var = new le2(null);
                                    le2Var.w = new ArrayList();
                                    le2Var.S = false;
                                    le2Var.T = false;
                                    le2Var.I = j5;
                                    TLRPC.Chat O02 = le2Var.getMessagesController().O0(Long.valueOf(j5));
                                    le2Var.f = O02;
                                    le2Var.s = yg2.T(O02) && !le2Var.f.megagroup;
                                    le2Var.h = cd2Var3.C0;
                                    cd2Var3.presentFragment(le2Var);
                                    break;
                                case 20:
                                    g09 g09Var = new g09(cd2Var3.A0);
                                    g09Var.s = new uc2(cd2Var3, b42);
                                    cd2Var3.presentFragment(g09Var);
                                    break;
                                case 21:
                                    cd2Var3.n0();
                                    break;
                                case 22:
                                    ho5 ho5Var = new ho5(-cd2Var3.B0.id);
                                    ho5Var.c = cd2Var3.Q0;
                                    ho5Var.p0 = cd2Var3;
                                    cd2Var3.presentFragment(ho5Var);
                                    break;
                                case 23:
                                    Bundle bundle4 = new Bundle();
                                    bundle4.putLong("chat_id", cd2Var3.A0);
                                    bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(cd2Var3.N0 || cd2Var3.B0.gigagroup) || yg2.Y(cd2Var3.B0)) ? 3 : 0);
                                    hk2 hk2Var3 = new hk2(bundle4);
                                    hk2Var3.J0(cd2Var3.C0);
                                    cd2Var3.presentFragment(hk2Var3);
                                    break;
                                case 24:
                                    jx6 jx6Var = new jx6(cd2Var3.A0, 0, 0L);
                                    TLRPC.ChatFull chatFull7 = cd2Var3.C0;
                                    jx6Var.u0(chatFull7, chatFull7.exported_invite);
                                    cd2Var3.presentFragment(jx6Var);
                                    break;
                                default:
                                    if (!yg2.V(cd2Var3.B0)) {
                                        Bundle bundle5 = new Bundle();
                                        bundle5.putLong("chat_id", cd2Var3.A0);
                                        ih2 ih2Var = new ih2(bundle5);
                                        TLRPC.ChatFull chatFull8 = cd2Var3.C0;
                                        ih2Var.b = chatFull8;
                                        if (chatFull8 != null) {
                                            if (ih2Var.a == null) {
                                                ih2Var.a = ih2Var.getMessagesController().O0(Long.valueOf(ih2Var.c));
                                            }
                                            ih2Var.d = new ArrayList();
                                            e2c e2cVar = chatFull8.available_reactions;
                                            if (e2cVar instanceof f2c) {
                                                ih2Var.w = (byte) 0;
                                            } else if (e2cVar instanceof g2c) {
                                                ih2Var.w = (byte) 2;
                                            } else if (e2cVar instanceof h2c) {
                                                h2c h2cVar = (h2c) e2cVar;
                                                while (r9 < h2cVar.reactions.size()) {
                                                    if (h2cVar.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                        ih2Var.d.add(((TLRPC.TL_reactionEmoji) h2cVar.reactions.get(r9)).emoticon);
                                                    }
                                                    r9++;
                                                }
                                                ih2Var.w = (byte) 1;
                                            }
                                        }
                                        cd2Var3.presentFragment(ih2Var);
                                        break;
                                    } else {
                                        cd2Var3.presentFragment(new nc2(cd2Var3.A0, cd2Var3.C0));
                                        break;
                                    }
                            }
                        }
                    });
                    cd2Var.e0.setVisibility(8);
                    if (!yg2.T(cd2Var.B0) || cd2Var.B0.gigagroup) {
                        hod hodVar25 = new hod(context2);
                        cd2Var.d0 = hodVar25;
                        hodVar25.o(R.drawable.msg_log, qo6.L0(2131751002), false);
                        qsd.Q(cd2Var.d0, ord.L0(false), msdVar, qsd.M(i11));
                        final byte b20 = 6;
                        cd2Var.d0.setOnClickListener(new View.OnClickListener(cd2Var) { // from class: oc2
                            public final /* synthetic */ cd2 b;

                            {
                                this.b = cd2Var;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                byte b32 = b20;
                                oz5 oz5Var = null;
                                byte b42 = 4;
                                cd2 cd2Var3 = this.b;
                                switch (b32) {
                                    case 0:
                                        Bundle i92 = de9.i(9, "chatMode");
                                        i92.putLong("chat_id", cd2Var3.A0);
                                        i92.putLong("welcome_messages_chat_id", cd2Var3.A0);
                                        cd2Var3.presentFragment(new rx1(i92));
                                        break;
                                    case 1:
                                        yc2 yc2Var = cd2Var3.V0;
                                        long j32 = cd2Var3.G0;
                                        if (!cd2Var3.s.g()) {
                                            TLRPC.User b22 = j32 == 0 ? null : cd2Var3.getMessagesController().b2(Long.valueOf(j32));
                                            if (b22 == null) {
                                                TLRPC.Chat O0 = cd2Var3.getMessagesController().O0(Long.valueOf(cd2Var3.A0));
                                                TLRPC.ChatPhoto chatPhoto = O0.photo;
                                                if (chatPhoto != null && chatPhoto.photo_big != null) {
                                                    PhotoViewer.s0().U1(null, cd2Var3, null);
                                                    TLRPC.ChatPhoto chatPhoto2 = O0.photo;
                                                    int i102 = chatPhoto2.dc_id;
                                                    if (i102 != 0) {
                                                        chatPhoto2.photo_big.dc_id = i102;
                                                    }
                                                    TLRPC.ChatFull chatFull42 = cd2Var3.C0;
                                                    if (chatFull42 != null) {
                                                        TLRPC.Photo photo = chatFull42.chat_photo;
                                                        if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                            oz5Var = oz5.j(cd2Var3.C0.chat_photo.video_sizes.get(0), cd2Var3.C0.chat_photo);
                                                        }
                                                    }
                                                    PhotoViewer.s0().n1(null, O0.photo.photo_big, null, oz5Var, null, null, null, 0, yc2Var, null, 0L, 0L, 0L, true, null, null);
                                                    break;
                                                }
                                            } else {
                                                TLRPC.UserProfilePhoto userProfilePhoto = b22.photo;
                                                if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                    PhotoViewer.s0().U1(null, cd2Var3, null);
                                                    TLRPC.UserProfilePhoto userProfilePhoto2 = b22.photo;
                                                    int i112 = userProfilePhoto2.dc_id;
                                                    if (i112 != 0) {
                                                        userProfilePhoto2.photo_big.dc_id = i112;
                                                    }
                                                    PhotoViewer.s0().n1(null, b22.photo.photo_big, null, null, null, null, null, 0, yc2Var, null, 0L, 0L, 0L, true, null, null);
                                                    break;
                                                }
                                            }
                                        }
                                        break;
                                    case 2:
                                        Bundle bundle = new Bundle();
                                        bundle.putLong("chat_id", cd2Var3.A0);
                                        bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                        hk2 hk2Var = new hk2(bundle);
                                        hk2Var.J0(cd2Var3.C0);
                                        cd2Var3.presentFragment(hk2Var);
                                        break;
                                    case 3:
                                        Bundle bundle2 = new Bundle();
                                        bundle2.putLong("chat_id", cd2Var3.A0);
                                        bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                        hk2 hk2Var2 = new hk2(bundle2);
                                        hk2Var2.J0(cd2Var3.C0);
                                        cd2Var3.presentFragment(hk2Var2);
                                        break;
                                    case 4:
                                        cd2Var3.presentFragment(new hx0(cd2Var3.A0));
                                        break;
                                    case 5:
                                        cd2Var3.presentFragment(new lj1(-cd2Var3.A0));
                                        break;
                                    case 6:
                                        cd2Var3.presentFragment(new ui1(cd2Var3.B0));
                                        break;
                                    case 7:
                                        cd2Var3.presentFragment(elb.m0(cd2Var3.B0, false));
                                        break;
                                    case 8:
                                        Bundle bundle3 = new Bundle();
                                        bundle3.putLong("bot_id", cd2Var3.G0);
                                        cd2Var3.presentFragment(new uh1(bundle3));
                                        break;
                                    case 9:
                                        cd2Var3.presentFragment(new fc(cd2Var3.G0));
                                        break;
                                    case 10:
                                        g31.u(view.getContext(), "https://t.me/BotFather?start=" + cd2.m0(cd2Var3.H0) + "-intro");
                                        break;
                                    case 11:
                                        g31.u(view.getContext(), "https://t.me/BotFather?start=" + cd2.m0(cd2Var3.H0) + "-commands");
                                        break;
                                    case 12:
                                        cd2Var3.v0();
                                        break;
                                    case 13:
                                        g31.u(view.getContext(), "https://t.me/BotFather?start=" + cd2.m0(cd2Var3.H0));
                                        break;
                                    case 14:
                                        cd2Var3.q0();
                                        break;
                                    case 15:
                                        cd2 cd2Var4 = this.b;
                                        dl.r(cd2Var4, false, cd2Var4.B0, null, false, true, true, false, new uc2(cd2Var4, (byte) 5));
                                        break;
                                    case 16:
                                        if (an.L1(cd2Var3)) {
                                            xp6 xp6Var = new xp6(4);
                                            xp6Var.p0 = -cd2Var3.A0;
                                            TLRPC.ChatFull chatFull5 = cd2Var3.C0;
                                            if (chatFull5 != null) {
                                                a2c a2cVar = chatFull5.location;
                                                if (a2cVar instanceof b2c) {
                                                    xp6Var.L0 = (b2c) a2cVar;
                                                }
                                            }
                                            xp6Var.P0 = new uc2(cd2Var3, (byte) 7);
                                            cd2Var3.presentFragment(xp6Var);
                                            break;
                                        }
                                        break;
                                    case 17:
                                        long j42 = cd2Var3.A0;
                                        hod hodVar72 = cd2Var3.L;
                                        qd2 qd2Var = new qd2(j42, hodVar72 != null && hodVar72.getVisibility() == 0);
                                        TLRPC.ChatFull chatFull6 = cd2Var3.C0;
                                        qd2Var.c0 = chatFull6;
                                        if (chatFull6 != null) {
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                            if (tL_chatInviteExported != null) {
                                                qd2Var.p0 = tL_chatInviteExported;
                                            } else {
                                                qd2Var.l0(false);
                                            }
                                        }
                                        cd2Var3.presentFragment(qd2Var);
                                        break;
                                    case 18:
                                        qd2 qd2Var2 = new qd2(cd2Var3.A0, false);
                                        qd2Var2.u0 = true;
                                        cd2Var3.presentFragment(qd2Var2);
                                        break;
                                    case 19:
                                        long j5 = cd2Var3.A0;
                                        le2 le2Var = new le2(null);
                                        le2Var.w = new ArrayList();
                                        le2Var.S = false;
                                        le2Var.T = false;
                                        le2Var.I = j5;
                                        TLRPC.Chat O02 = le2Var.getMessagesController().O0(Long.valueOf(j5));
                                        le2Var.f = O02;
                                        le2Var.s = yg2.T(O02) && !le2Var.f.megagroup;
                                        le2Var.h = cd2Var3.C0;
                                        cd2Var3.presentFragment(le2Var);
                                        break;
                                    case 20:
                                        g09 g09Var = new g09(cd2Var3.A0);
                                        g09Var.s = new uc2(cd2Var3, b42);
                                        cd2Var3.presentFragment(g09Var);
                                        break;
                                    case 21:
                                        cd2Var3.n0();
                                        break;
                                    case 22:
                                        ho5 ho5Var = new ho5(-cd2Var3.B0.id);
                                        ho5Var.c = cd2Var3.Q0;
                                        ho5Var.p0 = cd2Var3;
                                        cd2Var3.presentFragment(ho5Var);
                                        break;
                                    case 23:
                                        Bundle bundle4 = new Bundle();
                                        bundle4.putLong("chat_id", cd2Var3.A0);
                                        bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(cd2Var3.N0 || cd2Var3.B0.gigagroup) || yg2.Y(cd2Var3.B0)) ? 3 : 0);
                                        hk2 hk2Var3 = new hk2(bundle4);
                                        hk2Var3.J0(cd2Var3.C0);
                                        cd2Var3.presentFragment(hk2Var3);
                                        break;
                                    case 24:
                                        jx6 jx6Var = new jx6(cd2Var3.A0, 0, 0L);
                                        TLRPC.ChatFull chatFull7 = cd2Var3.C0;
                                        jx6Var.u0(chatFull7, chatFull7.exported_invite);
                                        cd2Var3.presentFragment(jx6Var);
                                        break;
                                    default:
                                        if (!yg2.V(cd2Var3.B0)) {
                                            Bundle bundle5 = new Bundle();
                                            bundle5.putLong("chat_id", cd2Var3.A0);
                                            ih2 ih2Var = new ih2(bundle5);
                                            TLRPC.ChatFull chatFull8 = cd2Var3.C0;
                                            ih2Var.b = chatFull8;
                                            if (chatFull8 != null) {
                                                if (ih2Var.a == null) {
                                                    ih2Var.a = ih2Var.getMessagesController().O0(Long.valueOf(ih2Var.c));
                                                }
                                                ih2Var.d = new ArrayList();
                                                e2c e2cVar = chatFull8.available_reactions;
                                                if (e2cVar instanceof f2c) {
                                                    ih2Var.w = (byte) 0;
                                                } else if (e2cVar instanceof g2c) {
                                                    ih2Var.w = (byte) 2;
                                                } else if (e2cVar instanceof h2c) {
                                                    h2c h2cVar = (h2c) e2cVar;
                                                    while (r9 < h2cVar.reactions.size()) {
                                                        if (h2cVar.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                            ih2Var.d.add(((TLRPC.TL_reactionEmoji) h2cVar.reactions.get(r9)).emoticon);
                                                        }
                                                        r9++;
                                                    }
                                                    ih2Var.w = (byte) 1;
                                                }
                                            }
                                            cd2Var3.presentFragment(ih2Var);
                                            break;
                                        } else {
                                            cd2Var3.presentFragment(new nc2(cd2Var3.A0, cd2Var3.C0));
                                            break;
                                        }
                                }
                            }
                        });
                    }
                    if (yg2.R(cd2Var.B0)) {
                        hod hodVar26 = new hod(context2);
                        cd2Var.f0 = hodVar26;
                        hodVar26.o(R.drawable.msg_stats, qo6.L0(2131744344), true);
                        qsd.Q(cd2Var.f0, ord.L0(false), msdVar, qsd.M(i11));
                        final byte b21 = 7;
                        cd2Var.f0.setOnClickListener(new View.OnClickListener(cd2Var) { // from class: oc2
                            public final /* synthetic */ cd2 b;

                            {
                                this.b = cd2Var;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                byte b32 = b21;
                                oz5 oz5Var = null;
                                byte b42 = 4;
                                cd2 cd2Var3 = this.b;
                                switch (b32) {
                                    case 0:
                                        Bundle i92 = de9.i(9, "chatMode");
                                        i92.putLong("chat_id", cd2Var3.A0);
                                        i92.putLong("welcome_messages_chat_id", cd2Var3.A0);
                                        cd2Var3.presentFragment(new rx1(i92));
                                        break;
                                    case 1:
                                        yc2 yc2Var = cd2Var3.V0;
                                        long j32 = cd2Var3.G0;
                                        if (!cd2Var3.s.g()) {
                                            TLRPC.User b22 = j32 == 0 ? null : cd2Var3.getMessagesController().b2(Long.valueOf(j32));
                                            if (b22 == null) {
                                                TLRPC.Chat O0 = cd2Var3.getMessagesController().O0(Long.valueOf(cd2Var3.A0));
                                                TLRPC.ChatPhoto chatPhoto = O0.photo;
                                                if (chatPhoto != null && chatPhoto.photo_big != null) {
                                                    PhotoViewer.s0().U1(null, cd2Var3, null);
                                                    TLRPC.ChatPhoto chatPhoto2 = O0.photo;
                                                    int i102 = chatPhoto2.dc_id;
                                                    if (i102 != 0) {
                                                        chatPhoto2.photo_big.dc_id = i102;
                                                    }
                                                    TLRPC.ChatFull chatFull42 = cd2Var3.C0;
                                                    if (chatFull42 != null) {
                                                        TLRPC.Photo photo = chatFull42.chat_photo;
                                                        if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                            oz5Var = oz5.j(cd2Var3.C0.chat_photo.video_sizes.get(0), cd2Var3.C0.chat_photo);
                                                        }
                                                    }
                                                    PhotoViewer.s0().n1(null, O0.photo.photo_big, null, oz5Var, null, null, null, 0, yc2Var, null, 0L, 0L, 0L, true, null, null);
                                                    break;
                                                }
                                            } else {
                                                TLRPC.UserProfilePhoto userProfilePhoto = b22.photo;
                                                if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                    PhotoViewer.s0().U1(null, cd2Var3, null);
                                                    TLRPC.UserProfilePhoto userProfilePhoto2 = b22.photo;
                                                    int i112 = userProfilePhoto2.dc_id;
                                                    if (i112 != 0) {
                                                        userProfilePhoto2.photo_big.dc_id = i112;
                                                    }
                                                    PhotoViewer.s0().n1(null, b22.photo.photo_big, null, null, null, null, null, 0, yc2Var, null, 0L, 0L, 0L, true, null, null);
                                                    break;
                                                }
                                            }
                                        }
                                        break;
                                    case 2:
                                        Bundle bundle = new Bundle();
                                        bundle.putLong("chat_id", cd2Var3.A0);
                                        bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                        hk2 hk2Var = new hk2(bundle);
                                        hk2Var.J0(cd2Var3.C0);
                                        cd2Var3.presentFragment(hk2Var);
                                        break;
                                    case 3:
                                        Bundle bundle2 = new Bundle();
                                        bundle2.putLong("chat_id", cd2Var3.A0);
                                        bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                        hk2 hk2Var2 = new hk2(bundle2);
                                        hk2Var2.J0(cd2Var3.C0);
                                        cd2Var3.presentFragment(hk2Var2);
                                        break;
                                    case 4:
                                        cd2Var3.presentFragment(new hx0(cd2Var3.A0));
                                        break;
                                    case 5:
                                        cd2Var3.presentFragment(new lj1(-cd2Var3.A0));
                                        break;
                                    case 6:
                                        cd2Var3.presentFragment(new ui1(cd2Var3.B0));
                                        break;
                                    case 7:
                                        cd2Var3.presentFragment(elb.m0(cd2Var3.B0, false));
                                        break;
                                    case 8:
                                        Bundle bundle3 = new Bundle();
                                        bundle3.putLong("bot_id", cd2Var3.G0);
                                        cd2Var3.presentFragment(new uh1(bundle3));
                                        break;
                                    case 9:
                                        cd2Var3.presentFragment(new fc(cd2Var3.G0));
                                        break;
                                    case 10:
                                        g31.u(view.getContext(), "https://t.me/BotFather?start=" + cd2.m0(cd2Var3.H0) + "-intro");
                                        break;
                                    case 11:
                                        g31.u(view.getContext(), "https://t.me/BotFather?start=" + cd2.m0(cd2Var3.H0) + "-commands");
                                        break;
                                    case 12:
                                        cd2Var3.v0();
                                        break;
                                    case 13:
                                        g31.u(view.getContext(), "https://t.me/BotFather?start=" + cd2.m0(cd2Var3.H0));
                                        break;
                                    case 14:
                                        cd2Var3.q0();
                                        break;
                                    case 15:
                                        cd2 cd2Var4 = this.b;
                                        dl.r(cd2Var4, false, cd2Var4.B0, null, false, true, true, false, new uc2(cd2Var4, (byte) 5));
                                        break;
                                    case 16:
                                        if (an.L1(cd2Var3)) {
                                            xp6 xp6Var = new xp6(4);
                                            xp6Var.p0 = -cd2Var3.A0;
                                            TLRPC.ChatFull chatFull5 = cd2Var3.C0;
                                            if (chatFull5 != null) {
                                                a2c a2cVar = chatFull5.location;
                                                if (a2cVar instanceof b2c) {
                                                    xp6Var.L0 = (b2c) a2cVar;
                                                }
                                            }
                                            xp6Var.P0 = new uc2(cd2Var3, (byte) 7);
                                            cd2Var3.presentFragment(xp6Var);
                                            break;
                                        }
                                        break;
                                    case 17:
                                        long j42 = cd2Var3.A0;
                                        hod hodVar72 = cd2Var3.L;
                                        qd2 qd2Var = new qd2(j42, hodVar72 != null && hodVar72.getVisibility() == 0);
                                        TLRPC.ChatFull chatFull6 = cd2Var3.C0;
                                        qd2Var.c0 = chatFull6;
                                        if (chatFull6 != null) {
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                            if (tL_chatInviteExported != null) {
                                                qd2Var.p0 = tL_chatInviteExported;
                                            } else {
                                                qd2Var.l0(false);
                                            }
                                        }
                                        cd2Var3.presentFragment(qd2Var);
                                        break;
                                    case 18:
                                        qd2 qd2Var2 = new qd2(cd2Var3.A0, false);
                                        qd2Var2.u0 = true;
                                        cd2Var3.presentFragment(qd2Var2);
                                        break;
                                    case 19:
                                        long j5 = cd2Var3.A0;
                                        le2 le2Var = new le2(null);
                                        le2Var.w = new ArrayList();
                                        le2Var.S = false;
                                        le2Var.T = false;
                                        le2Var.I = j5;
                                        TLRPC.Chat O02 = le2Var.getMessagesController().O0(Long.valueOf(j5));
                                        le2Var.f = O02;
                                        le2Var.s = yg2.T(O02) && !le2Var.f.megagroup;
                                        le2Var.h = cd2Var3.C0;
                                        cd2Var3.presentFragment(le2Var);
                                        break;
                                    case 20:
                                        g09 g09Var = new g09(cd2Var3.A0);
                                        g09Var.s = new uc2(cd2Var3, b42);
                                        cd2Var3.presentFragment(g09Var);
                                        break;
                                    case 21:
                                        cd2Var3.n0();
                                        break;
                                    case 22:
                                        ho5 ho5Var = new ho5(-cd2Var3.B0.id);
                                        ho5Var.c = cd2Var3.Q0;
                                        ho5Var.p0 = cd2Var3;
                                        cd2Var3.presentFragment(ho5Var);
                                        break;
                                    case 23:
                                        Bundle bundle4 = new Bundle();
                                        bundle4.putLong("chat_id", cd2Var3.A0);
                                        bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(cd2Var3.N0 || cd2Var3.B0.gigagroup) || yg2.Y(cd2Var3.B0)) ? 3 : 0);
                                        hk2 hk2Var3 = new hk2(bundle4);
                                        hk2Var3.J0(cd2Var3.C0);
                                        cd2Var3.presentFragment(hk2Var3);
                                        break;
                                    case 24:
                                        jx6 jx6Var = new jx6(cd2Var3.A0, 0, 0L);
                                        TLRPC.ChatFull chatFull7 = cd2Var3.C0;
                                        jx6Var.u0(chatFull7, chatFull7.exported_invite);
                                        cd2Var3.presentFragment(jx6Var);
                                        break;
                                    default:
                                        if (!yg2.V(cd2Var3.B0)) {
                                            Bundle bundle5 = new Bundle();
                                            bundle5.putLong("chat_id", cd2Var3.A0);
                                            ih2 ih2Var = new ih2(bundle5);
                                            TLRPC.ChatFull chatFull8 = cd2Var3.C0;
                                            ih2Var.b = chatFull8;
                                            if (chatFull8 != null) {
                                                if (ih2Var.a == null) {
                                                    ih2Var.a = ih2Var.getMessagesController().O0(Long.valueOf(ih2Var.c));
                                                }
                                                ih2Var.d = new ArrayList();
                                                e2c e2cVar = chatFull8.available_reactions;
                                                if (e2cVar instanceof f2c) {
                                                    ih2Var.w = (byte) 0;
                                                } else if (e2cVar instanceof g2c) {
                                                    ih2Var.w = (byte) 2;
                                                } else if (e2cVar instanceof h2c) {
                                                    h2c h2cVar = (h2c) e2cVar;
                                                    while (r9 < h2cVar.reactions.size()) {
                                                        if (h2cVar.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                            ih2Var.d.add(((TLRPC.TL_reactionEmoji) h2cVar.reactions.get(r9)).emoticon);
                                                        }
                                                        r9++;
                                                    }
                                                    ih2Var.w = (byte) 1;
                                                }
                                            }
                                            cd2Var3.presentFragment(ih2Var);
                                            break;
                                        } else {
                                            cd2Var3.presentFragment(new nc2(cd2Var3.A0, cd2Var3.C0));
                                            break;
                                        }
                                }
                            }
                        });
                    }
                    cd2Var.W.addView(cd2Var.T, tzg.o(-1, i2));
                    hodVar = cd2Var.j0;
                    if (hodVar != null) {
                        cd2Var.W.addView(hodVar, tzg.o(-1, i2));
                    }
                    if (!cd2Var.N0 && !cd2Var.B0.gigagroup) {
                        cd2Var.W.addView(cd2Var.c0, tzg.o(-1, i2));
                    }
                    if (!cd2Var.N0) {
                        cd2Var.W.addView(cd2Var.a0, tzg.o(-1, i2));
                    }
                    cd2Var.W.addView(cd2Var.b0, tzg.o(-1, i2));
                    cd2Var.W.addView(cd2Var.Y, tzg.o(-1, i2));
                    hodVar2 = cd2Var.Z;
                    if (hodVar2 != null && (chatFull2 = cd2Var.C0) != null && chatFull2.requests_pending > 0) {
                        cd2Var.W.addView(hodVar2, tzg.o(-1, i2));
                    }
                    if (cd2Var.N0) {
                        cd2Var.W.addView(cd2Var.a0, tzg.o(-1, i2));
                    }
                    if (!cd2Var.N0 || cd2Var.B0.gigagroup) {
                        i6 = -1;
                        cd2Var.W.addView(cd2Var.c0, tzg.o(-1, i2));
                    } else {
                        i6 = -1;
                    }
                    hodVar3 = cd2Var.f0;
                    if (hodVar3 != null) {
                        cd2Var.W.addView(hodVar3, tzg.o(i6, i2));
                    }
                    hodVar4 = cd2Var.d0;
                    if (hodVar4 != null) {
                        cd2Var.W.addView(hodVar4, tzg.o(i6, i2));
                    }
                    hodVar5 = cd2Var.e0;
                    if (hodVar5 != null) {
                        cd2Var.W.addView(hodVar5, tzg.o(i6, i2));
                    }
                    if (cd2Var.e0 != null && cd2Var.getMessagesController().r4.T2.f() && yg2.V(cd2Var.B0)) {
                        cd2Var.e0.setVisibility(0);
                    }
                    hodVar6 = cd2Var.d0;
                    if (hodVar6 != null) {
                        hod hodVar27 = cd2Var.e0;
                        hodVar6.setNeedDivider(hodVar27 != null && hodVar27.getVisibility() == 0);
                    }
                }
            }
            i5 = 0;
            hodVar16.setVisibility(i5);
            final byte b132 = 23;
            cd2Var.c0.setOnClickListener(new View.OnClickListener(cd2Var) { // from class: oc2
                public final /* synthetic */ cd2 b;

                {
                    this.b = cd2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b32 = b132;
                    oz5 oz5Var = null;
                    byte b42 = 4;
                    cd2 cd2Var3 = this.b;
                    switch (b32) {
                        case 0:
                            Bundle i92 = de9.i(9, "chatMode");
                            i92.putLong("chat_id", cd2Var3.A0);
                            i92.putLong("welcome_messages_chat_id", cd2Var3.A0);
                            cd2Var3.presentFragment(new rx1(i92));
                            break;
                        case 1:
                            yc2 yc2Var = cd2Var3.V0;
                            long j32 = cd2Var3.G0;
                            if (!cd2Var3.s.g()) {
                                TLRPC.User b22 = j32 == 0 ? null : cd2Var3.getMessagesController().b2(Long.valueOf(j32));
                                if (b22 == null) {
                                    TLRPC.Chat O0 = cd2Var3.getMessagesController().O0(Long.valueOf(cd2Var3.A0));
                                    TLRPC.ChatPhoto chatPhoto = O0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.s0().U1(null, cd2Var3, null);
                                        TLRPC.ChatPhoto chatPhoto2 = O0.photo;
                                        int i102 = chatPhoto2.dc_id;
                                        if (i102 != 0) {
                                            chatPhoto2.photo_big.dc_id = i102;
                                        }
                                        TLRPC.ChatFull chatFull42 = cd2Var3.C0;
                                        if (chatFull42 != null) {
                                            TLRPC.Photo photo = chatFull42.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                oz5Var = oz5.j(cd2Var3.C0.chat_photo.video_sizes.get(0), cd2Var3.C0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.s0().n1(null, O0.photo.photo_big, null, oz5Var, null, null, null, 0, yc2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = b22.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.s0().U1(null, cd2Var3, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = b22.photo;
                                        int i112 = userProfilePhoto2.dc_id;
                                        if (i112 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i112;
                                        }
                                        PhotoViewer.s0().n1(null, b22.photo.photo_big, null, null, null, null, null, 0, yc2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", cd2Var3.A0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            hk2 hk2Var = new hk2(bundle);
                            hk2Var.J0(cd2Var3.C0);
                            cd2Var3.presentFragment(hk2Var);
                            break;
                        case 3:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", cd2Var3.A0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            hk2 hk2Var2 = new hk2(bundle2);
                            hk2Var2.J0(cd2Var3.C0);
                            cd2Var3.presentFragment(hk2Var2);
                            break;
                        case 4:
                            cd2Var3.presentFragment(new hx0(cd2Var3.A0));
                            break;
                        case 5:
                            cd2Var3.presentFragment(new lj1(-cd2Var3.A0));
                            break;
                        case 6:
                            cd2Var3.presentFragment(new ui1(cd2Var3.B0));
                            break;
                        case 7:
                            cd2Var3.presentFragment(elb.m0(cd2Var3.B0, false));
                            break;
                        case 8:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", cd2Var3.G0);
                            cd2Var3.presentFragment(new uh1(bundle3));
                            break;
                        case 9:
                            cd2Var3.presentFragment(new fc(cd2Var3.G0));
                            break;
                        case 10:
                            g31.u(view.getContext(), "https://t.me/BotFather?start=" + cd2.m0(cd2Var3.H0) + "-intro");
                            break;
                        case 11:
                            g31.u(view.getContext(), "https://t.me/BotFather?start=" + cd2.m0(cd2Var3.H0) + "-commands");
                            break;
                        case 12:
                            cd2Var3.v0();
                            break;
                        case 13:
                            g31.u(view.getContext(), "https://t.me/BotFather?start=" + cd2.m0(cd2Var3.H0));
                            break;
                        case 14:
                            cd2Var3.q0();
                            break;
                        case 15:
                            cd2 cd2Var4 = this.b;
                            dl.r(cd2Var4, false, cd2Var4.B0, null, false, true, true, false, new uc2(cd2Var4, (byte) 5));
                            break;
                        case 16:
                            if (an.L1(cd2Var3)) {
                                xp6 xp6Var = new xp6(4);
                                xp6Var.p0 = -cd2Var3.A0;
                                TLRPC.ChatFull chatFull5 = cd2Var3.C0;
                                if (chatFull5 != null) {
                                    a2c a2cVar = chatFull5.location;
                                    if (a2cVar instanceof b2c) {
                                        xp6Var.L0 = (b2c) a2cVar;
                                    }
                                }
                                xp6Var.P0 = new uc2(cd2Var3, (byte) 7);
                                cd2Var3.presentFragment(xp6Var);
                                break;
                            }
                            break;
                        case 17:
                            long j42 = cd2Var3.A0;
                            hod hodVar72 = cd2Var3.L;
                            qd2 qd2Var = new qd2(j42, hodVar72 != null && hodVar72.getVisibility() == 0);
                            TLRPC.ChatFull chatFull6 = cd2Var3.C0;
                            qd2Var.c0 = chatFull6;
                            if (chatFull6 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    qd2Var.p0 = tL_chatInviteExported;
                                } else {
                                    qd2Var.l0(false);
                                }
                            }
                            cd2Var3.presentFragment(qd2Var);
                            break;
                        case 18:
                            qd2 qd2Var2 = new qd2(cd2Var3.A0, false);
                            qd2Var2.u0 = true;
                            cd2Var3.presentFragment(qd2Var2);
                            break;
                        case 19:
                            long j5 = cd2Var3.A0;
                            le2 le2Var = new le2(null);
                            le2Var.w = new ArrayList();
                            le2Var.S = false;
                            le2Var.T = false;
                            le2Var.I = j5;
                            TLRPC.Chat O02 = le2Var.getMessagesController().O0(Long.valueOf(j5));
                            le2Var.f = O02;
                            le2Var.s = yg2.T(O02) && !le2Var.f.megagroup;
                            le2Var.h = cd2Var3.C0;
                            cd2Var3.presentFragment(le2Var);
                            break;
                        case 20:
                            g09 g09Var = new g09(cd2Var3.A0);
                            g09Var.s = new uc2(cd2Var3, b42);
                            cd2Var3.presentFragment(g09Var);
                            break;
                        case 21:
                            cd2Var3.n0();
                            break;
                        case 22:
                            ho5 ho5Var = new ho5(-cd2Var3.B0.id);
                            ho5Var.c = cd2Var3.Q0;
                            ho5Var.p0 = cd2Var3;
                            cd2Var3.presentFragment(ho5Var);
                            break;
                        case 23:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", cd2Var3.A0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(cd2Var3.N0 || cd2Var3.B0.gigagroup) || yg2.Y(cd2Var3.B0)) ? 3 : 0);
                            hk2 hk2Var3 = new hk2(bundle4);
                            hk2Var3.J0(cd2Var3.C0);
                            cd2Var3.presentFragment(hk2Var3);
                            break;
                        case 24:
                            jx6 jx6Var = new jx6(cd2Var3.A0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = cd2Var3.C0;
                            jx6Var.u0(chatFull7, chatFull7.exported_invite);
                            cd2Var3.presentFragment(jx6Var);
                            break;
                        default:
                            if (!yg2.V(cd2Var3.B0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", cd2Var3.A0);
                                ih2 ih2Var = new ih2(bundle5);
                                TLRPC.ChatFull chatFull8 = cd2Var3.C0;
                                ih2Var.b = chatFull8;
                                if (chatFull8 != null) {
                                    if (ih2Var.a == null) {
                                        ih2Var.a = ih2Var.getMessagesController().O0(Long.valueOf(ih2Var.c));
                                    }
                                    ih2Var.d = new ArrayList();
                                    e2c e2cVar = chatFull8.available_reactions;
                                    if (e2cVar instanceof f2c) {
                                        ih2Var.w = (byte) 0;
                                    } else if (e2cVar instanceof g2c) {
                                        ih2Var.w = (byte) 2;
                                    } else if (e2cVar instanceof h2c) {
                                        h2c h2cVar = (h2c) e2cVar;
                                        while (r9 < h2cVar.reactions.size()) {
                                            if (h2cVar.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                ih2Var.d.add(((TLRPC.TL_reactionEmoji) h2cVar.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        ih2Var.w = (byte) 1;
                                    }
                                }
                                cd2Var3.presentFragment(ih2Var);
                                break;
                            } else {
                                cd2Var3.presentFragment(new nc2(cd2Var3.A0, cd2Var3.C0));
                                break;
                            }
                    }
                }
            });
            hod hodVar172 = new hod(context2);
            cd2Var.a0 = hodVar172;
            qsd.Q(hodVar172, ord.L0(false), msdVar, qsd.M(i11));
            final byte b142 = 24;
            cd2Var.a0.setOnClickListener(new View.OnClickListener(cd2Var) { // from class: oc2
                public final /* synthetic */ cd2 b;

                {
                    this.b = cd2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b32 = b142;
                    oz5 oz5Var = null;
                    byte b42 = 4;
                    cd2 cd2Var3 = this.b;
                    switch (b32) {
                        case 0:
                            Bundle i92 = de9.i(9, "chatMode");
                            i92.putLong("chat_id", cd2Var3.A0);
                            i92.putLong("welcome_messages_chat_id", cd2Var3.A0);
                            cd2Var3.presentFragment(new rx1(i92));
                            break;
                        case 1:
                            yc2 yc2Var = cd2Var3.V0;
                            long j32 = cd2Var3.G0;
                            if (!cd2Var3.s.g()) {
                                TLRPC.User b22 = j32 == 0 ? null : cd2Var3.getMessagesController().b2(Long.valueOf(j32));
                                if (b22 == null) {
                                    TLRPC.Chat O0 = cd2Var3.getMessagesController().O0(Long.valueOf(cd2Var3.A0));
                                    TLRPC.ChatPhoto chatPhoto = O0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.s0().U1(null, cd2Var3, null);
                                        TLRPC.ChatPhoto chatPhoto2 = O0.photo;
                                        int i102 = chatPhoto2.dc_id;
                                        if (i102 != 0) {
                                            chatPhoto2.photo_big.dc_id = i102;
                                        }
                                        TLRPC.ChatFull chatFull42 = cd2Var3.C0;
                                        if (chatFull42 != null) {
                                            TLRPC.Photo photo = chatFull42.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                oz5Var = oz5.j(cd2Var3.C0.chat_photo.video_sizes.get(0), cd2Var3.C0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.s0().n1(null, O0.photo.photo_big, null, oz5Var, null, null, null, 0, yc2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = b22.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.s0().U1(null, cd2Var3, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = b22.photo;
                                        int i112 = userProfilePhoto2.dc_id;
                                        if (i112 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i112;
                                        }
                                        PhotoViewer.s0().n1(null, b22.photo.photo_big, null, null, null, null, null, 0, yc2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", cd2Var3.A0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            hk2 hk2Var = new hk2(bundle);
                            hk2Var.J0(cd2Var3.C0);
                            cd2Var3.presentFragment(hk2Var);
                            break;
                        case 3:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", cd2Var3.A0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            hk2 hk2Var2 = new hk2(bundle2);
                            hk2Var2.J0(cd2Var3.C0);
                            cd2Var3.presentFragment(hk2Var2);
                            break;
                        case 4:
                            cd2Var3.presentFragment(new hx0(cd2Var3.A0));
                            break;
                        case 5:
                            cd2Var3.presentFragment(new lj1(-cd2Var3.A0));
                            break;
                        case 6:
                            cd2Var3.presentFragment(new ui1(cd2Var3.B0));
                            break;
                        case 7:
                            cd2Var3.presentFragment(elb.m0(cd2Var3.B0, false));
                            break;
                        case 8:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", cd2Var3.G0);
                            cd2Var3.presentFragment(new uh1(bundle3));
                            break;
                        case 9:
                            cd2Var3.presentFragment(new fc(cd2Var3.G0));
                            break;
                        case 10:
                            g31.u(view.getContext(), "https://t.me/BotFather?start=" + cd2.m0(cd2Var3.H0) + "-intro");
                            break;
                        case 11:
                            g31.u(view.getContext(), "https://t.me/BotFather?start=" + cd2.m0(cd2Var3.H0) + "-commands");
                            break;
                        case 12:
                            cd2Var3.v0();
                            break;
                        case 13:
                            g31.u(view.getContext(), "https://t.me/BotFather?start=" + cd2.m0(cd2Var3.H0));
                            break;
                        case 14:
                            cd2Var3.q0();
                            break;
                        case 15:
                            cd2 cd2Var4 = this.b;
                            dl.r(cd2Var4, false, cd2Var4.B0, null, false, true, true, false, new uc2(cd2Var4, (byte) 5));
                            break;
                        case 16:
                            if (an.L1(cd2Var3)) {
                                xp6 xp6Var = new xp6(4);
                                xp6Var.p0 = -cd2Var3.A0;
                                TLRPC.ChatFull chatFull5 = cd2Var3.C0;
                                if (chatFull5 != null) {
                                    a2c a2cVar = chatFull5.location;
                                    if (a2cVar instanceof b2c) {
                                        xp6Var.L0 = (b2c) a2cVar;
                                    }
                                }
                                xp6Var.P0 = new uc2(cd2Var3, (byte) 7);
                                cd2Var3.presentFragment(xp6Var);
                                break;
                            }
                            break;
                        case 17:
                            long j42 = cd2Var3.A0;
                            hod hodVar72 = cd2Var3.L;
                            qd2 qd2Var = new qd2(j42, hodVar72 != null && hodVar72.getVisibility() == 0);
                            TLRPC.ChatFull chatFull6 = cd2Var3.C0;
                            qd2Var.c0 = chatFull6;
                            if (chatFull6 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    qd2Var.p0 = tL_chatInviteExported;
                                } else {
                                    qd2Var.l0(false);
                                }
                            }
                            cd2Var3.presentFragment(qd2Var);
                            break;
                        case 18:
                            qd2 qd2Var2 = new qd2(cd2Var3.A0, false);
                            qd2Var2.u0 = true;
                            cd2Var3.presentFragment(qd2Var2);
                            break;
                        case 19:
                            long j5 = cd2Var3.A0;
                            le2 le2Var = new le2(null);
                            le2Var.w = new ArrayList();
                            le2Var.S = false;
                            le2Var.T = false;
                            le2Var.I = j5;
                            TLRPC.Chat O02 = le2Var.getMessagesController().O0(Long.valueOf(j5));
                            le2Var.f = O02;
                            le2Var.s = yg2.T(O02) && !le2Var.f.megagroup;
                            le2Var.h = cd2Var3.C0;
                            cd2Var3.presentFragment(le2Var);
                            break;
                        case 20:
                            g09 g09Var = new g09(cd2Var3.A0);
                            g09Var.s = new uc2(cd2Var3, b42);
                            cd2Var3.presentFragment(g09Var);
                            break;
                        case 21:
                            cd2Var3.n0();
                            break;
                        case 22:
                            ho5 ho5Var = new ho5(-cd2Var3.B0.id);
                            ho5Var.c = cd2Var3.Q0;
                            ho5Var.p0 = cd2Var3;
                            cd2Var3.presentFragment(ho5Var);
                            break;
                        case 23:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", cd2Var3.A0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(cd2Var3.N0 || cd2Var3.B0.gigagroup) || yg2.Y(cd2Var3.B0)) ? 3 : 0);
                            hk2 hk2Var3 = new hk2(bundle4);
                            hk2Var3.J0(cd2Var3.C0);
                            cd2Var3.presentFragment(hk2Var3);
                            break;
                        case 24:
                            jx6 jx6Var = new jx6(cd2Var3.A0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = cd2Var3.C0;
                            jx6Var.u0(chatFull7, chatFull7.exported_invite);
                            cd2Var3.presentFragment(jx6Var);
                            break;
                        default:
                            if (!yg2.V(cd2Var3.B0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", cd2Var3.A0);
                                ih2 ih2Var = new ih2(bundle5);
                                TLRPC.ChatFull chatFull8 = cd2Var3.C0;
                                ih2Var.b = chatFull8;
                                if (chatFull8 != null) {
                                    if (ih2Var.a == null) {
                                        ih2Var.a = ih2Var.getMessagesController().O0(Long.valueOf(ih2Var.c));
                                    }
                                    ih2Var.d = new ArrayList();
                                    e2c e2cVar = chatFull8.available_reactions;
                                    if (e2cVar instanceof f2c) {
                                        ih2Var.w = (byte) 0;
                                    } else if (e2cVar instanceof g2c) {
                                        ih2Var.w = (byte) 2;
                                    } else if (e2cVar instanceof h2c) {
                                        h2c h2cVar = (h2c) e2cVar;
                                        while (r9 < h2cVar.reactions.size()) {
                                            if (h2cVar.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                ih2Var.d.add(((TLRPC.TL_reactionEmoji) h2cVar.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        ih2Var.w = (byte) 1;
                                    }
                                }
                                cd2Var3.presentFragment(ih2Var);
                                break;
                            } else {
                                cd2Var3.presentFragment(new nc2(cd2Var3.A0, cd2Var3.C0));
                                break;
                            }
                    }
                }
            });
            hod hodVar182 = new hod(context2);
            cd2Var.T = hodVar182;
            qsd.Q(hodVar182, ord.L0(false), msdVar, qsd.M(i11));
            final byte b152 = 25;
            cd2Var.T.setOnClickListener(new View.OnClickListener(cd2Var) { // from class: oc2
                public final /* synthetic */ cd2 b;

                {
                    this.b = cd2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b32 = b152;
                    oz5 oz5Var = null;
                    byte b42 = 4;
                    cd2 cd2Var3 = this.b;
                    switch (b32) {
                        case 0:
                            Bundle i92 = de9.i(9, "chatMode");
                            i92.putLong("chat_id", cd2Var3.A0);
                            i92.putLong("welcome_messages_chat_id", cd2Var3.A0);
                            cd2Var3.presentFragment(new rx1(i92));
                            break;
                        case 1:
                            yc2 yc2Var = cd2Var3.V0;
                            long j32 = cd2Var3.G0;
                            if (!cd2Var3.s.g()) {
                                TLRPC.User b22 = j32 == 0 ? null : cd2Var3.getMessagesController().b2(Long.valueOf(j32));
                                if (b22 == null) {
                                    TLRPC.Chat O0 = cd2Var3.getMessagesController().O0(Long.valueOf(cd2Var3.A0));
                                    TLRPC.ChatPhoto chatPhoto = O0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.s0().U1(null, cd2Var3, null);
                                        TLRPC.ChatPhoto chatPhoto2 = O0.photo;
                                        int i102 = chatPhoto2.dc_id;
                                        if (i102 != 0) {
                                            chatPhoto2.photo_big.dc_id = i102;
                                        }
                                        TLRPC.ChatFull chatFull42 = cd2Var3.C0;
                                        if (chatFull42 != null) {
                                            TLRPC.Photo photo = chatFull42.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                oz5Var = oz5.j(cd2Var3.C0.chat_photo.video_sizes.get(0), cd2Var3.C0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.s0().n1(null, O0.photo.photo_big, null, oz5Var, null, null, null, 0, yc2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = b22.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.s0().U1(null, cd2Var3, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = b22.photo;
                                        int i112 = userProfilePhoto2.dc_id;
                                        if (i112 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i112;
                                        }
                                        PhotoViewer.s0().n1(null, b22.photo.photo_big, null, null, null, null, null, 0, yc2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", cd2Var3.A0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            hk2 hk2Var = new hk2(bundle);
                            hk2Var.J0(cd2Var3.C0);
                            cd2Var3.presentFragment(hk2Var);
                            break;
                        case 3:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", cd2Var3.A0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            hk2 hk2Var2 = new hk2(bundle2);
                            hk2Var2.J0(cd2Var3.C0);
                            cd2Var3.presentFragment(hk2Var2);
                            break;
                        case 4:
                            cd2Var3.presentFragment(new hx0(cd2Var3.A0));
                            break;
                        case 5:
                            cd2Var3.presentFragment(new lj1(-cd2Var3.A0));
                            break;
                        case 6:
                            cd2Var3.presentFragment(new ui1(cd2Var3.B0));
                            break;
                        case 7:
                            cd2Var3.presentFragment(elb.m0(cd2Var3.B0, false));
                            break;
                        case 8:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", cd2Var3.G0);
                            cd2Var3.presentFragment(new uh1(bundle3));
                            break;
                        case 9:
                            cd2Var3.presentFragment(new fc(cd2Var3.G0));
                            break;
                        case 10:
                            g31.u(view.getContext(), "https://t.me/BotFather?start=" + cd2.m0(cd2Var3.H0) + "-intro");
                            break;
                        case 11:
                            g31.u(view.getContext(), "https://t.me/BotFather?start=" + cd2.m0(cd2Var3.H0) + "-commands");
                            break;
                        case 12:
                            cd2Var3.v0();
                            break;
                        case 13:
                            g31.u(view.getContext(), "https://t.me/BotFather?start=" + cd2.m0(cd2Var3.H0));
                            break;
                        case 14:
                            cd2Var3.q0();
                            break;
                        case 15:
                            cd2 cd2Var4 = this.b;
                            dl.r(cd2Var4, false, cd2Var4.B0, null, false, true, true, false, new uc2(cd2Var4, (byte) 5));
                            break;
                        case 16:
                            if (an.L1(cd2Var3)) {
                                xp6 xp6Var = new xp6(4);
                                xp6Var.p0 = -cd2Var3.A0;
                                TLRPC.ChatFull chatFull5 = cd2Var3.C0;
                                if (chatFull5 != null) {
                                    a2c a2cVar = chatFull5.location;
                                    if (a2cVar instanceof b2c) {
                                        xp6Var.L0 = (b2c) a2cVar;
                                    }
                                }
                                xp6Var.P0 = new uc2(cd2Var3, (byte) 7);
                                cd2Var3.presentFragment(xp6Var);
                                break;
                            }
                            break;
                        case 17:
                            long j42 = cd2Var3.A0;
                            hod hodVar72 = cd2Var3.L;
                            qd2 qd2Var = new qd2(j42, hodVar72 != null && hodVar72.getVisibility() == 0);
                            TLRPC.ChatFull chatFull6 = cd2Var3.C0;
                            qd2Var.c0 = chatFull6;
                            if (chatFull6 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    qd2Var.p0 = tL_chatInviteExported;
                                } else {
                                    qd2Var.l0(false);
                                }
                            }
                            cd2Var3.presentFragment(qd2Var);
                            break;
                        case 18:
                            qd2 qd2Var2 = new qd2(cd2Var3.A0, false);
                            qd2Var2.u0 = true;
                            cd2Var3.presentFragment(qd2Var2);
                            break;
                        case 19:
                            long j5 = cd2Var3.A0;
                            le2 le2Var = new le2(null);
                            le2Var.w = new ArrayList();
                            le2Var.S = false;
                            le2Var.T = false;
                            le2Var.I = j5;
                            TLRPC.Chat O02 = le2Var.getMessagesController().O0(Long.valueOf(j5));
                            le2Var.f = O02;
                            le2Var.s = yg2.T(O02) && !le2Var.f.megagroup;
                            le2Var.h = cd2Var3.C0;
                            cd2Var3.presentFragment(le2Var);
                            break;
                        case 20:
                            g09 g09Var = new g09(cd2Var3.A0);
                            g09Var.s = new uc2(cd2Var3, b42);
                            cd2Var3.presentFragment(g09Var);
                            break;
                        case 21:
                            cd2Var3.n0();
                            break;
                        case 22:
                            ho5 ho5Var = new ho5(-cd2Var3.B0.id);
                            ho5Var.c = cd2Var3.Q0;
                            ho5Var.p0 = cd2Var3;
                            cd2Var3.presentFragment(ho5Var);
                            break;
                        case 23:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", cd2Var3.A0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(cd2Var3.N0 || cd2Var3.B0.gigagroup) || yg2.Y(cd2Var3.B0)) ? 3 : 0);
                            hk2 hk2Var3 = new hk2(bundle4);
                            hk2Var3.J0(cd2Var3.C0);
                            cd2Var3.presentFragment(hk2Var3);
                            break;
                        case 24:
                            jx6 jx6Var = new jx6(cd2Var3.A0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = cd2Var3.C0;
                            jx6Var.u0(chatFull7, chatFull7.exported_invite);
                            cd2Var3.presentFragment(jx6Var);
                            break;
                        default:
                            if (!yg2.V(cd2Var3.B0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", cd2Var3.A0);
                                ih2 ih2Var = new ih2(bundle5);
                                TLRPC.ChatFull chatFull8 = cd2Var3.C0;
                                ih2Var.b = chatFull8;
                                if (chatFull8 != null) {
                                    if (ih2Var.a == null) {
                                        ih2Var.a = ih2Var.getMessagesController().O0(Long.valueOf(ih2Var.c));
                                    }
                                    ih2Var.d = new ArrayList();
                                    e2c e2cVar = chatFull8.available_reactions;
                                    if (e2cVar instanceof f2c) {
                                        ih2Var.w = (byte) 0;
                                    } else if (e2cVar instanceof g2c) {
                                        ih2Var.w = (byte) 2;
                                    } else if (e2cVar instanceof h2c) {
                                        h2c h2cVar = (h2c) e2cVar;
                                        while (r9 < h2cVar.reactions.size()) {
                                            if (h2cVar.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                ih2Var.d.add(((TLRPC.TL_reactionEmoji) h2cVar.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        ih2Var.w = (byte) 1;
                                    }
                                }
                                cd2Var3.presentFragment(ih2Var);
                                break;
                            } else {
                                cd2Var3.presentFragment(new nc2(cd2Var3.A0, cd2Var3.C0));
                                break;
                            }
                    }
                }
            });
            if (yg2.y(28, cd2Var.B0)) {
            }
            hod hodVar212 = new hod(context2);
            cd2Var.b0 = hodVar212;
            qsd.Q(hodVar212, ord.L0(z3), msdVar, qsd.M(i11));
            final byte b162 = 2;
            cd2Var.b0.setOnClickListener(new View.OnClickListener(cd2Var) { // from class: oc2
                public final /* synthetic */ cd2 b;

                {
                    this.b = cd2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b32 = b162;
                    oz5 oz5Var = null;
                    byte b42 = 4;
                    cd2 cd2Var3 = this.b;
                    switch (b32) {
                        case 0:
                            Bundle i92 = de9.i(9, "chatMode");
                            i92.putLong("chat_id", cd2Var3.A0);
                            i92.putLong("welcome_messages_chat_id", cd2Var3.A0);
                            cd2Var3.presentFragment(new rx1(i92));
                            break;
                        case 1:
                            yc2 yc2Var = cd2Var3.V0;
                            long j32 = cd2Var3.G0;
                            if (!cd2Var3.s.g()) {
                                TLRPC.User b22 = j32 == 0 ? null : cd2Var3.getMessagesController().b2(Long.valueOf(j32));
                                if (b22 == null) {
                                    TLRPC.Chat O0 = cd2Var3.getMessagesController().O0(Long.valueOf(cd2Var3.A0));
                                    TLRPC.ChatPhoto chatPhoto = O0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.s0().U1(null, cd2Var3, null);
                                        TLRPC.ChatPhoto chatPhoto2 = O0.photo;
                                        int i102 = chatPhoto2.dc_id;
                                        if (i102 != 0) {
                                            chatPhoto2.photo_big.dc_id = i102;
                                        }
                                        TLRPC.ChatFull chatFull42 = cd2Var3.C0;
                                        if (chatFull42 != null) {
                                            TLRPC.Photo photo = chatFull42.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                oz5Var = oz5.j(cd2Var3.C0.chat_photo.video_sizes.get(0), cd2Var3.C0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.s0().n1(null, O0.photo.photo_big, null, oz5Var, null, null, null, 0, yc2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = b22.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.s0().U1(null, cd2Var3, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = b22.photo;
                                        int i112 = userProfilePhoto2.dc_id;
                                        if (i112 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i112;
                                        }
                                        PhotoViewer.s0().n1(null, b22.photo.photo_big, null, null, null, null, null, 0, yc2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", cd2Var3.A0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            hk2 hk2Var = new hk2(bundle);
                            hk2Var.J0(cd2Var3.C0);
                            cd2Var3.presentFragment(hk2Var);
                            break;
                        case 3:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", cd2Var3.A0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            hk2 hk2Var2 = new hk2(bundle2);
                            hk2Var2.J0(cd2Var3.C0);
                            cd2Var3.presentFragment(hk2Var2);
                            break;
                        case 4:
                            cd2Var3.presentFragment(new hx0(cd2Var3.A0));
                            break;
                        case 5:
                            cd2Var3.presentFragment(new lj1(-cd2Var3.A0));
                            break;
                        case 6:
                            cd2Var3.presentFragment(new ui1(cd2Var3.B0));
                            break;
                        case 7:
                            cd2Var3.presentFragment(elb.m0(cd2Var3.B0, false));
                            break;
                        case 8:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", cd2Var3.G0);
                            cd2Var3.presentFragment(new uh1(bundle3));
                            break;
                        case 9:
                            cd2Var3.presentFragment(new fc(cd2Var3.G0));
                            break;
                        case 10:
                            g31.u(view.getContext(), "https://t.me/BotFather?start=" + cd2.m0(cd2Var3.H0) + "-intro");
                            break;
                        case 11:
                            g31.u(view.getContext(), "https://t.me/BotFather?start=" + cd2.m0(cd2Var3.H0) + "-commands");
                            break;
                        case 12:
                            cd2Var3.v0();
                            break;
                        case 13:
                            g31.u(view.getContext(), "https://t.me/BotFather?start=" + cd2.m0(cd2Var3.H0));
                            break;
                        case 14:
                            cd2Var3.q0();
                            break;
                        case 15:
                            cd2 cd2Var4 = this.b;
                            dl.r(cd2Var4, false, cd2Var4.B0, null, false, true, true, false, new uc2(cd2Var4, (byte) 5));
                            break;
                        case 16:
                            if (an.L1(cd2Var3)) {
                                xp6 xp6Var = new xp6(4);
                                xp6Var.p0 = -cd2Var3.A0;
                                TLRPC.ChatFull chatFull5 = cd2Var3.C0;
                                if (chatFull5 != null) {
                                    a2c a2cVar = chatFull5.location;
                                    if (a2cVar instanceof b2c) {
                                        xp6Var.L0 = (b2c) a2cVar;
                                    }
                                }
                                xp6Var.P0 = new uc2(cd2Var3, (byte) 7);
                                cd2Var3.presentFragment(xp6Var);
                                break;
                            }
                            break;
                        case 17:
                            long j42 = cd2Var3.A0;
                            hod hodVar72 = cd2Var3.L;
                            qd2 qd2Var = new qd2(j42, hodVar72 != null && hodVar72.getVisibility() == 0);
                            TLRPC.ChatFull chatFull6 = cd2Var3.C0;
                            qd2Var.c0 = chatFull6;
                            if (chatFull6 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    qd2Var.p0 = tL_chatInviteExported;
                                } else {
                                    qd2Var.l0(false);
                                }
                            }
                            cd2Var3.presentFragment(qd2Var);
                            break;
                        case 18:
                            qd2 qd2Var2 = new qd2(cd2Var3.A0, false);
                            qd2Var2.u0 = true;
                            cd2Var3.presentFragment(qd2Var2);
                            break;
                        case 19:
                            long j5 = cd2Var3.A0;
                            le2 le2Var = new le2(null);
                            le2Var.w = new ArrayList();
                            le2Var.S = false;
                            le2Var.T = false;
                            le2Var.I = j5;
                            TLRPC.Chat O02 = le2Var.getMessagesController().O0(Long.valueOf(j5));
                            le2Var.f = O02;
                            le2Var.s = yg2.T(O02) && !le2Var.f.megagroup;
                            le2Var.h = cd2Var3.C0;
                            cd2Var3.presentFragment(le2Var);
                            break;
                        case 20:
                            g09 g09Var = new g09(cd2Var3.A0);
                            g09Var.s = new uc2(cd2Var3, b42);
                            cd2Var3.presentFragment(g09Var);
                            break;
                        case 21:
                            cd2Var3.n0();
                            break;
                        case 22:
                            ho5 ho5Var = new ho5(-cd2Var3.B0.id);
                            ho5Var.c = cd2Var3.Q0;
                            ho5Var.p0 = cd2Var3;
                            cd2Var3.presentFragment(ho5Var);
                            break;
                        case 23:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", cd2Var3.A0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(cd2Var3.N0 || cd2Var3.B0.gigagroup) || yg2.Y(cd2Var3.B0)) ? 3 : 0);
                            hk2 hk2Var3 = new hk2(bundle4);
                            hk2Var3.J0(cd2Var3.C0);
                            cd2Var3.presentFragment(hk2Var3);
                            break;
                        case 24:
                            jx6 jx6Var = new jx6(cd2Var3.A0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = cd2Var3.C0;
                            jx6Var.u0(chatFull7, chatFull7.exported_invite);
                            cd2Var3.presentFragment(jx6Var);
                            break;
                        default:
                            if (!yg2.V(cd2Var3.B0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", cd2Var3.A0);
                                ih2 ih2Var = new ih2(bundle5);
                                TLRPC.ChatFull chatFull8 = cd2Var3.C0;
                                ih2Var.b = chatFull8;
                                if (chatFull8 != null) {
                                    if (ih2Var.a == null) {
                                        ih2Var.a = ih2Var.getMessagesController().O0(Long.valueOf(ih2Var.c));
                                    }
                                    ih2Var.d = new ArrayList();
                                    e2c e2cVar = chatFull8.available_reactions;
                                    if (e2cVar instanceof f2c) {
                                        ih2Var.w = (byte) 0;
                                    } else if (e2cVar instanceof g2c) {
                                        ih2Var.w = (byte) 2;
                                    } else if (e2cVar instanceof h2c) {
                                        h2c h2cVar = (h2c) e2cVar;
                                        while (r9 < h2cVar.reactions.size()) {
                                            if (h2cVar.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                ih2Var.d.add(((TLRPC.TL_reactionEmoji) h2cVar.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        ih2Var.w = (byte) 1;
                                    }
                                }
                                cd2Var3.presentFragment(ih2Var);
                                break;
                            } else {
                                cd2Var3.presentFragment(new nc2(cd2Var3.A0, cd2Var3.C0));
                                break;
                            }
                    }
                }
            });
            hod hodVar222 = new hod(context2);
            cd2Var.Y = hodVar222;
            qsd.Q(hodVar222, ord.L0(z3), msdVar, qsd.M(i11));
            final byte b172 = 3;
            cd2Var.Y.setOnClickListener(new View.OnClickListener(cd2Var) { // from class: oc2
                public final /* synthetic */ cd2 b;

                {
                    this.b = cd2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b32 = b172;
                    oz5 oz5Var = null;
                    byte b42 = 4;
                    cd2 cd2Var3 = this.b;
                    switch (b32) {
                        case 0:
                            Bundle i92 = de9.i(9, "chatMode");
                            i92.putLong("chat_id", cd2Var3.A0);
                            i92.putLong("welcome_messages_chat_id", cd2Var3.A0);
                            cd2Var3.presentFragment(new rx1(i92));
                            break;
                        case 1:
                            yc2 yc2Var = cd2Var3.V0;
                            long j32 = cd2Var3.G0;
                            if (!cd2Var3.s.g()) {
                                TLRPC.User b22 = j32 == 0 ? null : cd2Var3.getMessagesController().b2(Long.valueOf(j32));
                                if (b22 == null) {
                                    TLRPC.Chat O0 = cd2Var3.getMessagesController().O0(Long.valueOf(cd2Var3.A0));
                                    TLRPC.ChatPhoto chatPhoto = O0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.s0().U1(null, cd2Var3, null);
                                        TLRPC.ChatPhoto chatPhoto2 = O0.photo;
                                        int i102 = chatPhoto2.dc_id;
                                        if (i102 != 0) {
                                            chatPhoto2.photo_big.dc_id = i102;
                                        }
                                        TLRPC.ChatFull chatFull42 = cd2Var3.C0;
                                        if (chatFull42 != null) {
                                            TLRPC.Photo photo = chatFull42.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                oz5Var = oz5.j(cd2Var3.C0.chat_photo.video_sizes.get(0), cd2Var3.C0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.s0().n1(null, O0.photo.photo_big, null, oz5Var, null, null, null, 0, yc2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = b22.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.s0().U1(null, cd2Var3, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = b22.photo;
                                        int i112 = userProfilePhoto2.dc_id;
                                        if (i112 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i112;
                                        }
                                        PhotoViewer.s0().n1(null, b22.photo.photo_big, null, null, null, null, null, 0, yc2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", cd2Var3.A0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            hk2 hk2Var = new hk2(bundle);
                            hk2Var.J0(cd2Var3.C0);
                            cd2Var3.presentFragment(hk2Var);
                            break;
                        case 3:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", cd2Var3.A0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            hk2 hk2Var2 = new hk2(bundle2);
                            hk2Var2.J0(cd2Var3.C0);
                            cd2Var3.presentFragment(hk2Var2);
                            break;
                        case 4:
                            cd2Var3.presentFragment(new hx0(cd2Var3.A0));
                            break;
                        case 5:
                            cd2Var3.presentFragment(new lj1(-cd2Var3.A0));
                            break;
                        case 6:
                            cd2Var3.presentFragment(new ui1(cd2Var3.B0));
                            break;
                        case 7:
                            cd2Var3.presentFragment(elb.m0(cd2Var3.B0, false));
                            break;
                        case 8:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", cd2Var3.G0);
                            cd2Var3.presentFragment(new uh1(bundle3));
                            break;
                        case 9:
                            cd2Var3.presentFragment(new fc(cd2Var3.G0));
                            break;
                        case 10:
                            g31.u(view.getContext(), "https://t.me/BotFather?start=" + cd2.m0(cd2Var3.H0) + "-intro");
                            break;
                        case 11:
                            g31.u(view.getContext(), "https://t.me/BotFather?start=" + cd2.m0(cd2Var3.H0) + "-commands");
                            break;
                        case 12:
                            cd2Var3.v0();
                            break;
                        case 13:
                            g31.u(view.getContext(), "https://t.me/BotFather?start=" + cd2.m0(cd2Var3.H0));
                            break;
                        case 14:
                            cd2Var3.q0();
                            break;
                        case 15:
                            cd2 cd2Var4 = this.b;
                            dl.r(cd2Var4, false, cd2Var4.B0, null, false, true, true, false, new uc2(cd2Var4, (byte) 5));
                            break;
                        case 16:
                            if (an.L1(cd2Var3)) {
                                xp6 xp6Var = new xp6(4);
                                xp6Var.p0 = -cd2Var3.A0;
                                TLRPC.ChatFull chatFull5 = cd2Var3.C0;
                                if (chatFull5 != null) {
                                    a2c a2cVar = chatFull5.location;
                                    if (a2cVar instanceof b2c) {
                                        xp6Var.L0 = (b2c) a2cVar;
                                    }
                                }
                                xp6Var.P0 = new uc2(cd2Var3, (byte) 7);
                                cd2Var3.presentFragment(xp6Var);
                                break;
                            }
                            break;
                        case 17:
                            long j42 = cd2Var3.A0;
                            hod hodVar72 = cd2Var3.L;
                            qd2 qd2Var = new qd2(j42, hodVar72 != null && hodVar72.getVisibility() == 0);
                            TLRPC.ChatFull chatFull6 = cd2Var3.C0;
                            qd2Var.c0 = chatFull6;
                            if (chatFull6 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    qd2Var.p0 = tL_chatInviteExported;
                                } else {
                                    qd2Var.l0(false);
                                }
                            }
                            cd2Var3.presentFragment(qd2Var);
                            break;
                        case 18:
                            qd2 qd2Var2 = new qd2(cd2Var3.A0, false);
                            qd2Var2.u0 = true;
                            cd2Var3.presentFragment(qd2Var2);
                            break;
                        case 19:
                            long j5 = cd2Var3.A0;
                            le2 le2Var = new le2(null);
                            le2Var.w = new ArrayList();
                            le2Var.S = false;
                            le2Var.T = false;
                            le2Var.I = j5;
                            TLRPC.Chat O02 = le2Var.getMessagesController().O0(Long.valueOf(j5));
                            le2Var.f = O02;
                            le2Var.s = yg2.T(O02) && !le2Var.f.megagroup;
                            le2Var.h = cd2Var3.C0;
                            cd2Var3.presentFragment(le2Var);
                            break;
                        case 20:
                            g09 g09Var = new g09(cd2Var3.A0);
                            g09Var.s = new uc2(cd2Var3, b42);
                            cd2Var3.presentFragment(g09Var);
                            break;
                        case 21:
                            cd2Var3.n0();
                            break;
                        case 22:
                            ho5 ho5Var = new ho5(-cd2Var3.B0.id);
                            ho5Var.c = cd2Var3.Q0;
                            ho5Var.p0 = cd2Var3;
                            cd2Var3.presentFragment(ho5Var);
                            break;
                        case 23:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", cd2Var3.A0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(cd2Var3.N0 || cd2Var3.B0.gigagroup) || yg2.Y(cd2Var3.B0)) ? 3 : 0);
                            hk2 hk2Var3 = new hk2(bundle4);
                            hk2Var3.J0(cd2Var3.C0);
                            cd2Var3.presentFragment(hk2Var3);
                            break;
                        case 24:
                            jx6 jx6Var = new jx6(cd2Var3.A0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = cd2Var3.C0;
                            jx6Var.u0(chatFull7, chatFull7.exported_invite);
                            cd2Var3.presentFragment(jx6Var);
                            break;
                        default:
                            if (!yg2.V(cd2Var3.B0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", cd2Var3.A0);
                                ih2 ih2Var = new ih2(bundle5);
                                TLRPC.ChatFull chatFull8 = cd2Var3.C0;
                                ih2Var.b = chatFull8;
                                if (chatFull8 != null) {
                                    if (ih2Var.a == null) {
                                        ih2Var.a = ih2Var.getMessagesController().O0(Long.valueOf(ih2Var.c));
                                    }
                                    ih2Var.d = new ArrayList();
                                    e2c e2cVar = chatFull8.available_reactions;
                                    if (e2cVar instanceof f2c) {
                                        ih2Var.w = (byte) 0;
                                    } else if (e2cVar instanceof g2c) {
                                        ih2Var.w = (byte) 2;
                                    } else if (e2cVar instanceof h2c) {
                                        h2c h2cVar = (h2c) e2cVar;
                                        while (r9 < h2cVar.reactions.size()) {
                                            if (h2cVar.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                ih2Var.d.add(((TLRPC.TL_reactionEmoji) h2cVar.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        ih2Var.w = (byte) 1;
                                    }
                                }
                                cd2Var3.presentFragment(ih2Var);
                                break;
                            } else {
                                cd2Var3.presentFragment(new nc2(cd2Var3.A0, cd2Var3.C0));
                                break;
                            }
                    }
                }
            });
            if (!yg2.V(cd2Var.B0)) {
            }
            hod hodVar242 = new hod(context2);
            cd2Var.e0 = hodVar242;
            hodVar242.o(R.drawable.menu_feature_premium, j0(qo6.L0(2131752408)), false);
            qsd.Q(cd2Var.e0, ord.L0(false), msdVar, qsd.M(i11));
            final byte b192 = 5;
            cd2Var.e0.setOnClickListener(new View.OnClickListener(cd2Var) { // from class: oc2
                public final /* synthetic */ cd2 b;

                {
                    this.b = cd2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b32 = b192;
                    oz5 oz5Var = null;
                    byte b42 = 4;
                    cd2 cd2Var3 = this.b;
                    switch (b32) {
                        case 0:
                            Bundle i92 = de9.i(9, "chatMode");
                            i92.putLong("chat_id", cd2Var3.A0);
                            i92.putLong("welcome_messages_chat_id", cd2Var3.A0);
                            cd2Var3.presentFragment(new rx1(i92));
                            break;
                        case 1:
                            yc2 yc2Var = cd2Var3.V0;
                            long j32 = cd2Var3.G0;
                            if (!cd2Var3.s.g()) {
                                TLRPC.User b22 = j32 == 0 ? null : cd2Var3.getMessagesController().b2(Long.valueOf(j32));
                                if (b22 == null) {
                                    TLRPC.Chat O0 = cd2Var3.getMessagesController().O0(Long.valueOf(cd2Var3.A0));
                                    TLRPC.ChatPhoto chatPhoto = O0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.s0().U1(null, cd2Var3, null);
                                        TLRPC.ChatPhoto chatPhoto2 = O0.photo;
                                        int i102 = chatPhoto2.dc_id;
                                        if (i102 != 0) {
                                            chatPhoto2.photo_big.dc_id = i102;
                                        }
                                        TLRPC.ChatFull chatFull42 = cd2Var3.C0;
                                        if (chatFull42 != null) {
                                            TLRPC.Photo photo = chatFull42.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                oz5Var = oz5.j(cd2Var3.C0.chat_photo.video_sizes.get(0), cd2Var3.C0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.s0().n1(null, O0.photo.photo_big, null, oz5Var, null, null, null, 0, yc2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = b22.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.s0().U1(null, cd2Var3, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = b22.photo;
                                        int i112 = userProfilePhoto2.dc_id;
                                        if (i112 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i112;
                                        }
                                        PhotoViewer.s0().n1(null, b22.photo.photo_big, null, null, null, null, null, 0, yc2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", cd2Var3.A0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            hk2 hk2Var = new hk2(bundle);
                            hk2Var.J0(cd2Var3.C0);
                            cd2Var3.presentFragment(hk2Var);
                            break;
                        case 3:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", cd2Var3.A0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            hk2 hk2Var2 = new hk2(bundle2);
                            hk2Var2.J0(cd2Var3.C0);
                            cd2Var3.presentFragment(hk2Var2);
                            break;
                        case 4:
                            cd2Var3.presentFragment(new hx0(cd2Var3.A0));
                            break;
                        case 5:
                            cd2Var3.presentFragment(new lj1(-cd2Var3.A0));
                            break;
                        case 6:
                            cd2Var3.presentFragment(new ui1(cd2Var3.B0));
                            break;
                        case 7:
                            cd2Var3.presentFragment(elb.m0(cd2Var3.B0, false));
                            break;
                        case 8:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", cd2Var3.G0);
                            cd2Var3.presentFragment(new uh1(bundle3));
                            break;
                        case 9:
                            cd2Var3.presentFragment(new fc(cd2Var3.G0));
                            break;
                        case 10:
                            g31.u(view.getContext(), "https://t.me/BotFather?start=" + cd2.m0(cd2Var3.H0) + "-intro");
                            break;
                        case 11:
                            g31.u(view.getContext(), "https://t.me/BotFather?start=" + cd2.m0(cd2Var3.H0) + "-commands");
                            break;
                        case 12:
                            cd2Var3.v0();
                            break;
                        case 13:
                            g31.u(view.getContext(), "https://t.me/BotFather?start=" + cd2.m0(cd2Var3.H0));
                            break;
                        case 14:
                            cd2Var3.q0();
                            break;
                        case 15:
                            cd2 cd2Var4 = this.b;
                            dl.r(cd2Var4, false, cd2Var4.B0, null, false, true, true, false, new uc2(cd2Var4, (byte) 5));
                            break;
                        case 16:
                            if (an.L1(cd2Var3)) {
                                xp6 xp6Var = new xp6(4);
                                xp6Var.p0 = -cd2Var3.A0;
                                TLRPC.ChatFull chatFull5 = cd2Var3.C0;
                                if (chatFull5 != null) {
                                    a2c a2cVar = chatFull5.location;
                                    if (a2cVar instanceof b2c) {
                                        xp6Var.L0 = (b2c) a2cVar;
                                    }
                                }
                                xp6Var.P0 = new uc2(cd2Var3, (byte) 7);
                                cd2Var3.presentFragment(xp6Var);
                                break;
                            }
                            break;
                        case 17:
                            long j42 = cd2Var3.A0;
                            hod hodVar72 = cd2Var3.L;
                            qd2 qd2Var = new qd2(j42, hodVar72 != null && hodVar72.getVisibility() == 0);
                            TLRPC.ChatFull chatFull6 = cd2Var3.C0;
                            qd2Var.c0 = chatFull6;
                            if (chatFull6 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    qd2Var.p0 = tL_chatInviteExported;
                                } else {
                                    qd2Var.l0(false);
                                }
                            }
                            cd2Var3.presentFragment(qd2Var);
                            break;
                        case 18:
                            qd2 qd2Var2 = new qd2(cd2Var3.A0, false);
                            qd2Var2.u0 = true;
                            cd2Var3.presentFragment(qd2Var2);
                            break;
                        case 19:
                            long j5 = cd2Var3.A0;
                            le2 le2Var = new le2(null);
                            le2Var.w = new ArrayList();
                            le2Var.S = false;
                            le2Var.T = false;
                            le2Var.I = j5;
                            TLRPC.Chat O02 = le2Var.getMessagesController().O0(Long.valueOf(j5));
                            le2Var.f = O02;
                            le2Var.s = yg2.T(O02) && !le2Var.f.megagroup;
                            le2Var.h = cd2Var3.C0;
                            cd2Var3.presentFragment(le2Var);
                            break;
                        case 20:
                            g09 g09Var = new g09(cd2Var3.A0);
                            g09Var.s = new uc2(cd2Var3, b42);
                            cd2Var3.presentFragment(g09Var);
                            break;
                        case 21:
                            cd2Var3.n0();
                            break;
                        case 22:
                            ho5 ho5Var = new ho5(-cd2Var3.B0.id);
                            ho5Var.c = cd2Var3.Q0;
                            ho5Var.p0 = cd2Var3;
                            cd2Var3.presentFragment(ho5Var);
                            break;
                        case 23:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", cd2Var3.A0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(cd2Var3.N0 || cd2Var3.B0.gigagroup) || yg2.Y(cd2Var3.B0)) ? 3 : 0);
                            hk2 hk2Var3 = new hk2(bundle4);
                            hk2Var3.J0(cd2Var3.C0);
                            cd2Var3.presentFragment(hk2Var3);
                            break;
                        case 24:
                            jx6 jx6Var = new jx6(cd2Var3.A0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = cd2Var3.C0;
                            jx6Var.u0(chatFull7, chatFull7.exported_invite);
                            cd2Var3.presentFragment(jx6Var);
                            break;
                        default:
                            if (!yg2.V(cd2Var3.B0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", cd2Var3.A0);
                                ih2 ih2Var = new ih2(bundle5);
                                TLRPC.ChatFull chatFull8 = cd2Var3.C0;
                                ih2Var.b = chatFull8;
                                if (chatFull8 != null) {
                                    if (ih2Var.a == null) {
                                        ih2Var.a = ih2Var.getMessagesController().O0(Long.valueOf(ih2Var.c));
                                    }
                                    ih2Var.d = new ArrayList();
                                    e2c e2cVar = chatFull8.available_reactions;
                                    if (e2cVar instanceof f2c) {
                                        ih2Var.w = (byte) 0;
                                    } else if (e2cVar instanceof g2c) {
                                        ih2Var.w = (byte) 2;
                                    } else if (e2cVar instanceof h2c) {
                                        h2c h2cVar = (h2c) e2cVar;
                                        while (r9 < h2cVar.reactions.size()) {
                                            if (h2cVar.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                ih2Var.d.add(((TLRPC.TL_reactionEmoji) h2cVar.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        ih2Var.w = (byte) 1;
                                    }
                                }
                                cd2Var3.presentFragment(ih2Var);
                                break;
                            } else {
                                cd2Var3.presentFragment(new nc2(cd2Var3.A0, cd2Var3.C0));
                                break;
                            }
                    }
                }
            });
            cd2Var.e0.setVisibility(8);
            if (!yg2.T(cd2Var.B0)) {
            }
            hod hodVar252 = new hod(context2);
            cd2Var.d0 = hodVar252;
            hodVar252.o(R.drawable.msg_log, qo6.L0(2131751002), false);
            qsd.Q(cd2Var.d0, ord.L0(false), msdVar, qsd.M(i11));
            final byte b202 = 6;
            cd2Var.d0.setOnClickListener(new View.OnClickListener(cd2Var) { // from class: oc2
                public final /* synthetic */ cd2 b;

                {
                    this.b = cd2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b32 = b202;
                    oz5 oz5Var = null;
                    byte b42 = 4;
                    cd2 cd2Var3 = this.b;
                    switch (b32) {
                        case 0:
                            Bundle i92 = de9.i(9, "chatMode");
                            i92.putLong("chat_id", cd2Var3.A0);
                            i92.putLong("welcome_messages_chat_id", cd2Var3.A0);
                            cd2Var3.presentFragment(new rx1(i92));
                            break;
                        case 1:
                            yc2 yc2Var = cd2Var3.V0;
                            long j32 = cd2Var3.G0;
                            if (!cd2Var3.s.g()) {
                                TLRPC.User b22 = j32 == 0 ? null : cd2Var3.getMessagesController().b2(Long.valueOf(j32));
                                if (b22 == null) {
                                    TLRPC.Chat O0 = cd2Var3.getMessagesController().O0(Long.valueOf(cd2Var3.A0));
                                    TLRPC.ChatPhoto chatPhoto = O0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.s0().U1(null, cd2Var3, null);
                                        TLRPC.ChatPhoto chatPhoto2 = O0.photo;
                                        int i102 = chatPhoto2.dc_id;
                                        if (i102 != 0) {
                                            chatPhoto2.photo_big.dc_id = i102;
                                        }
                                        TLRPC.ChatFull chatFull42 = cd2Var3.C0;
                                        if (chatFull42 != null) {
                                            TLRPC.Photo photo = chatFull42.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                oz5Var = oz5.j(cd2Var3.C0.chat_photo.video_sizes.get(0), cd2Var3.C0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.s0().n1(null, O0.photo.photo_big, null, oz5Var, null, null, null, 0, yc2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = b22.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.s0().U1(null, cd2Var3, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = b22.photo;
                                        int i112 = userProfilePhoto2.dc_id;
                                        if (i112 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i112;
                                        }
                                        PhotoViewer.s0().n1(null, b22.photo.photo_big, null, null, null, null, null, 0, yc2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", cd2Var3.A0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            hk2 hk2Var = new hk2(bundle);
                            hk2Var.J0(cd2Var3.C0);
                            cd2Var3.presentFragment(hk2Var);
                            break;
                        case 3:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", cd2Var3.A0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            hk2 hk2Var2 = new hk2(bundle2);
                            hk2Var2.J0(cd2Var3.C0);
                            cd2Var3.presentFragment(hk2Var2);
                            break;
                        case 4:
                            cd2Var3.presentFragment(new hx0(cd2Var3.A0));
                            break;
                        case 5:
                            cd2Var3.presentFragment(new lj1(-cd2Var3.A0));
                            break;
                        case 6:
                            cd2Var3.presentFragment(new ui1(cd2Var3.B0));
                            break;
                        case 7:
                            cd2Var3.presentFragment(elb.m0(cd2Var3.B0, false));
                            break;
                        case 8:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", cd2Var3.G0);
                            cd2Var3.presentFragment(new uh1(bundle3));
                            break;
                        case 9:
                            cd2Var3.presentFragment(new fc(cd2Var3.G0));
                            break;
                        case 10:
                            g31.u(view.getContext(), "https://t.me/BotFather?start=" + cd2.m0(cd2Var3.H0) + "-intro");
                            break;
                        case 11:
                            g31.u(view.getContext(), "https://t.me/BotFather?start=" + cd2.m0(cd2Var3.H0) + "-commands");
                            break;
                        case 12:
                            cd2Var3.v0();
                            break;
                        case 13:
                            g31.u(view.getContext(), "https://t.me/BotFather?start=" + cd2.m0(cd2Var3.H0));
                            break;
                        case 14:
                            cd2Var3.q0();
                            break;
                        case 15:
                            cd2 cd2Var4 = this.b;
                            dl.r(cd2Var4, false, cd2Var4.B0, null, false, true, true, false, new uc2(cd2Var4, (byte) 5));
                            break;
                        case 16:
                            if (an.L1(cd2Var3)) {
                                xp6 xp6Var = new xp6(4);
                                xp6Var.p0 = -cd2Var3.A0;
                                TLRPC.ChatFull chatFull5 = cd2Var3.C0;
                                if (chatFull5 != null) {
                                    a2c a2cVar = chatFull5.location;
                                    if (a2cVar instanceof b2c) {
                                        xp6Var.L0 = (b2c) a2cVar;
                                    }
                                }
                                xp6Var.P0 = new uc2(cd2Var3, (byte) 7);
                                cd2Var3.presentFragment(xp6Var);
                                break;
                            }
                            break;
                        case 17:
                            long j42 = cd2Var3.A0;
                            hod hodVar72 = cd2Var3.L;
                            qd2 qd2Var = new qd2(j42, hodVar72 != null && hodVar72.getVisibility() == 0);
                            TLRPC.ChatFull chatFull6 = cd2Var3.C0;
                            qd2Var.c0 = chatFull6;
                            if (chatFull6 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    qd2Var.p0 = tL_chatInviteExported;
                                } else {
                                    qd2Var.l0(false);
                                }
                            }
                            cd2Var3.presentFragment(qd2Var);
                            break;
                        case 18:
                            qd2 qd2Var2 = new qd2(cd2Var3.A0, false);
                            qd2Var2.u0 = true;
                            cd2Var3.presentFragment(qd2Var2);
                            break;
                        case 19:
                            long j5 = cd2Var3.A0;
                            le2 le2Var = new le2(null);
                            le2Var.w = new ArrayList();
                            le2Var.S = false;
                            le2Var.T = false;
                            le2Var.I = j5;
                            TLRPC.Chat O02 = le2Var.getMessagesController().O0(Long.valueOf(j5));
                            le2Var.f = O02;
                            le2Var.s = yg2.T(O02) && !le2Var.f.megagroup;
                            le2Var.h = cd2Var3.C0;
                            cd2Var3.presentFragment(le2Var);
                            break;
                        case 20:
                            g09 g09Var = new g09(cd2Var3.A0);
                            g09Var.s = new uc2(cd2Var3, b42);
                            cd2Var3.presentFragment(g09Var);
                            break;
                        case 21:
                            cd2Var3.n0();
                            break;
                        case 22:
                            ho5 ho5Var = new ho5(-cd2Var3.B0.id);
                            ho5Var.c = cd2Var3.Q0;
                            ho5Var.p0 = cd2Var3;
                            cd2Var3.presentFragment(ho5Var);
                            break;
                        case 23:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", cd2Var3.A0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(cd2Var3.N0 || cd2Var3.B0.gigagroup) || yg2.Y(cd2Var3.B0)) ? 3 : 0);
                            hk2 hk2Var3 = new hk2(bundle4);
                            hk2Var3.J0(cd2Var3.C0);
                            cd2Var3.presentFragment(hk2Var3);
                            break;
                        case 24:
                            jx6 jx6Var = new jx6(cd2Var3.A0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = cd2Var3.C0;
                            jx6Var.u0(chatFull7, chatFull7.exported_invite);
                            cd2Var3.presentFragment(jx6Var);
                            break;
                        default:
                            if (!yg2.V(cd2Var3.B0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", cd2Var3.A0);
                                ih2 ih2Var = new ih2(bundle5);
                                TLRPC.ChatFull chatFull8 = cd2Var3.C0;
                                ih2Var.b = chatFull8;
                                if (chatFull8 != null) {
                                    if (ih2Var.a == null) {
                                        ih2Var.a = ih2Var.getMessagesController().O0(Long.valueOf(ih2Var.c));
                                    }
                                    ih2Var.d = new ArrayList();
                                    e2c e2cVar = chatFull8.available_reactions;
                                    if (e2cVar instanceof f2c) {
                                        ih2Var.w = (byte) 0;
                                    } else if (e2cVar instanceof g2c) {
                                        ih2Var.w = (byte) 2;
                                    } else if (e2cVar instanceof h2c) {
                                        h2c h2cVar = (h2c) e2cVar;
                                        while (r9 < h2cVar.reactions.size()) {
                                            if (h2cVar.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                ih2Var.d.add(((TLRPC.TL_reactionEmoji) h2cVar.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        ih2Var.w = (byte) 1;
                                    }
                                }
                                cd2Var3.presentFragment(ih2Var);
                                break;
                            } else {
                                cd2Var3.presentFragment(new nc2(cd2Var3.A0, cd2Var3.C0));
                                break;
                            }
                    }
                }
            });
            if (yg2.R(cd2Var.B0)) {
            }
            cd2Var.W.addView(cd2Var.T, tzg.o(-1, i2));
            hodVar = cd2Var.j0;
            if (hodVar != null) {
            }
            if (!cd2Var.N0) {
                cd2Var.W.addView(cd2Var.c0, tzg.o(-1, i2));
            }
            if (!cd2Var.N0) {
            }
            cd2Var.W.addView(cd2Var.b0, tzg.o(-1, i2));
            cd2Var.W.addView(cd2Var.Y, tzg.o(-1, i2));
            hodVar2 = cd2Var.Z;
            if (hodVar2 != null) {
                cd2Var.W.addView(hodVar2, tzg.o(-1, i2));
            }
            if (cd2Var.N0) {
            }
            if (cd2Var.N0) {
            }
            i6 = -1;
            cd2Var.W.addView(cd2Var.c0, tzg.o(-1, i2));
            hodVar3 = cd2Var.f0;
            if (hodVar3 != null) {
            }
            hodVar4 = cd2Var.d0;
            if (hodVar4 != null) {
            }
            hodVar5 = cd2Var.e0;
            if (hodVar5 != null) {
            }
            if (cd2Var.e0 != null) {
                cd2Var.e0.setVisibility(0);
            }
            hodVar6 = cd2Var.d0;
            if (hodVar6 != null) {
            }
        }
        if (cd2Var.H0 != null) {
            hod hodVar28 = new hod(context2);
            cd2Var.p0 = hodVar28;
            e4a L02 = ord.L0(false);
            int i12 = ord.c6;
            qsd.Q(hodVar28, L02, msdVar, qsd.M(i12));
            cd2Var.p0.setPrioritizeTitleOverValue(true);
            cd2Var.W.addView(cd2Var.p0, tzg.o(-1, i2));
            final byte b22 = 8;
            cd2Var.p0.setOnClickListener(new View.OnClickListener(cd2Var) { // from class: oc2
                public final /* synthetic */ cd2 b;

                {
                    this.b = cd2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b32 = b22;
                    oz5 oz5Var = null;
                    byte b42 = 4;
                    cd2 cd2Var3 = this.b;
                    switch (b32) {
                        case 0:
                            Bundle i92 = de9.i(9, "chatMode");
                            i92.putLong("chat_id", cd2Var3.A0);
                            i92.putLong("welcome_messages_chat_id", cd2Var3.A0);
                            cd2Var3.presentFragment(new rx1(i92));
                            break;
                        case 1:
                            yc2 yc2Var = cd2Var3.V0;
                            long j32 = cd2Var3.G0;
                            if (!cd2Var3.s.g()) {
                                TLRPC.User b222 = j32 == 0 ? null : cd2Var3.getMessagesController().b2(Long.valueOf(j32));
                                if (b222 == null) {
                                    TLRPC.Chat O0 = cd2Var3.getMessagesController().O0(Long.valueOf(cd2Var3.A0));
                                    TLRPC.ChatPhoto chatPhoto = O0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.s0().U1(null, cd2Var3, null);
                                        TLRPC.ChatPhoto chatPhoto2 = O0.photo;
                                        int i102 = chatPhoto2.dc_id;
                                        if (i102 != 0) {
                                            chatPhoto2.photo_big.dc_id = i102;
                                        }
                                        TLRPC.ChatFull chatFull42 = cd2Var3.C0;
                                        if (chatFull42 != null) {
                                            TLRPC.Photo photo = chatFull42.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                oz5Var = oz5.j(cd2Var3.C0.chat_photo.video_sizes.get(0), cd2Var3.C0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.s0().n1(null, O0.photo.photo_big, null, oz5Var, null, null, null, 0, yc2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = b222.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.s0().U1(null, cd2Var3, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = b222.photo;
                                        int i112 = userProfilePhoto2.dc_id;
                                        if (i112 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i112;
                                        }
                                        PhotoViewer.s0().n1(null, b222.photo.photo_big, null, null, null, null, null, 0, yc2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", cd2Var3.A0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            hk2 hk2Var = new hk2(bundle);
                            hk2Var.J0(cd2Var3.C0);
                            cd2Var3.presentFragment(hk2Var);
                            break;
                        case 3:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", cd2Var3.A0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            hk2 hk2Var2 = new hk2(bundle2);
                            hk2Var2.J0(cd2Var3.C0);
                            cd2Var3.presentFragment(hk2Var2);
                            break;
                        case 4:
                            cd2Var3.presentFragment(new hx0(cd2Var3.A0));
                            break;
                        case 5:
                            cd2Var3.presentFragment(new lj1(-cd2Var3.A0));
                            break;
                        case 6:
                            cd2Var3.presentFragment(new ui1(cd2Var3.B0));
                            break;
                        case 7:
                            cd2Var3.presentFragment(elb.m0(cd2Var3.B0, false));
                            break;
                        case 8:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", cd2Var3.G0);
                            cd2Var3.presentFragment(new uh1(bundle3));
                            break;
                        case 9:
                            cd2Var3.presentFragment(new fc(cd2Var3.G0));
                            break;
                        case 10:
                            g31.u(view.getContext(), "https://t.me/BotFather?start=" + cd2.m0(cd2Var3.H0) + "-intro");
                            break;
                        case 11:
                            g31.u(view.getContext(), "https://t.me/BotFather?start=" + cd2.m0(cd2Var3.H0) + "-commands");
                            break;
                        case 12:
                            cd2Var3.v0();
                            break;
                        case 13:
                            g31.u(view.getContext(), "https://t.me/BotFather?start=" + cd2.m0(cd2Var3.H0));
                            break;
                        case 14:
                            cd2Var3.q0();
                            break;
                        case 15:
                            cd2 cd2Var4 = this.b;
                            dl.r(cd2Var4, false, cd2Var4.B0, null, false, true, true, false, new uc2(cd2Var4, (byte) 5));
                            break;
                        case 16:
                            if (an.L1(cd2Var3)) {
                                xp6 xp6Var = new xp6(4);
                                xp6Var.p0 = -cd2Var3.A0;
                                TLRPC.ChatFull chatFull5 = cd2Var3.C0;
                                if (chatFull5 != null) {
                                    a2c a2cVar = chatFull5.location;
                                    if (a2cVar instanceof b2c) {
                                        xp6Var.L0 = (b2c) a2cVar;
                                    }
                                }
                                xp6Var.P0 = new uc2(cd2Var3, (byte) 7);
                                cd2Var3.presentFragment(xp6Var);
                                break;
                            }
                            break;
                        case 17:
                            long j42 = cd2Var3.A0;
                            hod hodVar72 = cd2Var3.L;
                            qd2 qd2Var = new qd2(j42, hodVar72 != null && hodVar72.getVisibility() == 0);
                            TLRPC.ChatFull chatFull6 = cd2Var3.C0;
                            qd2Var.c0 = chatFull6;
                            if (chatFull6 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    qd2Var.p0 = tL_chatInviteExported;
                                } else {
                                    qd2Var.l0(false);
                                }
                            }
                            cd2Var3.presentFragment(qd2Var);
                            break;
                        case 18:
                            qd2 qd2Var2 = new qd2(cd2Var3.A0, false);
                            qd2Var2.u0 = true;
                            cd2Var3.presentFragment(qd2Var2);
                            break;
                        case 19:
                            long j5 = cd2Var3.A0;
                            le2 le2Var = new le2(null);
                            le2Var.w = new ArrayList();
                            le2Var.S = false;
                            le2Var.T = false;
                            le2Var.I = j5;
                            TLRPC.Chat O02 = le2Var.getMessagesController().O0(Long.valueOf(j5));
                            le2Var.f = O02;
                            le2Var.s = yg2.T(O02) && !le2Var.f.megagroup;
                            le2Var.h = cd2Var3.C0;
                            cd2Var3.presentFragment(le2Var);
                            break;
                        case 20:
                            g09 g09Var = new g09(cd2Var3.A0);
                            g09Var.s = new uc2(cd2Var3, b42);
                            cd2Var3.presentFragment(g09Var);
                            break;
                        case 21:
                            cd2Var3.n0();
                            break;
                        case 22:
                            ho5 ho5Var = new ho5(-cd2Var3.B0.id);
                            ho5Var.c = cd2Var3.Q0;
                            ho5Var.p0 = cd2Var3;
                            cd2Var3.presentFragment(ho5Var);
                            break;
                        case 23:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", cd2Var3.A0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(cd2Var3.N0 || cd2Var3.B0.gigagroup) || yg2.Y(cd2Var3.B0)) ? 3 : 0);
                            hk2 hk2Var3 = new hk2(bundle4);
                            hk2Var3.J0(cd2Var3.C0);
                            cd2Var3.presentFragment(hk2Var3);
                            break;
                        case 24:
                            jx6 jx6Var = new jx6(cd2Var3.A0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = cd2Var3.C0;
                            jx6Var.u0(chatFull7, chatFull7.exported_invite);
                            cd2Var3.presentFragment(jx6Var);
                            break;
                        default:
                            if (!yg2.V(cd2Var3.B0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", cd2Var3.A0);
                                ih2 ih2Var = new ih2(bundle5);
                                TLRPC.ChatFull chatFull8 = cd2Var3.C0;
                                ih2Var.b = chatFull8;
                                if (chatFull8 != null) {
                                    if (ih2Var.a == null) {
                                        ih2Var.a = ih2Var.getMessagesController().O0(Long.valueOf(ih2Var.c));
                                    }
                                    ih2Var.d = new ArrayList();
                                    e2c e2cVar = chatFull8.available_reactions;
                                    if (e2cVar instanceof f2c) {
                                        ih2Var.w = (byte) 0;
                                    } else if (e2cVar instanceof g2c) {
                                        ih2Var.w = (byte) 2;
                                    } else if (e2cVar instanceof h2c) {
                                        h2c h2cVar = (h2c) e2cVar;
                                        while (r9 < h2cVar.reactions.size()) {
                                            if (h2cVar.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                ih2Var.d.add(((TLRPC.TL_reactionEmoji) h2cVar.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        ih2Var.w = (byte) 1;
                                    }
                                }
                                cd2Var3.presentFragment(ih2Var);
                                break;
                            } else {
                                cd2Var3.presentFragment(new nc2(cd2Var3.A0, cd2Var3.C0));
                                break;
                            }
                    }
                }
            });
            cd2Var.E0();
            hod hodVar29 = new hod(context2);
            cd2Var.s0 = hodVar29;
            qsd.Q(hodVar29, ord.L0(false), msdVar, qsd.M(i12));
            cd2Var.s0.s(j0(qo6.L0(2131754331)), "", R.drawable.msg_shareout, true);
            cd2Var.W.addView(cd2Var.s0, tzg.o(-1, i2));
            final byte b23 = 9;
            cd2Var.s0.setOnClickListener(new View.OnClickListener(cd2Var) { // from class: oc2
                public final /* synthetic */ cd2 b;

                {
                    this.b = cd2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b32 = b23;
                    oz5 oz5Var = null;
                    byte b42 = 4;
                    cd2 cd2Var3 = this.b;
                    switch (b32) {
                        case 0:
                            Bundle i92 = de9.i(9, "chatMode");
                            i92.putLong("chat_id", cd2Var3.A0);
                            i92.putLong("welcome_messages_chat_id", cd2Var3.A0);
                            cd2Var3.presentFragment(new rx1(i92));
                            break;
                        case 1:
                            yc2 yc2Var = cd2Var3.V0;
                            long j32 = cd2Var3.G0;
                            if (!cd2Var3.s.g()) {
                                TLRPC.User b222 = j32 == 0 ? null : cd2Var3.getMessagesController().b2(Long.valueOf(j32));
                                if (b222 == null) {
                                    TLRPC.Chat O0 = cd2Var3.getMessagesController().O0(Long.valueOf(cd2Var3.A0));
                                    TLRPC.ChatPhoto chatPhoto = O0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.s0().U1(null, cd2Var3, null);
                                        TLRPC.ChatPhoto chatPhoto2 = O0.photo;
                                        int i102 = chatPhoto2.dc_id;
                                        if (i102 != 0) {
                                            chatPhoto2.photo_big.dc_id = i102;
                                        }
                                        TLRPC.ChatFull chatFull42 = cd2Var3.C0;
                                        if (chatFull42 != null) {
                                            TLRPC.Photo photo = chatFull42.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                oz5Var = oz5.j(cd2Var3.C0.chat_photo.video_sizes.get(0), cd2Var3.C0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.s0().n1(null, O0.photo.photo_big, null, oz5Var, null, null, null, 0, yc2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = b222.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.s0().U1(null, cd2Var3, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = b222.photo;
                                        int i112 = userProfilePhoto2.dc_id;
                                        if (i112 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i112;
                                        }
                                        PhotoViewer.s0().n1(null, b222.photo.photo_big, null, null, null, null, null, 0, yc2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", cd2Var3.A0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            hk2 hk2Var = new hk2(bundle);
                            hk2Var.J0(cd2Var3.C0);
                            cd2Var3.presentFragment(hk2Var);
                            break;
                        case 3:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", cd2Var3.A0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            hk2 hk2Var2 = new hk2(bundle2);
                            hk2Var2.J0(cd2Var3.C0);
                            cd2Var3.presentFragment(hk2Var2);
                            break;
                        case 4:
                            cd2Var3.presentFragment(new hx0(cd2Var3.A0));
                            break;
                        case 5:
                            cd2Var3.presentFragment(new lj1(-cd2Var3.A0));
                            break;
                        case 6:
                            cd2Var3.presentFragment(new ui1(cd2Var3.B0));
                            break;
                        case 7:
                            cd2Var3.presentFragment(elb.m0(cd2Var3.B0, false));
                            break;
                        case 8:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", cd2Var3.G0);
                            cd2Var3.presentFragment(new uh1(bundle3));
                            break;
                        case 9:
                            cd2Var3.presentFragment(new fc(cd2Var3.G0));
                            break;
                        case 10:
                            g31.u(view.getContext(), "https://t.me/BotFather?start=" + cd2.m0(cd2Var3.H0) + "-intro");
                            break;
                        case 11:
                            g31.u(view.getContext(), "https://t.me/BotFather?start=" + cd2.m0(cd2Var3.H0) + "-commands");
                            break;
                        case 12:
                            cd2Var3.v0();
                            break;
                        case 13:
                            g31.u(view.getContext(), "https://t.me/BotFather?start=" + cd2.m0(cd2Var3.H0));
                            break;
                        case 14:
                            cd2Var3.q0();
                            break;
                        case 15:
                            cd2 cd2Var4 = this.b;
                            dl.r(cd2Var4, false, cd2Var4.B0, null, false, true, true, false, new uc2(cd2Var4, (byte) 5));
                            break;
                        case 16:
                            if (an.L1(cd2Var3)) {
                                xp6 xp6Var = new xp6(4);
                                xp6Var.p0 = -cd2Var3.A0;
                                TLRPC.ChatFull chatFull5 = cd2Var3.C0;
                                if (chatFull5 != null) {
                                    a2c a2cVar = chatFull5.location;
                                    if (a2cVar instanceof b2c) {
                                        xp6Var.L0 = (b2c) a2cVar;
                                    }
                                }
                                xp6Var.P0 = new uc2(cd2Var3, (byte) 7);
                                cd2Var3.presentFragment(xp6Var);
                                break;
                            }
                            break;
                        case 17:
                            long j42 = cd2Var3.A0;
                            hod hodVar72 = cd2Var3.L;
                            qd2 qd2Var = new qd2(j42, hodVar72 != null && hodVar72.getVisibility() == 0);
                            TLRPC.ChatFull chatFull6 = cd2Var3.C0;
                            qd2Var.c0 = chatFull6;
                            if (chatFull6 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    qd2Var.p0 = tL_chatInviteExported;
                                } else {
                                    qd2Var.l0(false);
                                }
                            }
                            cd2Var3.presentFragment(qd2Var);
                            break;
                        case 18:
                            qd2 qd2Var2 = new qd2(cd2Var3.A0, false);
                            qd2Var2.u0 = true;
                            cd2Var3.presentFragment(qd2Var2);
                            break;
                        case 19:
                            long j5 = cd2Var3.A0;
                            le2 le2Var = new le2(null);
                            le2Var.w = new ArrayList();
                            le2Var.S = false;
                            le2Var.T = false;
                            le2Var.I = j5;
                            TLRPC.Chat O02 = le2Var.getMessagesController().O0(Long.valueOf(j5));
                            le2Var.f = O02;
                            le2Var.s = yg2.T(O02) && !le2Var.f.megagroup;
                            le2Var.h = cd2Var3.C0;
                            cd2Var3.presentFragment(le2Var);
                            break;
                        case 20:
                            g09 g09Var = new g09(cd2Var3.A0);
                            g09Var.s = new uc2(cd2Var3, b42);
                            cd2Var3.presentFragment(g09Var);
                            break;
                        case 21:
                            cd2Var3.n0();
                            break;
                        case 22:
                            ho5 ho5Var = new ho5(-cd2Var3.B0.id);
                            ho5Var.c = cd2Var3.Q0;
                            ho5Var.p0 = cd2Var3;
                            cd2Var3.presentFragment(ho5Var);
                            break;
                        case 23:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", cd2Var3.A0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(cd2Var3.N0 || cd2Var3.B0.gigagroup) || yg2.Y(cd2Var3.B0)) ? 3 : 0);
                            hk2 hk2Var3 = new hk2(bundle4);
                            hk2Var3.J0(cd2Var3.C0);
                            cd2Var3.presentFragment(hk2Var3);
                            break;
                        case 24:
                            jx6 jx6Var = new jx6(cd2Var3.A0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = cd2Var3.C0;
                            jx6Var.u0(chatFull7, chatFull7.exported_invite);
                            cd2Var3.presentFragment(jx6Var);
                            break;
                        default:
                            if (!yg2.V(cd2Var3.B0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", cd2Var3.A0);
                                ih2 ih2Var = new ih2(bundle5);
                                TLRPC.ChatFull chatFull8 = cd2Var3.C0;
                                ih2Var.b = chatFull8;
                                if (chatFull8 != null) {
                                    if (ih2Var.a == null) {
                                        ih2Var.a = ih2Var.getMessagesController().O0(Long.valueOf(ih2Var.c));
                                    }
                                    ih2Var.d = new ArrayList();
                                    e2c e2cVar = chatFull8.available_reactions;
                                    if (e2cVar instanceof f2c) {
                                        ih2Var.w = (byte) 0;
                                    } else if (e2cVar instanceof g2c) {
                                        ih2Var.w = (byte) 2;
                                    } else if (e2cVar instanceof h2c) {
                                        h2c h2cVar = (h2c) e2cVar;
                                        while (r9 < h2cVar.reactions.size()) {
                                            if (h2cVar.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                ih2Var.d.add(((TLRPC.TL_reactionEmoji) h2cVar.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        ih2Var.w = (byte) 1;
                                    }
                                }
                                cd2Var3.presentFragment(ih2Var);
                                break;
                            } else {
                                cd2Var3.presentFragment(new nc2(cd2Var3.A0, cd2Var3.C0));
                                break;
                            }
                    }
                }
            });
            cd2Var.s0.h(45, cd2Var.I0 == null, false);
            TLRPC.UserFull userFull = cd2Var.I0;
            if (userFull != null) {
                hod hodVar30 = cd2Var.s0;
                if (userFull.starref_program == null) {
                    format = qo6.L0(2131754330);
                    z2 = false;
                } else {
                    z2 = false;
                    format = String.format(Locale.US, "%.1f%%", Float.valueOf(r0.commission_permille / 10.0f));
                }
                hodVar30.w(format, z2);
            }
            if (!cd2Var.getMessagesController().r4.S2.f()) {
                cd2Var.s0.setVisibility(8);
            }
            hod hodVar31 = new hod(context2);
            cd2Var.t0 = hodVar31;
            qsd.Q(hodVar31, ord.L0(false), msdVar, qsd.M(i12));
            cd2Var.t0.o(R.drawable.msg_log, qo6.L0(2131753047), true);
            cd2Var.W.addView(cd2Var.t0, tzg.o(-1, i2));
            final byte b24 = 10;
            cd2Var.t0.setOnClickListener(new View.OnClickListener(cd2Var) { // from class: oc2
                public final /* synthetic */ cd2 b;

                {
                    this.b = cd2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b32 = b24;
                    oz5 oz5Var = null;
                    byte b42 = 4;
                    cd2 cd2Var3 = this.b;
                    switch (b32) {
                        case 0:
                            Bundle i92 = de9.i(9, "chatMode");
                            i92.putLong("chat_id", cd2Var3.A0);
                            i92.putLong("welcome_messages_chat_id", cd2Var3.A0);
                            cd2Var3.presentFragment(new rx1(i92));
                            break;
                        case 1:
                            yc2 yc2Var = cd2Var3.V0;
                            long j32 = cd2Var3.G0;
                            if (!cd2Var3.s.g()) {
                                TLRPC.User b222 = j32 == 0 ? null : cd2Var3.getMessagesController().b2(Long.valueOf(j32));
                                if (b222 == null) {
                                    TLRPC.Chat O0 = cd2Var3.getMessagesController().O0(Long.valueOf(cd2Var3.A0));
                                    TLRPC.ChatPhoto chatPhoto = O0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.s0().U1(null, cd2Var3, null);
                                        TLRPC.ChatPhoto chatPhoto2 = O0.photo;
                                        int i102 = chatPhoto2.dc_id;
                                        if (i102 != 0) {
                                            chatPhoto2.photo_big.dc_id = i102;
                                        }
                                        TLRPC.ChatFull chatFull42 = cd2Var3.C0;
                                        if (chatFull42 != null) {
                                            TLRPC.Photo photo = chatFull42.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                oz5Var = oz5.j(cd2Var3.C0.chat_photo.video_sizes.get(0), cd2Var3.C0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.s0().n1(null, O0.photo.photo_big, null, oz5Var, null, null, null, 0, yc2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = b222.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.s0().U1(null, cd2Var3, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = b222.photo;
                                        int i112 = userProfilePhoto2.dc_id;
                                        if (i112 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i112;
                                        }
                                        PhotoViewer.s0().n1(null, b222.photo.photo_big, null, null, null, null, null, 0, yc2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", cd2Var3.A0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            hk2 hk2Var = new hk2(bundle);
                            hk2Var.J0(cd2Var3.C0);
                            cd2Var3.presentFragment(hk2Var);
                            break;
                        case 3:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", cd2Var3.A0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            hk2 hk2Var2 = new hk2(bundle2);
                            hk2Var2.J0(cd2Var3.C0);
                            cd2Var3.presentFragment(hk2Var2);
                            break;
                        case 4:
                            cd2Var3.presentFragment(new hx0(cd2Var3.A0));
                            break;
                        case 5:
                            cd2Var3.presentFragment(new lj1(-cd2Var3.A0));
                            break;
                        case 6:
                            cd2Var3.presentFragment(new ui1(cd2Var3.B0));
                            break;
                        case 7:
                            cd2Var3.presentFragment(elb.m0(cd2Var3.B0, false));
                            break;
                        case 8:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", cd2Var3.G0);
                            cd2Var3.presentFragment(new uh1(bundle3));
                            break;
                        case 9:
                            cd2Var3.presentFragment(new fc(cd2Var3.G0));
                            break;
                        case 10:
                            g31.u(view.getContext(), "https://t.me/BotFather?start=" + cd2.m0(cd2Var3.H0) + "-intro");
                            break;
                        case 11:
                            g31.u(view.getContext(), "https://t.me/BotFather?start=" + cd2.m0(cd2Var3.H0) + "-commands");
                            break;
                        case 12:
                            cd2Var3.v0();
                            break;
                        case 13:
                            g31.u(view.getContext(), "https://t.me/BotFather?start=" + cd2.m0(cd2Var3.H0));
                            break;
                        case 14:
                            cd2Var3.q0();
                            break;
                        case 15:
                            cd2 cd2Var4 = this.b;
                            dl.r(cd2Var4, false, cd2Var4.B0, null, false, true, true, false, new uc2(cd2Var4, (byte) 5));
                            break;
                        case 16:
                            if (an.L1(cd2Var3)) {
                                xp6 xp6Var = new xp6(4);
                                xp6Var.p0 = -cd2Var3.A0;
                                TLRPC.ChatFull chatFull5 = cd2Var3.C0;
                                if (chatFull5 != null) {
                                    a2c a2cVar = chatFull5.location;
                                    if (a2cVar instanceof b2c) {
                                        xp6Var.L0 = (b2c) a2cVar;
                                    }
                                }
                                xp6Var.P0 = new uc2(cd2Var3, (byte) 7);
                                cd2Var3.presentFragment(xp6Var);
                                break;
                            }
                            break;
                        case 17:
                            long j42 = cd2Var3.A0;
                            hod hodVar72 = cd2Var3.L;
                            qd2 qd2Var = new qd2(j42, hodVar72 != null && hodVar72.getVisibility() == 0);
                            TLRPC.ChatFull chatFull6 = cd2Var3.C0;
                            qd2Var.c0 = chatFull6;
                            if (chatFull6 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    qd2Var.p0 = tL_chatInviteExported;
                                } else {
                                    qd2Var.l0(false);
                                }
                            }
                            cd2Var3.presentFragment(qd2Var);
                            break;
                        case 18:
                            qd2 qd2Var2 = new qd2(cd2Var3.A0, false);
                            qd2Var2.u0 = true;
                            cd2Var3.presentFragment(qd2Var2);
                            break;
                        case 19:
                            long j5 = cd2Var3.A0;
                            le2 le2Var = new le2(null);
                            le2Var.w = new ArrayList();
                            le2Var.S = false;
                            le2Var.T = false;
                            le2Var.I = j5;
                            TLRPC.Chat O02 = le2Var.getMessagesController().O0(Long.valueOf(j5));
                            le2Var.f = O02;
                            le2Var.s = yg2.T(O02) && !le2Var.f.megagroup;
                            le2Var.h = cd2Var3.C0;
                            cd2Var3.presentFragment(le2Var);
                            break;
                        case 20:
                            g09 g09Var = new g09(cd2Var3.A0);
                            g09Var.s = new uc2(cd2Var3, b42);
                            cd2Var3.presentFragment(g09Var);
                            break;
                        case 21:
                            cd2Var3.n0();
                            break;
                        case 22:
                            ho5 ho5Var = new ho5(-cd2Var3.B0.id);
                            ho5Var.c = cd2Var3.Q0;
                            ho5Var.p0 = cd2Var3;
                            cd2Var3.presentFragment(ho5Var);
                            break;
                        case 23:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", cd2Var3.A0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(cd2Var3.N0 || cd2Var3.B0.gigagroup) || yg2.Y(cd2Var3.B0)) ? 3 : 0);
                            hk2 hk2Var3 = new hk2(bundle4);
                            hk2Var3.J0(cd2Var3.C0);
                            cd2Var3.presentFragment(hk2Var3);
                            break;
                        case 24:
                            jx6 jx6Var = new jx6(cd2Var3.A0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = cd2Var3.C0;
                            jx6Var.u0(chatFull7, chatFull7.exported_invite);
                            cd2Var3.presentFragment(jx6Var);
                            break;
                        default:
                            if (!yg2.V(cd2Var3.B0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", cd2Var3.A0);
                                ih2 ih2Var = new ih2(bundle5);
                                TLRPC.ChatFull chatFull8 = cd2Var3.C0;
                                ih2Var.b = chatFull8;
                                if (chatFull8 != null) {
                                    if (ih2Var.a == null) {
                                        ih2Var.a = ih2Var.getMessagesController().O0(Long.valueOf(ih2Var.c));
                                    }
                                    ih2Var.d = new ArrayList();
                                    e2c e2cVar = chatFull8.available_reactions;
                                    if (e2cVar instanceof f2c) {
                                        ih2Var.w = (byte) 0;
                                    } else if (e2cVar instanceof g2c) {
                                        ih2Var.w = (byte) 2;
                                    } else if (e2cVar instanceof h2c) {
                                        h2c h2cVar = (h2c) e2cVar;
                                        while (r9 < h2cVar.reactions.size()) {
                                            if (h2cVar.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                ih2Var.d.add(((TLRPC.TL_reactionEmoji) h2cVar.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        ih2Var.w = (byte) 1;
                                    }
                                }
                                cd2Var3.presentFragment(ih2Var);
                                break;
                            } else {
                                cd2Var3.presentFragment(new nc2(cd2Var3.A0, cd2Var3.C0));
                                break;
                            }
                    }
                }
            });
            hod hodVar32 = new hod(context2);
            cd2Var.u0 = hodVar32;
            qsd.Q(hodVar32, ord.L0(false), msdVar, qsd.M(i12));
            cd2Var.u0.o(R.drawable.msg_media, qo6.L0(2131753048), true);
            cd2Var.W.addView(cd2Var.u0, tzg.o(-1, i2));
            final byte b25 = 11;
            cd2Var.u0.setOnClickListener(new View.OnClickListener(cd2Var) { // from class: oc2
                public final /* synthetic */ cd2 b;

                {
                    this.b = cd2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b32 = b25;
                    oz5 oz5Var = null;
                    byte b42 = 4;
                    cd2 cd2Var3 = this.b;
                    switch (b32) {
                        case 0:
                            Bundle i92 = de9.i(9, "chatMode");
                            i92.putLong("chat_id", cd2Var3.A0);
                            i92.putLong("welcome_messages_chat_id", cd2Var3.A0);
                            cd2Var3.presentFragment(new rx1(i92));
                            break;
                        case 1:
                            yc2 yc2Var = cd2Var3.V0;
                            long j32 = cd2Var3.G0;
                            if (!cd2Var3.s.g()) {
                                TLRPC.User b222 = j32 == 0 ? null : cd2Var3.getMessagesController().b2(Long.valueOf(j32));
                                if (b222 == null) {
                                    TLRPC.Chat O0 = cd2Var3.getMessagesController().O0(Long.valueOf(cd2Var3.A0));
                                    TLRPC.ChatPhoto chatPhoto = O0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.s0().U1(null, cd2Var3, null);
                                        TLRPC.ChatPhoto chatPhoto2 = O0.photo;
                                        int i102 = chatPhoto2.dc_id;
                                        if (i102 != 0) {
                                            chatPhoto2.photo_big.dc_id = i102;
                                        }
                                        TLRPC.ChatFull chatFull42 = cd2Var3.C0;
                                        if (chatFull42 != null) {
                                            TLRPC.Photo photo = chatFull42.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                oz5Var = oz5.j(cd2Var3.C0.chat_photo.video_sizes.get(0), cd2Var3.C0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.s0().n1(null, O0.photo.photo_big, null, oz5Var, null, null, null, 0, yc2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = b222.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.s0().U1(null, cd2Var3, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = b222.photo;
                                        int i112 = userProfilePhoto2.dc_id;
                                        if (i112 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i112;
                                        }
                                        PhotoViewer.s0().n1(null, b222.photo.photo_big, null, null, null, null, null, 0, yc2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", cd2Var3.A0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            hk2 hk2Var = new hk2(bundle);
                            hk2Var.J0(cd2Var3.C0);
                            cd2Var3.presentFragment(hk2Var);
                            break;
                        case 3:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", cd2Var3.A0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            hk2 hk2Var2 = new hk2(bundle2);
                            hk2Var2.J0(cd2Var3.C0);
                            cd2Var3.presentFragment(hk2Var2);
                            break;
                        case 4:
                            cd2Var3.presentFragment(new hx0(cd2Var3.A0));
                            break;
                        case 5:
                            cd2Var3.presentFragment(new lj1(-cd2Var3.A0));
                            break;
                        case 6:
                            cd2Var3.presentFragment(new ui1(cd2Var3.B0));
                            break;
                        case 7:
                            cd2Var3.presentFragment(elb.m0(cd2Var3.B0, false));
                            break;
                        case 8:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", cd2Var3.G0);
                            cd2Var3.presentFragment(new uh1(bundle3));
                            break;
                        case 9:
                            cd2Var3.presentFragment(new fc(cd2Var3.G0));
                            break;
                        case 10:
                            g31.u(view.getContext(), "https://t.me/BotFather?start=" + cd2.m0(cd2Var3.H0) + "-intro");
                            break;
                        case 11:
                            g31.u(view.getContext(), "https://t.me/BotFather?start=" + cd2.m0(cd2Var3.H0) + "-commands");
                            break;
                        case 12:
                            cd2Var3.v0();
                            break;
                        case 13:
                            g31.u(view.getContext(), "https://t.me/BotFather?start=" + cd2.m0(cd2Var3.H0));
                            break;
                        case 14:
                            cd2Var3.q0();
                            break;
                        case 15:
                            cd2 cd2Var4 = this.b;
                            dl.r(cd2Var4, false, cd2Var4.B0, null, false, true, true, false, new uc2(cd2Var4, (byte) 5));
                            break;
                        case 16:
                            if (an.L1(cd2Var3)) {
                                xp6 xp6Var = new xp6(4);
                                xp6Var.p0 = -cd2Var3.A0;
                                TLRPC.ChatFull chatFull5 = cd2Var3.C0;
                                if (chatFull5 != null) {
                                    a2c a2cVar = chatFull5.location;
                                    if (a2cVar instanceof b2c) {
                                        xp6Var.L0 = (b2c) a2cVar;
                                    }
                                }
                                xp6Var.P0 = new uc2(cd2Var3, (byte) 7);
                                cd2Var3.presentFragment(xp6Var);
                                break;
                            }
                            break;
                        case 17:
                            long j42 = cd2Var3.A0;
                            hod hodVar72 = cd2Var3.L;
                            qd2 qd2Var = new qd2(j42, hodVar72 != null && hodVar72.getVisibility() == 0);
                            TLRPC.ChatFull chatFull6 = cd2Var3.C0;
                            qd2Var.c0 = chatFull6;
                            if (chatFull6 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    qd2Var.p0 = tL_chatInviteExported;
                                } else {
                                    qd2Var.l0(false);
                                }
                            }
                            cd2Var3.presentFragment(qd2Var);
                            break;
                        case 18:
                            qd2 qd2Var2 = new qd2(cd2Var3.A0, false);
                            qd2Var2.u0 = true;
                            cd2Var3.presentFragment(qd2Var2);
                            break;
                        case 19:
                            long j5 = cd2Var3.A0;
                            le2 le2Var = new le2(null);
                            le2Var.w = new ArrayList();
                            le2Var.S = false;
                            le2Var.T = false;
                            le2Var.I = j5;
                            TLRPC.Chat O02 = le2Var.getMessagesController().O0(Long.valueOf(j5));
                            le2Var.f = O02;
                            le2Var.s = yg2.T(O02) && !le2Var.f.megagroup;
                            le2Var.h = cd2Var3.C0;
                            cd2Var3.presentFragment(le2Var);
                            break;
                        case 20:
                            g09 g09Var = new g09(cd2Var3.A0);
                            g09Var.s = new uc2(cd2Var3, b42);
                            cd2Var3.presentFragment(g09Var);
                            break;
                        case 21:
                            cd2Var3.n0();
                            break;
                        case 22:
                            ho5 ho5Var = new ho5(-cd2Var3.B0.id);
                            ho5Var.c = cd2Var3.Q0;
                            ho5Var.p0 = cd2Var3;
                            cd2Var3.presentFragment(ho5Var);
                            break;
                        case 23:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", cd2Var3.A0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(cd2Var3.N0 || cd2Var3.B0.gigagroup) || yg2.Y(cd2Var3.B0)) ? 3 : 0);
                            hk2 hk2Var3 = new hk2(bundle4);
                            hk2Var3.J0(cd2Var3.C0);
                            cd2Var3.presentFragment(hk2Var3);
                            break;
                        case 24:
                            jx6 jx6Var = new jx6(cd2Var3.A0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = cd2Var3.C0;
                            jx6Var.u0(chatFull7, chatFull7.exported_invite);
                            cd2Var3.presentFragment(jx6Var);
                            break;
                        default:
                            if (!yg2.V(cd2Var3.B0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", cd2Var3.A0);
                                ih2 ih2Var = new ih2(bundle5);
                                TLRPC.ChatFull chatFull8 = cd2Var3.C0;
                                ih2Var.b = chatFull8;
                                if (chatFull8 != null) {
                                    if (ih2Var.a == null) {
                                        ih2Var.a = ih2Var.getMessagesController().O0(Long.valueOf(ih2Var.c));
                                    }
                                    ih2Var.d = new ArrayList();
                                    e2c e2cVar = chatFull8.available_reactions;
                                    if (e2cVar instanceof f2c) {
                                        ih2Var.w = (byte) 0;
                                    } else if (e2cVar instanceof g2c) {
                                        ih2Var.w = (byte) 2;
                                    } else if (e2cVar instanceof h2c) {
                                        h2c h2cVar = (h2c) e2cVar;
                                        while (r9 < h2cVar.reactions.size()) {
                                            if (h2cVar.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                ih2Var.d.add(((TLRPC.TL_reactionEmoji) h2cVar.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        ih2Var.w = (byte) 1;
                                    }
                                }
                                cd2Var3.presentFragment(ih2Var);
                                break;
                            } else {
                                cd2Var3.presentFragment(new nc2(cd2Var3.A0, cd2Var3.C0));
                                break;
                            }
                    }
                }
            });
            hod hodVar33 = new hod(context2);
            cd2Var.v0 = hodVar33;
            qsd.Q(hodVar33, ord.L0(false), msdVar, qsd.M(i12));
            cd2Var.v0.o(R.drawable.msg_bot, qo6.L0(2131753056), true);
            cd2Var.W.addView(cd2Var.v0, tzg.o(-1, i2));
            final byte b26 = 13;
            cd2Var.v0.setOnClickListener(new View.OnClickListener(cd2Var) { // from class: oc2
                public final /* synthetic */ cd2 b;

                {
                    this.b = cd2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b32 = b26;
                    oz5 oz5Var = null;
                    byte b42 = 4;
                    cd2 cd2Var3 = this.b;
                    switch (b32) {
                        case 0:
                            Bundle i92 = de9.i(9, "chatMode");
                            i92.putLong("chat_id", cd2Var3.A0);
                            i92.putLong("welcome_messages_chat_id", cd2Var3.A0);
                            cd2Var3.presentFragment(new rx1(i92));
                            break;
                        case 1:
                            yc2 yc2Var = cd2Var3.V0;
                            long j32 = cd2Var3.G0;
                            if (!cd2Var3.s.g()) {
                                TLRPC.User b222 = j32 == 0 ? null : cd2Var3.getMessagesController().b2(Long.valueOf(j32));
                                if (b222 == null) {
                                    TLRPC.Chat O0 = cd2Var3.getMessagesController().O0(Long.valueOf(cd2Var3.A0));
                                    TLRPC.ChatPhoto chatPhoto = O0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.s0().U1(null, cd2Var3, null);
                                        TLRPC.ChatPhoto chatPhoto2 = O0.photo;
                                        int i102 = chatPhoto2.dc_id;
                                        if (i102 != 0) {
                                            chatPhoto2.photo_big.dc_id = i102;
                                        }
                                        TLRPC.ChatFull chatFull42 = cd2Var3.C0;
                                        if (chatFull42 != null) {
                                            TLRPC.Photo photo = chatFull42.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                oz5Var = oz5.j(cd2Var3.C0.chat_photo.video_sizes.get(0), cd2Var3.C0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.s0().n1(null, O0.photo.photo_big, null, oz5Var, null, null, null, 0, yc2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = b222.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.s0().U1(null, cd2Var3, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = b222.photo;
                                        int i112 = userProfilePhoto2.dc_id;
                                        if (i112 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i112;
                                        }
                                        PhotoViewer.s0().n1(null, b222.photo.photo_big, null, null, null, null, null, 0, yc2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", cd2Var3.A0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            hk2 hk2Var = new hk2(bundle);
                            hk2Var.J0(cd2Var3.C0);
                            cd2Var3.presentFragment(hk2Var);
                            break;
                        case 3:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", cd2Var3.A0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            hk2 hk2Var2 = new hk2(bundle2);
                            hk2Var2.J0(cd2Var3.C0);
                            cd2Var3.presentFragment(hk2Var2);
                            break;
                        case 4:
                            cd2Var3.presentFragment(new hx0(cd2Var3.A0));
                            break;
                        case 5:
                            cd2Var3.presentFragment(new lj1(-cd2Var3.A0));
                            break;
                        case 6:
                            cd2Var3.presentFragment(new ui1(cd2Var3.B0));
                            break;
                        case 7:
                            cd2Var3.presentFragment(elb.m0(cd2Var3.B0, false));
                            break;
                        case 8:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", cd2Var3.G0);
                            cd2Var3.presentFragment(new uh1(bundle3));
                            break;
                        case 9:
                            cd2Var3.presentFragment(new fc(cd2Var3.G0));
                            break;
                        case 10:
                            g31.u(view.getContext(), "https://t.me/BotFather?start=" + cd2.m0(cd2Var3.H0) + "-intro");
                            break;
                        case 11:
                            g31.u(view.getContext(), "https://t.me/BotFather?start=" + cd2.m0(cd2Var3.H0) + "-commands");
                            break;
                        case 12:
                            cd2Var3.v0();
                            break;
                        case 13:
                            g31.u(view.getContext(), "https://t.me/BotFather?start=" + cd2.m0(cd2Var3.H0));
                            break;
                        case 14:
                            cd2Var3.q0();
                            break;
                        case 15:
                            cd2 cd2Var4 = this.b;
                            dl.r(cd2Var4, false, cd2Var4.B0, null, false, true, true, false, new uc2(cd2Var4, (byte) 5));
                            break;
                        case 16:
                            if (an.L1(cd2Var3)) {
                                xp6 xp6Var = new xp6(4);
                                xp6Var.p0 = -cd2Var3.A0;
                                TLRPC.ChatFull chatFull5 = cd2Var3.C0;
                                if (chatFull5 != null) {
                                    a2c a2cVar = chatFull5.location;
                                    if (a2cVar instanceof b2c) {
                                        xp6Var.L0 = (b2c) a2cVar;
                                    }
                                }
                                xp6Var.P0 = new uc2(cd2Var3, (byte) 7);
                                cd2Var3.presentFragment(xp6Var);
                                break;
                            }
                            break;
                        case 17:
                            long j42 = cd2Var3.A0;
                            hod hodVar72 = cd2Var3.L;
                            qd2 qd2Var = new qd2(j42, hodVar72 != null && hodVar72.getVisibility() == 0);
                            TLRPC.ChatFull chatFull6 = cd2Var3.C0;
                            qd2Var.c0 = chatFull6;
                            if (chatFull6 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    qd2Var.p0 = tL_chatInviteExported;
                                } else {
                                    qd2Var.l0(false);
                                }
                            }
                            cd2Var3.presentFragment(qd2Var);
                            break;
                        case 18:
                            qd2 qd2Var2 = new qd2(cd2Var3.A0, false);
                            qd2Var2.u0 = true;
                            cd2Var3.presentFragment(qd2Var2);
                            break;
                        case 19:
                            long j5 = cd2Var3.A0;
                            le2 le2Var = new le2(null);
                            le2Var.w = new ArrayList();
                            le2Var.S = false;
                            le2Var.T = false;
                            le2Var.I = j5;
                            TLRPC.Chat O02 = le2Var.getMessagesController().O0(Long.valueOf(j5));
                            le2Var.f = O02;
                            le2Var.s = yg2.T(O02) && !le2Var.f.megagroup;
                            le2Var.h = cd2Var3.C0;
                            cd2Var3.presentFragment(le2Var);
                            break;
                        case 20:
                            g09 g09Var = new g09(cd2Var3.A0);
                            g09Var.s = new uc2(cd2Var3, b42);
                            cd2Var3.presentFragment(g09Var);
                            break;
                        case 21:
                            cd2Var3.n0();
                            break;
                        case 22:
                            ho5 ho5Var = new ho5(-cd2Var3.B0.id);
                            ho5Var.c = cd2Var3.Q0;
                            ho5Var.p0 = cd2Var3;
                            cd2Var3.presentFragment(ho5Var);
                            break;
                        case 23:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", cd2Var3.A0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(cd2Var3.N0 || cd2Var3.B0.gigagroup) || yg2.Y(cd2Var3.B0)) ? 3 : 0);
                            hk2 hk2Var3 = new hk2(bundle4);
                            hk2Var3.J0(cd2Var3.C0);
                            cd2Var3.presentFragment(hk2Var3);
                            break;
                        case 24:
                            jx6 jx6Var = new jx6(cd2Var3.A0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = cd2Var3.C0;
                            jx6Var.u0(chatFull7, chatFull7.exported_invite);
                            cd2Var3.presentFragment(jx6Var);
                            break;
                        default:
                            if (!yg2.V(cd2Var3.B0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", cd2Var3.A0);
                                ih2 ih2Var = new ih2(bundle5);
                                TLRPC.ChatFull chatFull8 = cd2Var3.C0;
                                ih2Var.b = chatFull8;
                                if (chatFull8 != null) {
                                    if (ih2Var.a == null) {
                                        ih2Var.a = ih2Var.getMessagesController().O0(Long.valueOf(ih2Var.c));
                                    }
                                    ih2Var.d = new ArrayList();
                                    e2c e2cVar = chatFull8.available_reactions;
                                    if (e2cVar instanceof f2c) {
                                        ih2Var.w = (byte) 0;
                                    } else if (e2cVar instanceof g2c) {
                                        ih2Var.w = (byte) 2;
                                    } else if (e2cVar instanceof h2c) {
                                        h2c h2cVar = (h2c) e2cVar;
                                        while (r9 < h2cVar.reactions.size()) {
                                            if (h2cVar.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                ih2Var.d.add(((TLRPC.TL_reactionEmoji) h2cVar.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        ih2Var.w = (byte) 1;
                                    }
                                }
                                cd2Var3.presentFragment(ih2Var);
                                break;
                            } else {
                                cd2Var3.presentFragment(new nc2(cd2Var3.A0, cd2Var3.C0));
                                break;
                            }
                    }
                }
            });
        }
        TLRPC.Chat chat7 = cd2Var.B0;
        final byte b27 = 14;
        if (chat7 != null) {
            if (!yg2.N(chat7)) {
                cd2Var.W.setVisibility(8);
                cd2Var.K.setVisibility(8);
            }
            t1Var.addView(new iva(context2), tzg.o(-1, i2));
        } else if (cd2Var.H0 != null) {
            cd2Var.w0 = new xod(12, cd2Var.resourceProvider, context2);
            String L03 = qo6.L0(2131752998);
            SpannableString valueOf = SpannableString.valueOf(L03);
            int indexOf = L03.indexOf("@BotFather");
            if (indexOf != -1) {
                valueOf.setSpan(new bd2((byte) 0), indexOf, indexOf + 10, 33);
            }
            cd2Var.w0.setText(valueOf);
            t1Var.addView(cd2Var.w0, tzg.o(-1, i2));
            hod hodVar34 = new hod(context2);
            cd2Var.y0 = hodVar34;
            e4a L04 = ord.L0(true);
            msd M = qsd.M(i);
            int i13 = ord.c6;
            qsd.Q(hodVar34, L04, M, qsd.M(i13));
            cd2Var.y0.o(R.drawable.menu_factcheck, qo6.L0(2131752872), false);
            hod hodVar35 = cd2Var.y0;
            int i14 = ord.k6;
            hodVar35.g(i14, i14);
            t1Var.addView(cd2Var.y0, tzg.o(-1, i2));
            cd2Var.y0.setOnClickListener(new View.OnClickListener(cd2Var) { // from class: oc2
                public final /* synthetic */ cd2 b;

                {
                    this.b = cd2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b32 = b27;
                    oz5 oz5Var = null;
                    byte b42 = 4;
                    cd2 cd2Var3 = this.b;
                    switch (b32) {
                        case 0:
                            Bundle i92 = de9.i(9, "chatMode");
                            i92.putLong("chat_id", cd2Var3.A0);
                            i92.putLong("welcome_messages_chat_id", cd2Var3.A0);
                            cd2Var3.presentFragment(new rx1(i92));
                            break;
                        case 1:
                            yc2 yc2Var = cd2Var3.V0;
                            long j32 = cd2Var3.G0;
                            if (!cd2Var3.s.g()) {
                                TLRPC.User b222 = j32 == 0 ? null : cd2Var3.getMessagesController().b2(Long.valueOf(j32));
                                if (b222 == null) {
                                    TLRPC.Chat O0 = cd2Var3.getMessagesController().O0(Long.valueOf(cd2Var3.A0));
                                    TLRPC.ChatPhoto chatPhoto = O0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.s0().U1(null, cd2Var3, null);
                                        TLRPC.ChatPhoto chatPhoto2 = O0.photo;
                                        int i102 = chatPhoto2.dc_id;
                                        if (i102 != 0) {
                                            chatPhoto2.photo_big.dc_id = i102;
                                        }
                                        TLRPC.ChatFull chatFull42 = cd2Var3.C0;
                                        if (chatFull42 != null) {
                                            TLRPC.Photo photo = chatFull42.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                oz5Var = oz5.j(cd2Var3.C0.chat_photo.video_sizes.get(0), cd2Var3.C0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.s0().n1(null, O0.photo.photo_big, null, oz5Var, null, null, null, 0, yc2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = b222.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.s0().U1(null, cd2Var3, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = b222.photo;
                                        int i112 = userProfilePhoto2.dc_id;
                                        if (i112 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i112;
                                        }
                                        PhotoViewer.s0().n1(null, b222.photo.photo_big, null, null, null, null, null, 0, yc2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", cd2Var3.A0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            hk2 hk2Var = new hk2(bundle);
                            hk2Var.J0(cd2Var3.C0);
                            cd2Var3.presentFragment(hk2Var);
                            break;
                        case 3:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", cd2Var3.A0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            hk2 hk2Var2 = new hk2(bundle2);
                            hk2Var2.J0(cd2Var3.C0);
                            cd2Var3.presentFragment(hk2Var2);
                            break;
                        case 4:
                            cd2Var3.presentFragment(new hx0(cd2Var3.A0));
                            break;
                        case 5:
                            cd2Var3.presentFragment(new lj1(-cd2Var3.A0));
                            break;
                        case 6:
                            cd2Var3.presentFragment(new ui1(cd2Var3.B0));
                            break;
                        case 7:
                            cd2Var3.presentFragment(elb.m0(cd2Var3.B0, false));
                            break;
                        case 8:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", cd2Var3.G0);
                            cd2Var3.presentFragment(new uh1(bundle3));
                            break;
                        case 9:
                            cd2Var3.presentFragment(new fc(cd2Var3.G0));
                            break;
                        case 10:
                            g31.u(view.getContext(), "https://t.me/BotFather?start=" + cd2.m0(cd2Var3.H0) + "-intro");
                            break;
                        case 11:
                            g31.u(view.getContext(), "https://t.me/BotFather?start=" + cd2.m0(cd2Var3.H0) + "-commands");
                            break;
                        case 12:
                            cd2Var3.v0();
                            break;
                        case 13:
                            g31.u(view.getContext(), "https://t.me/BotFather?start=" + cd2.m0(cd2Var3.H0));
                            break;
                        case 14:
                            cd2Var3.q0();
                            break;
                        case 15:
                            cd2 cd2Var4 = this.b;
                            dl.r(cd2Var4, false, cd2Var4.B0, null, false, true, true, false, new uc2(cd2Var4, (byte) 5));
                            break;
                        case 16:
                            if (an.L1(cd2Var3)) {
                                xp6 xp6Var = new xp6(4);
                                xp6Var.p0 = -cd2Var3.A0;
                                TLRPC.ChatFull chatFull5 = cd2Var3.C0;
                                if (chatFull5 != null) {
                                    a2c a2cVar = chatFull5.location;
                                    if (a2cVar instanceof b2c) {
                                        xp6Var.L0 = (b2c) a2cVar;
                                    }
                                }
                                xp6Var.P0 = new uc2(cd2Var3, (byte) 7);
                                cd2Var3.presentFragment(xp6Var);
                                break;
                            }
                            break;
                        case 17:
                            long j42 = cd2Var3.A0;
                            hod hodVar72 = cd2Var3.L;
                            qd2 qd2Var = new qd2(j42, hodVar72 != null && hodVar72.getVisibility() == 0);
                            TLRPC.ChatFull chatFull6 = cd2Var3.C0;
                            qd2Var.c0 = chatFull6;
                            if (chatFull6 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    qd2Var.p0 = tL_chatInviteExported;
                                } else {
                                    qd2Var.l0(false);
                                }
                            }
                            cd2Var3.presentFragment(qd2Var);
                            break;
                        case 18:
                            qd2 qd2Var2 = new qd2(cd2Var3.A0, false);
                            qd2Var2.u0 = true;
                            cd2Var3.presentFragment(qd2Var2);
                            break;
                        case 19:
                            long j5 = cd2Var3.A0;
                            le2 le2Var = new le2(null);
                            le2Var.w = new ArrayList();
                            le2Var.S = false;
                            le2Var.T = false;
                            le2Var.I = j5;
                            TLRPC.Chat O02 = le2Var.getMessagesController().O0(Long.valueOf(j5));
                            le2Var.f = O02;
                            le2Var.s = yg2.T(O02) && !le2Var.f.megagroup;
                            le2Var.h = cd2Var3.C0;
                            cd2Var3.presentFragment(le2Var);
                            break;
                        case 20:
                            g09 g09Var = new g09(cd2Var3.A0);
                            g09Var.s = new uc2(cd2Var3, b42);
                            cd2Var3.presentFragment(g09Var);
                            break;
                        case 21:
                            cd2Var3.n0();
                            break;
                        case 22:
                            ho5 ho5Var = new ho5(-cd2Var3.B0.id);
                            ho5Var.c = cd2Var3.Q0;
                            ho5Var.p0 = cd2Var3;
                            cd2Var3.presentFragment(ho5Var);
                            break;
                        case 23:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", cd2Var3.A0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(cd2Var3.N0 || cd2Var3.B0.gigagroup) || yg2.Y(cd2Var3.B0)) ? 3 : 0);
                            hk2 hk2Var3 = new hk2(bundle4);
                            hk2Var3.J0(cd2Var3.C0);
                            cd2Var3.presentFragment(hk2Var3);
                            break;
                        case 24:
                            jx6 jx6Var = new jx6(cd2Var3.A0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = cd2Var3.C0;
                            jx6Var.u0(chatFull7, chatFull7.exported_invite);
                            cd2Var3.presentFragment(jx6Var);
                            break;
                        default:
                            if (!yg2.V(cd2Var3.B0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", cd2Var3.A0);
                                ih2 ih2Var = new ih2(bundle5);
                                TLRPC.ChatFull chatFull8 = cd2Var3.C0;
                                ih2Var.b = chatFull8;
                                if (chatFull8 != null) {
                                    if (ih2Var.a == null) {
                                        ih2Var.a = ih2Var.getMessagesController().O0(Long.valueOf(ih2Var.c));
                                    }
                                    ih2Var.d = new ArrayList();
                                    e2c e2cVar = chatFull8.available_reactions;
                                    if (e2cVar instanceof f2c) {
                                        ih2Var.w = (byte) 0;
                                    } else if (e2cVar instanceof g2c) {
                                        ih2Var.w = (byte) 2;
                                    } else if (e2cVar instanceof h2c) {
                                        h2c h2cVar = (h2c) e2cVar;
                                        while (r9 < h2cVar.reactions.size()) {
                                            if (h2cVar.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                ih2Var.d.add(((TLRPC.TL_reactionEmoji) h2cVar.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        ih2Var.w = (byte) 1;
                                    }
                                }
                                cd2Var3.presentFragment(ih2Var);
                                break;
                            } else {
                                cd2Var3.presentFragment(new nc2(cd2Var3.A0, cd2Var3.C0));
                                break;
                            }
                    }
                }
            });
            xod xodVar2 = new xod(12, cd2Var.resourceProvider, context2);
            cd2Var.x0 = xodVar2;
            xodVar2.setFixedSize(12);
            t1Var.addView(cd2Var.x0, tzg.o(-1, i2));
            hod hodVar36 = cd2Var.y0;
            TLRPC.UserFull userFull2 = cd2Var.I0;
            hodVar36.setVisibility((userFull2 == null || (botInfo2 = userFull2.bot_info) == null || botInfo2.verifier_settings == null) ? 8 : 0);
            xod xodVar3 = cd2Var.x0;
            TLRPC.UserFull userFull3 = cd2Var.I0;
            xodVar3.setVisibility((userFull3 == null || (botInfo = userFull3.bot_info) == null || botInfo.verifier_settings == null) ? 8 : 0);
            TLRPC.User user2 = cd2Var.H0;
            if (user2.bot && user2.bot_can_edit) {
                LinearLayout linearLayout7 = new LinearLayout(context2);
                cd2Var.X = linearLayout7;
                linearLayout7.setOrientation(1);
                t1Var.addView(cd2Var.X, tzg.o(-1, i2));
                or5 or5Var = new or5(context2);
                or5Var.setText(qo6.L0(2131753067));
                cd2Var.X.addView(or5Var, tzg.o(-1, i2));
                hod hodVar37 = new hod(context2);
                cd2Var.q0 = hodVar37;
                qsd.Q(hodVar37, ord.L0(false), msdVar, qsd.M(i13));
                cd2Var.q0.setPrioritizeTitleOverValue(true);
                cd2Var.X.addView(cd2Var.q0, tzg.o(-1, i2));
                final bw0 g = bw0.g(cd2Var.currentAccount);
                final byte b28 = 0;
                cd2Var.q0.setOnClickListener(new View.OnClickListener(cd2Var) { // from class: qc2
                    public final /* synthetic */ cd2 b;

                    {
                        this.b = cd2Var;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b29 = b28;
                        bw0 bw0Var = g;
                        cd2 cd2Var3 = this.b;
                        switch (b29) {
                            case 0:
                                long j5 = cd2Var3.G0;
                                if (bw0Var.h(j5, false) != null) {
                                    cd2Var3.presentFragment(new rv0(1, j5));
                                    break;
                                }
                                break;
                            default:
                                long j6 = cd2Var3.G0;
                                if (bw0Var.h(j6, false) != null) {
                                    cd2Var3.presentFragment(new rv0(0, j6));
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
                            spannableStringBuilder.append((CharSequence) "TON ").append((CharSequence) an.p0((int) d, 0));
                        } else {
                            DecimalFormatSymbols decimalFormatSymbols = new DecimalFormatSymbols(Locale.US);
                            decimalFormatSymbols.setDecimalSeparator('.');
                            i4 = i13;
                            DecimalFormat decimalFormat = new DecimalFormat("#.##", decimalFormatSymbols);
                            decimalFormat.setMinimumFractionDigits(2);
                            decimalFormat.setMaximumFractionDigits(3);
                            decimalFormat.setGroupingUsed(false);
                            spannableStringBuilder.append((CharSequence) "TON ").append((CharSequence) decimalFormat.format(d));
                            cd2Var.q0.s(qo6.L0(2131753065), spannableStringBuilder, R.drawable.outline_gram_24, true);
                        }
                    }
                    i4 = i13;
                    cd2Var.q0.s(qo6.L0(2131753065), spannableStringBuilder, R.drawable.outline_gram_24, true);
                } else {
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("x");
                    spannableStringBuilder2.setSpan(new zn6(an.M(30.0f), cd2Var.q0.c), 0, spannableStringBuilder2.length(), 33);
                    cd2Var.q0.s(qo6.L0(2131753065), spannableStringBuilder2, R.drawable.outline_gram_24, false);
                    i4 = i13;
                }
                cd2Var.q0.setVisibility(g.b(j3) ? 0 : 8);
                hod hodVar38 = new hod(context2);
                cd2Var.r0 = hodVar38;
                qsd.Q(hodVar38, ord.L0(false), null, qsd.M(i4));
                final byte b29 = 1;
                cd2Var.r0.setPrioritizeTitleOverValue(true);
                cd2Var.X.addView(cd2Var.r0, tzg.o(-1, -2));
                cd2Var.r0.setOnClickListener(new View.OnClickListener(cd2Var) { // from class: qc2
                    public final /* synthetic */ cd2 b;

                    {
                        this.b = cd2Var;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b292 = b29;
                        bw0 bw0Var = g;
                        cd2 cd2Var3 = this.b;
                        switch (b292) {
                            case 0:
                                long j5 = cd2Var3.G0;
                                if (bw0Var.h(j5, false) != null) {
                                    cd2Var3.presentFragment(new rv0(1, j5));
                                    break;
                                }
                                break;
                            default:
                                long j6 = cd2Var3.G0;
                                if (bw0Var.h(j6, false) != null) {
                                    cd2Var3.presentFragment(new rv0(0, j6));
                                    break;
                                }
                                break;
                        }
                    }
                });
                if (g.h(j3, false) != null) {
                    hod hodVar39 = cd2Var.r0;
                    String L05 = qo6.L0(2131753066);
                    if (g.c(j3).amount <= 0) {
                        j1 = "";
                        z = false;
                    } else {
                        z = false;
                        j1 = wib.j1(false, TextUtils.concat("XTR", wib.Q0(g.c(j3), 0.85f, ' ')), 0.85f, null);
                    }
                    hodVar39.s(L05, j1, R.drawable.menu_premium_main, z);
                } else {
                    SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder("x");
                    spannableStringBuilder3.setSpan(new zn6(an.M(30.0f), cd2Var.r0.c), 0, spannableStringBuilder3.length(), 33);
                    cd2Var.r0.s(qo6.L0(2131753066), spannableStringBuilder3, R.drawable.menu_premium_main, false);
                }
                cd2Var.r0.setVisibility(g.a(j3) ? 0 : 8);
                xod xodVar4 = new xod(12, cd2Var.getResourceProvider(), context2);
                xodVar4.setFixedSize(12);
                num2 = num;
                xodVar4.setTag(R.id.fit_width_tag, num2);
                t1Var.addView(xodVar4, tzg.o(-1, 12));
                cd2Var.X.setVisibility((cd2Var.r0.getVisibility() == 0 || cd2Var.q0.getVisibility() == 0) ? 0 : 8);
                chat = cd2Var.B0;
                if ((chat == null && chat.creator) || ((user = cd2Var.H0) != null && user.bot && user.bot_can_edit)) {
                    if (chat != null) {
                        j = chat.linked_community_id;
                        j2 = -chat.id;
                    } else {
                        TLRPC.User user3 = cd2Var.H0;
                        j = user3.linked_community_id;
                        j2 = user3.id;
                    }
                    final long j5 = j2;
                    final long j6 = j;
                    final boolean z10 = cd2Var.H0 != null;
                    if (j6 != 0) {
                        ks2 ks2Var = new ks2(context2, cd2Var.resourceProvider);
                        cd2Var.l0 = ks2Var;
                        ks2Var.a(cd2Var.currentAccount, cd2Var.getMessagesController().O0(Long.valueOf(j6)));
                        ks2 ks2Var2 = cd2Var.l0;
                        final byte b30 = 0;
                        e4a L06 = ord.L0(false);
                        int i16 = ord.c6;
                        qsd.Q(ks2Var2, L06, null, qsd.M(i16));
                        cd2Var.l0.setOnClickListener(new View.OnClickListener(cd2Var) { // from class: rc2
                            public final /* synthetic */ cd2 b;

                            {
                                this.b = cd2Var;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                switch (b30) {
                                    case 0:
                                        cd2 cd2Var3 = this.b;
                                        kq7 messagesController = cd2Var3.getMessagesController();
                                        long j7 = j6;
                                        if (!yg2.N(messagesController.O0(Long.valueOf(j7)))) {
                                            cd2Var3.showDialog(new it2(cd2Var3, j7, null, null));
                                            break;
                                        } else {
                                            cd2Var3.presentFragment(new is2(qz6.j(j7, "community_id")));
                                            break;
                                        }
                                    default:
                                        this.b.presentFragment(new bs2(qz6.j(j6, "dialog_id")));
                                        break;
                                }
                            }
                        });
                        t1Var.addView(cd2Var.l0, tzg.o(-1, -2));
                        hod hodVar40 = new hod(context2);
                        cd2Var.n0 = hodVar40;
                        hodVar40.o(R.drawable.outline_community_remove_24, qo6.L0(z10 ? 2131751807 : cd2Var.N0 ? 2131751806 : 2131751805), false);
                        hod hodVar41 = cd2Var.n0;
                        int i17 = ord.j7;
                        hodVar41.g(i17, i17);
                        qsd.Q(cd2Var.n0, ord.L0(false), null, qsd.M(i16));
                        cd2Var2 = cd2Var;
                        cd2Var.n0.setOnClickListener(new View.OnClickListener() { // from class: sc2
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                String M0 = qo6.M0(2131751838, null);
                                cd2 cd2Var3 = cd2.this;
                                dl.s0(cd2Var3, M0, qo6.M0(z10 ? 2131751840 : cd2Var3.N0 ? 2131751839 : 2131751837, null), qo6.M0(2131745885, null), true, new m50(cd2Var3, j5, j6, (byte) 2));
                            }
                        });
                        t1Var.addView(cd2Var2.n0, tzg.o(-1, -2));
                        xod xodVar5 = new xod(12, cd2Var2.getResourceProvider(), context2);
                        cd2Var2.o0 = xodVar5;
                        xodVar5.setFixedSize(14);
                        cd2Var2.o0.setTag(R.id.fit_width_tag, num2);
                        t1Var.addView(cd2Var2.o0, tzg.o(-1, 14));
                    } else {
                        cd2Var2 = cd2Var;
                        hod hodVar42 = new hod(context2);
                        cd2Var2.k0 = hodVar42;
                        hodVar42.g(ord.p6, ord.o6);
                        qsd.V(cd2Var2.k0.getTextView(), ord.Rl);
                        qsd.Q(cd2Var2.k0, ord.L0(false), null, qsd.M(ord.c6));
                        cd2Var2.k0.o(R.drawable.msg_groups, qo6.L0(z10 ? 2131751904 : cd2Var2.N0 ? 2131751902 : 2131751899), false);
                        final byte b31 = 1;
                        cd2Var2.k0.setOnClickListener(new View.OnClickListener(cd2Var2) { // from class: rc2
                            public final /* synthetic */ cd2 b;

                            {
                                this.b = cd2Var2;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                switch (b31) {
                                    case 0:
                                        cd2 cd2Var3 = this.b;
                                        kq7 messagesController = cd2Var3.getMessagesController();
                                        long j7 = j5;
                                        if (!yg2.N(messagesController.O0(Long.valueOf(j7)))) {
                                            cd2Var3.showDialog(new it2(cd2Var3, j7, null, null));
                                            break;
                                        } else {
                                            cd2Var3.presentFragment(new is2(qz6.j(j7, "community_id")));
                                            break;
                                        }
                                    default:
                                        this.b.presentFragment(new bs2(qz6.j(j5, "dialog_id")));
                                        break;
                                }
                            }
                        });
                        xod xodVar6 = new xod(12, cd2Var2.resourceProvider, context2);
                        cd2Var2.m0 = xodVar6;
                        xodVar6.setText(qo6.L0(z10 ? 2131751903 : cd2Var2.N0 ? 2131751901 : 2131751898));
                        t1Var.addView(cd2Var2.k0, tzg.o(-1, -2));
                        t1Var.addView(cd2Var2.m0, tzg.o(-1, -2));
                    }
                } else {
                    cd2Var2 = cd2Var;
                }
                chat2 = cd2Var2.B0;
                if (chat2 != null && chat2.creator) {
                    FrameLayout frameLayout3 = new FrameLayout(context2);
                    cd2Var2.h0 = frameLayout3;
                    t1Var.addView(frameLayout3, tzg.o(-1, -2));
                    fqd fqdVar = new fqd(context2);
                    cd2Var2.i0 = fqdVar;
                    qsd.X(fqdVar.getTextView(), ord.j7, null);
                    qsd.Q(cd2Var2.i0, ord.L0(false), null, qsd.M(ord.c6));
                    if (cd2Var2.H0 == null) {
                        cd2Var2.i0.b(qo6.L0(2131751489), false);
                    } else {
                        boolean z11 = cd2Var2.N0;
                        fqd fqdVar2 = cd2Var2.i0;
                        if (z11) {
                            fqdVar2.b(qo6.L0(2131752355), false);
                        } else {
                            fqdVar2.b(qo6.L0(2131751495), false);
                        }
                    }
                    cd2Var2.h0.addView(cd2Var2.i0, tzg.c(-2.0f, -1));
                    final byte b32 = 15;
                    cd2Var2.i0.setOnClickListener(new View.OnClickListener(cd2Var2) { // from class: oc2
                        public final /* synthetic */ cd2 b;

                        {
                            this.b = cd2Var2;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b322 = b32;
                            oz5 oz5Var = null;
                            byte b42 = 4;
                            cd2 cd2Var3 = this.b;
                            switch (b322) {
                                case 0:
                                    Bundle i92 = de9.i(9, "chatMode");
                                    i92.putLong("chat_id", cd2Var3.A0);
                                    i92.putLong("welcome_messages_chat_id", cd2Var3.A0);
                                    cd2Var3.presentFragment(new rx1(i92));
                                    break;
                                case 1:
                                    yc2 yc2Var = cd2Var3.V0;
                                    long j32 = cd2Var3.G0;
                                    if (!cd2Var3.s.g()) {
                                        TLRPC.User b222 = j32 == 0 ? null : cd2Var3.getMessagesController().b2(Long.valueOf(j32));
                                        if (b222 == null) {
                                            TLRPC.Chat O0 = cd2Var3.getMessagesController().O0(Long.valueOf(cd2Var3.A0));
                                            TLRPC.ChatPhoto chatPhoto = O0.photo;
                                            if (chatPhoto != null && chatPhoto.photo_big != null) {
                                                PhotoViewer.s0().U1(null, cd2Var3, null);
                                                TLRPC.ChatPhoto chatPhoto2 = O0.photo;
                                                int i102 = chatPhoto2.dc_id;
                                                if (i102 != 0) {
                                                    chatPhoto2.photo_big.dc_id = i102;
                                                }
                                                TLRPC.ChatFull chatFull42 = cd2Var3.C0;
                                                if (chatFull42 != null) {
                                                    TLRPC.Photo photo = chatFull42.chat_photo;
                                                    if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                        oz5Var = oz5.j(cd2Var3.C0.chat_photo.video_sizes.get(0), cd2Var3.C0.chat_photo);
                                                    }
                                                }
                                                PhotoViewer.s0().n1(null, O0.photo.photo_big, null, oz5Var, null, null, null, 0, yc2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        } else {
                                            TLRPC.UserProfilePhoto userProfilePhoto = b222.photo;
                                            if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                PhotoViewer.s0().U1(null, cd2Var3, null);
                                                TLRPC.UserProfilePhoto userProfilePhoto2 = b222.photo;
                                                int i112 = userProfilePhoto2.dc_id;
                                                if (i112 != 0) {
                                                    userProfilePhoto2.photo_big.dc_id = i112;
                                                }
                                                PhotoViewer.s0().n1(null, b222.photo.photo_big, null, null, null, null, null, 0, yc2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        }
                                    }
                                    break;
                                case 2:
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("chat_id", cd2Var3.A0);
                                    bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                    hk2 hk2Var = new hk2(bundle);
                                    hk2Var.J0(cd2Var3.C0);
                                    cd2Var3.presentFragment(hk2Var);
                                    break;
                                case 3:
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putLong("chat_id", cd2Var3.A0);
                                    bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                    hk2 hk2Var2 = new hk2(bundle2);
                                    hk2Var2.J0(cd2Var3.C0);
                                    cd2Var3.presentFragment(hk2Var2);
                                    break;
                                case 4:
                                    cd2Var3.presentFragment(new hx0(cd2Var3.A0));
                                    break;
                                case 5:
                                    cd2Var3.presentFragment(new lj1(-cd2Var3.A0));
                                    break;
                                case 6:
                                    cd2Var3.presentFragment(new ui1(cd2Var3.B0));
                                    break;
                                case 7:
                                    cd2Var3.presentFragment(elb.m0(cd2Var3.B0, false));
                                    break;
                                case 8:
                                    Bundle bundle3 = new Bundle();
                                    bundle3.putLong("bot_id", cd2Var3.G0);
                                    cd2Var3.presentFragment(new uh1(bundle3));
                                    break;
                                case 9:
                                    cd2Var3.presentFragment(new fc(cd2Var3.G0));
                                    break;
                                case 10:
                                    g31.u(view.getContext(), "https://t.me/BotFather?start=" + cd2.m0(cd2Var3.H0) + "-intro");
                                    break;
                                case 11:
                                    g31.u(view.getContext(), "https://t.me/BotFather?start=" + cd2.m0(cd2Var3.H0) + "-commands");
                                    break;
                                case 12:
                                    cd2Var3.v0();
                                    break;
                                case 13:
                                    g31.u(view.getContext(), "https://t.me/BotFather?start=" + cd2.m0(cd2Var3.H0));
                                    break;
                                case 14:
                                    cd2Var3.q0();
                                    break;
                                case 15:
                                    cd2 cd2Var4 = this.b;
                                    dl.r(cd2Var4, false, cd2Var4.B0, null, false, true, true, false, new uc2(cd2Var4, (byte) 5));
                                    break;
                                case 16:
                                    if (an.L1(cd2Var3)) {
                                        xp6 xp6Var = new xp6(4);
                                        xp6Var.p0 = -cd2Var3.A0;
                                        TLRPC.ChatFull chatFull5 = cd2Var3.C0;
                                        if (chatFull5 != null) {
                                            a2c a2cVar = chatFull5.location;
                                            if (a2cVar instanceof b2c) {
                                                xp6Var.L0 = (b2c) a2cVar;
                                            }
                                        }
                                        xp6Var.P0 = new uc2(cd2Var3, (byte) 7);
                                        cd2Var3.presentFragment(xp6Var);
                                        break;
                                    }
                                    break;
                                case 17:
                                    long j42 = cd2Var3.A0;
                                    hod hodVar72 = cd2Var3.L;
                                    qd2 qd2Var = new qd2(j42, hodVar72 != null && hodVar72.getVisibility() == 0);
                                    TLRPC.ChatFull chatFull6 = cd2Var3.C0;
                                    qd2Var.c0 = chatFull6;
                                    if (chatFull6 != null) {
                                        TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                        if (tL_chatInviteExported != null) {
                                            qd2Var.p0 = tL_chatInviteExported;
                                        } else {
                                            qd2Var.l0(false);
                                        }
                                    }
                                    cd2Var3.presentFragment(qd2Var);
                                    break;
                                case 18:
                                    qd2 qd2Var2 = new qd2(cd2Var3.A0, false);
                                    qd2Var2.u0 = true;
                                    cd2Var3.presentFragment(qd2Var2);
                                    break;
                                case 19:
                                    long j52 = cd2Var3.A0;
                                    le2 le2Var = new le2(null);
                                    le2Var.w = new ArrayList();
                                    le2Var.S = false;
                                    le2Var.T = false;
                                    le2Var.I = j52;
                                    TLRPC.Chat O02 = le2Var.getMessagesController().O0(Long.valueOf(j52));
                                    le2Var.f = O02;
                                    le2Var.s = yg2.T(O02) && !le2Var.f.megagroup;
                                    le2Var.h = cd2Var3.C0;
                                    cd2Var3.presentFragment(le2Var);
                                    break;
                                case 20:
                                    g09 g09Var = new g09(cd2Var3.A0);
                                    g09Var.s = new uc2(cd2Var3, b42);
                                    cd2Var3.presentFragment(g09Var);
                                    break;
                                case 21:
                                    cd2Var3.n0();
                                    break;
                                case 22:
                                    ho5 ho5Var = new ho5(-cd2Var3.B0.id);
                                    ho5Var.c = cd2Var3.Q0;
                                    ho5Var.p0 = cd2Var3;
                                    cd2Var3.presentFragment(ho5Var);
                                    break;
                                case 23:
                                    Bundle bundle4 = new Bundle();
                                    bundle4.putLong("chat_id", cd2Var3.A0);
                                    bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(cd2Var3.N0 || cd2Var3.B0.gigagroup) || yg2.Y(cd2Var3.B0)) ? 3 : 0);
                                    hk2 hk2Var3 = new hk2(bundle4);
                                    hk2Var3.J0(cd2Var3.C0);
                                    cd2Var3.presentFragment(hk2Var3);
                                    break;
                                case 24:
                                    jx6 jx6Var = new jx6(cd2Var3.A0, 0, 0L);
                                    TLRPC.ChatFull chatFull7 = cd2Var3.C0;
                                    jx6Var.u0(chatFull7, chatFull7.exported_invite);
                                    cd2Var3.presentFragment(jx6Var);
                                    break;
                                default:
                                    if (!yg2.V(cd2Var3.B0)) {
                                        Bundle bundle5 = new Bundle();
                                        bundle5.putLong("chat_id", cd2Var3.A0);
                                        ih2 ih2Var = new ih2(bundle5);
                                        TLRPC.ChatFull chatFull8 = cd2Var3.C0;
                                        ih2Var.b = chatFull8;
                                        if (chatFull8 != null) {
                                            if (ih2Var.a == null) {
                                                ih2Var.a = ih2Var.getMessagesController().O0(Long.valueOf(ih2Var.c));
                                            }
                                            ih2Var.d = new ArrayList();
                                            e2c e2cVar = chatFull8.available_reactions;
                                            if (e2cVar instanceof f2c) {
                                                ih2Var.w = (byte) 0;
                                            } else if (e2cVar instanceof g2c) {
                                                ih2Var.w = (byte) 2;
                                            } else if (e2cVar instanceof h2c) {
                                                h2c h2cVar = (h2c) e2cVar;
                                                while (r9 < h2cVar.reactions.size()) {
                                                    if (h2cVar.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                        ih2Var.d.add(((TLRPC.TL_reactionEmoji) h2cVar.reactions.get(r9)).emoticon);
                                                    }
                                                    r9++;
                                                }
                                                ih2Var.w = (byte) 1;
                                            }
                                        }
                                        cd2Var3.presentFragment(ih2Var);
                                        break;
                                    } else {
                                        cd2Var3.presentFragment(new nc2(cd2Var3.A0, cd2Var3.C0));
                                        break;
                                    }
                            }
                        }
                    });
                    t1Var.addView(new iva(context2), tzg.o(-1, -2));
                }
                UndoView undoView = new UndoView(context2);
                cd2Var2.c = undoView;
                z01Var.addView(undoView, tzg.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
                b14 b14Var6 = cd2Var2.w;
                TLRPC.User user4 = cd2Var2.H0;
                b14Var6.setText(p24.l(user4 == null ? b03.p(user4) : cd2Var2.B0.title, cd2Var2.w.getEditText().getPaint().getFontMetricsInt(), true));
                b14 b14Var7 = cd2Var2.w;
                b14Var7.setSelection(b14Var7.p());
                chatFull = cd2Var2.C0;
                if (chatFull == null) {
                    cd2Var2.I.setText(chatFull.about);
                } else {
                    TLRPC.UserFull userFull4 = cd2Var2.I0;
                    if (userFull4 != null) {
                        cd2Var2.I.setText(userFull4.about);
                    }
                }
                cd2Var2.x0();
                cd2Var2.C0(true, false);
                return cd2Var2.fragmentView;
            }
        }
        num2 = num;
        chat = cd2Var.B0;
        if (chat == null) {
        }
        cd2Var2 = cd2Var;
        chat2 = cd2Var2.B0;
        if (chat2 != null) {
            FrameLayout frameLayout32 = new FrameLayout(context2);
            cd2Var2.h0 = frameLayout32;
            t1Var.addView(frameLayout32, tzg.o(-1, -2));
            fqd fqdVar3 = new fqd(context2);
            cd2Var2.i0 = fqdVar3;
            qsd.X(fqdVar3.getTextView(), ord.j7, null);
            qsd.Q(cd2Var2.i0, ord.L0(false), null, qsd.M(ord.c6));
            if (cd2Var2.H0 == null) {
            }
            cd2Var2.h0.addView(cd2Var2.i0, tzg.c(-2.0f, -1));
            final byte b322 = 15;
            cd2Var2.i0.setOnClickListener(new View.OnClickListener(cd2Var2) { // from class: oc2
                public final /* synthetic */ cd2 b;

                {
                    this.b = cd2Var2;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b3222 = b322;
                    oz5 oz5Var = null;
                    byte b42 = 4;
                    cd2 cd2Var3 = this.b;
                    switch (b3222) {
                        case 0:
                            Bundle i92 = de9.i(9, "chatMode");
                            i92.putLong("chat_id", cd2Var3.A0);
                            i92.putLong("welcome_messages_chat_id", cd2Var3.A0);
                            cd2Var3.presentFragment(new rx1(i92));
                            break;
                        case 1:
                            yc2 yc2Var = cd2Var3.V0;
                            long j32 = cd2Var3.G0;
                            if (!cd2Var3.s.g()) {
                                TLRPC.User b222 = j32 == 0 ? null : cd2Var3.getMessagesController().b2(Long.valueOf(j32));
                                if (b222 == null) {
                                    TLRPC.Chat O0 = cd2Var3.getMessagesController().O0(Long.valueOf(cd2Var3.A0));
                                    TLRPC.ChatPhoto chatPhoto = O0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.s0().U1(null, cd2Var3, null);
                                        TLRPC.ChatPhoto chatPhoto2 = O0.photo;
                                        int i102 = chatPhoto2.dc_id;
                                        if (i102 != 0) {
                                            chatPhoto2.photo_big.dc_id = i102;
                                        }
                                        TLRPC.ChatFull chatFull42 = cd2Var3.C0;
                                        if (chatFull42 != null) {
                                            TLRPC.Photo photo = chatFull42.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                oz5Var = oz5.j(cd2Var3.C0.chat_photo.video_sizes.get(0), cd2Var3.C0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.s0().n1(null, O0.photo.photo_big, null, oz5Var, null, null, null, 0, yc2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = b222.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.s0().U1(null, cd2Var3, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = b222.photo;
                                        int i112 = userProfilePhoto2.dc_id;
                                        if (i112 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i112;
                                        }
                                        PhotoViewer.s0().n1(null, b222.photo.photo_big, null, null, null, null, null, 0, yc2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", cd2Var3.A0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            hk2 hk2Var = new hk2(bundle);
                            hk2Var.J0(cd2Var3.C0);
                            cd2Var3.presentFragment(hk2Var);
                            break;
                        case 3:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", cd2Var3.A0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            hk2 hk2Var2 = new hk2(bundle2);
                            hk2Var2.J0(cd2Var3.C0);
                            cd2Var3.presentFragment(hk2Var2);
                            break;
                        case 4:
                            cd2Var3.presentFragment(new hx0(cd2Var3.A0));
                            break;
                        case 5:
                            cd2Var3.presentFragment(new lj1(-cd2Var3.A0));
                            break;
                        case 6:
                            cd2Var3.presentFragment(new ui1(cd2Var3.B0));
                            break;
                        case 7:
                            cd2Var3.presentFragment(elb.m0(cd2Var3.B0, false));
                            break;
                        case 8:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", cd2Var3.G0);
                            cd2Var3.presentFragment(new uh1(bundle3));
                            break;
                        case 9:
                            cd2Var3.presentFragment(new fc(cd2Var3.G0));
                            break;
                        case 10:
                            g31.u(view.getContext(), "https://t.me/BotFather?start=" + cd2.m0(cd2Var3.H0) + "-intro");
                            break;
                        case 11:
                            g31.u(view.getContext(), "https://t.me/BotFather?start=" + cd2.m0(cd2Var3.H0) + "-commands");
                            break;
                        case 12:
                            cd2Var3.v0();
                            break;
                        case 13:
                            g31.u(view.getContext(), "https://t.me/BotFather?start=" + cd2.m0(cd2Var3.H0));
                            break;
                        case 14:
                            cd2Var3.q0();
                            break;
                        case 15:
                            cd2 cd2Var4 = this.b;
                            dl.r(cd2Var4, false, cd2Var4.B0, null, false, true, true, false, new uc2(cd2Var4, (byte) 5));
                            break;
                        case 16:
                            if (an.L1(cd2Var3)) {
                                xp6 xp6Var = new xp6(4);
                                xp6Var.p0 = -cd2Var3.A0;
                                TLRPC.ChatFull chatFull5 = cd2Var3.C0;
                                if (chatFull5 != null) {
                                    a2c a2cVar = chatFull5.location;
                                    if (a2cVar instanceof b2c) {
                                        xp6Var.L0 = (b2c) a2cVar;
                                    }
                                }
                                xp6Var.P0 = new uc2(cd2Var3, (byte) 7);
                                cd2Var3.presentFragment(xp6Var);
                                break;
                            }
                            break;
                        case 17:
                            long j42 = cd2Var3.A0;
                            hod hodVar72 = cd2Var3.L;
                            qd2 qd2Var = new qd2(j42, hodVar72 != null && hodVar72.getVisibility() == 0);
                            TLRPC.ChatFull chatFull6 = cd2Var3.C0;
                            qd2Var.c0 = chatFull6;
                            if (chatFull6 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    qd2Var.p0 = tL_chatInviteExported;
                                } else {
                                    qd2Var.l0(false);
                                }
                            }
                            cd2Var3.presentFragment(qd2Var);
                            break;
                        case 18:
                            qd2 qd2Var2 = new qd2(cd2Var3.A0, false);
                            qd2Var2.u0 = true;
                            cd2Var3.presentFragment(qd2Var2);
                            break;
                        case 19:
                            long j52 = cd2Var3.A0;
                            le2 le2Var = new le2(null);
                            le2Var.w = new ArrayList();
                            le2Var.S = false;
                            le2Var.T = false;
                            le2Var.I = j52;
                            TLRPC.Chat O02 = le2Var.getMessagesController().O0(Long.valueOf(j52));
                            le2Var.f = O02;
                            le2Var.s = yg2.T(O02) && !le2Var.f.megagroup;
                            le2Var.h = cd2Var3.C0;
                            cd2Var3.presentFragment(le2Var);
                            break;
                        case 20:
                            g09 g09Var = new g09(cd2Var3.A0);
                            g09Var.s = new uc2(cd2Var3, b42);
                            cd2Var3.presentFragment(g09Var);
                            break;
                        case 21:
                            cd2Var3.n0();
                            break;
                        case 22:
                            ho5 ho5Var = new ho5(-cd2Var3.B0.id);
                            ho5Var.c = cd2Var3.Q0;
                            ho5Var.p0 = cd2Var3;
                            cd2Var3.presentFragment(ho5Var);
                            break;
                        case 23:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", cd2Var3.A0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(cd2Var3.N0 || cd2Var3.B0.gigagroup) || yg2.Y(cd2Var3.B0)) ? 3 : 0);
                            hk2 hk2Var3 = new hk2(bundle4);
                            hk2Var3.J0(cd2Var3.C0);
                            cd2Var3.presentFragment(hk2Var3);
                            break;
                        case 24:
                            jx6 jx6Var = new jx6(cd2Var3.A0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = cd2Var3.C0;
                            jx6Var.u0(chatFull7, chatFull7.exported_invite);
                            cd2Var3.presentFragment(jx6Var);
                            break;
                        default:
                            if (!yg2.V(cd2Var3.B0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", cd2Var3.A0);
                                ih2 ih2Var = new ih2(bundle5);
                                TLRPC.ChatFull chatFull8 = cd2Var3.C0;
                                ih2Var.b = chatFull8;
                                if (chatFull8 != null) {
                                    if (ih2Var.a == null) {
                                        ih2Var.a = ih2Var.getMessagesController().O0(Long.valueOf(ih2Var.c));
                                    }
                                    ih2Var.d = new ArrayList();
                                    e2c e2cVar = chatFull8.available_reactions;
                                    if (e2cVar instanceof f2c) {
                                        ih2Var.w = (byte) 0;
                                    } else if (e2cVar instanceof g2c) {
                                        ih2Var.w = (byte) 2;
                                    } else if (e2cVar instanceof h2c) {
                                        h2c h2cVar = (h2c) e2cVar;
                                        while (r9 < h2cVar.reactions.size()) {
                                            if (h2cVar.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                ih2Var.d.add(((TLRPC.TL_reactionEmoji) h2cVar.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        ih2Var.w = (byte) 1;
                                    }
                                }
                                cd2Var3.presentFragment(ih2Var);
                                break;
                            } else {
                                cd2Var3.presentFragment(new nc2(cd2Var3.A0, cd2Var3.C0));
                                break;
                            }
                    }
                }
            });
            t1Var.addView(new iva(context2), tzg.o(-1, -2));
        }
        UndoView undoView2 = new UndoView(context2);
        cd2Var2.c = undoView2;
        z01Var.addView(undoView2, tzg.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
        b14 b14Var62 = cd2Var2.w;
        TLRPC.User user42 = cd2Var2.H0;
        b14Var62.setText(p24.l(user42 == null ? b03.p(user42) : cd2Var2.B0.title, cd2Var2.w.getEditText().getPaint().getFontMetricsInt(), true));
        b14 b14Var72 = cd2Var2.w;
        b14Var72.setSelection(b14Var72.p());
        chatFull = cd2Var2.C0;
        if (chatFull == null) {
        }
        cd2Var2.x0();
        cd2Var2.C0(true, false);
        return cd2Var2.fragmentView;
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x0056, code lost:
    
        if (java.lang.Math.max(r13 == null ? 0 : r13.participants_count, r12.B0.participants_count) >= getMessagesController().r4.F1.f()) goto L26;
     */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006b  */
    @Override // a38
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TLRPC.TL_chatBannedRights tL_chatBannedRights;
        TLRPC.TL_chatBannedRights tL_chatBannedRights2;
        boolean z;
        hod hodVar;
        EditTextBoldCursor editTextBoldCursor;
        int i3 = e38.V;
        boolean z2 = true;
        long j = this.G0;
        int i4 = 0;
        if (i == i3) {
            TLRPC.ChatFull chatFull = (TLRPC.ChatFull) objArr[0];
            if (chatFull.id == this.A0) {
                if (this.C0 == null && (editTextBoldCursor = this.I) != null) {
                    editTextBoldCursor.setText(chatFull.about);
                }
                boolean z3 = this.C0 == null;
                this.C0 = chatFull;
                l0();
                if (j != 0) {
                    this.K0 = false;
                } else {
                    if (!this.J0) {
                        TLRPC.ChatFull chatFull2 = this.C0;
                    }
                    TLRPC.ChatFull chatFull3 = this.C0;
                    if (chatFull3 == null || chatFull3.linked_chat_id == 0) {
                        z = true;
                        this.K0 = z;
                        hodVar = this.V;
                        if (hodVar != null) {
                            hodVar.getCheckBox().setIcon(this.K0 ? 0 : R.drawable.permission_locked);
                        }
                    }
                    z = false;
                    this.K0 = z;
                    hodVar = this.V;
                    if (hodVar != null) {
                    }
                }
                if (yg2.T(this.B0) && !this.C0.hidden_prehistory) {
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
        if (i == e38.A5) {
            long longValue = ((Long) objArr[0]).longValue();
            boolean booleanValue = ((Boolean) objArr[1]).booleanValue();
            boolean booleanValue2 = ((Boolean) objArr[2]).booleanValue();
            if (this.A0 == longValue) {
                this.J0 = booleanValue;
                this.L0 = booleanValue2;
                if (objArr.length > 3) {
                    this.M0 = ((Boolean) objArr[3]).booleanValue();
                }
                hod hodVar2 = this.V;
                if (hodVar2 != null) {
                    hodVar2.setChecked(this.J0);
                    return;
                }
                return;
            }
            return;
        }
        if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i5 = kq7.A5;
            if ((intValue & 2) != 0) {
                x0();
            }
            if ((intValue & 1) != 0) {
                E0();
                return;
            }
            return;
        }
        if (i == e38.d1) {
            TLRPC.Chat chat = (TLRPC.Chat) objArr[0];
            if (chat == null || chat.id != this.A0) {
                return;
            }
            TLRPC.TL_chatAdminRights tL_chatAdminRights = this.D0;
            if ((tL_chatAdminRights == null || tL_chatAdminRights.equals(chat.admin_rights)) && (((tL_chatBannedRights = this.E0) == null || tL_chatBannedRights.equals(chat.banned_rights)) && ((tL_chatBannedRights2 = this.F0) == null || tL_chatBannedRights2.equals(chat.default_banned_rights)))) {
                return;
            }
            yw5 yw5Var = this.parentLayout;
            if (yw5Var == null || yw5Var.getLastFragment() != this) {
                removeSelfFromStack();
                return;
            } else {
                finishFragment();
                return;
            }
        }
        if (i == e38.g5) {
            long longValue2 = ((Long) objArr[0]).longValue();
            if (longValue2 == this.A0) {
                TLRPC.ChatFull P0 = getMessagesController().P0(longValue2);
                this.C0 = P0;
                if (P0 != null) {
                    this.P0 = P0.available_reactions;
                }
                F0(true);
                return;
            }
            return;
        }
        if (i != e38.I3) {
            if (i == e38.G0) {
                if (((Long) objArr[0]).longValue() == j) {
                    z0(getMessagesController().c2(j));
                    return;
                }
                return;
            } else {
                if (i == e38.S3) {
                    ((Long) objArr[0]).getClass();
                    return;
                }
                if (i == e38.A1 && (-this.A0) == ((Long) objArr[0]).longValue()) {
                    yw5 yw5Var2 = this.parentLayout;
                    if (yw5Var2 == null || yw5Var2.getLastFragment() != this) {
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
                bw0 g = bw0.g(this.currentAccount);
                this.r0.setVisibility(g.a(j) ? 0 : 8);
                this.r0.w(wib.j1(false, TextUtils.concat("XTR", wib.P0(g.c(j), 0.8f, ' ')), 0.85f, null), true);
                hod hodVar3 = this.p0;
                if (hodVar3 != null) {
                    hodVar3.setNeedDivider(g.a(j) || g.b(j));
                }
                this.X.setVisibility((this.r0.getVisibility() == 0 || this.q0.getVisibility() == 0) ? 0 : 8);
            }
            if (this.q0 != null) {
                bw0 g2 = bw0.g(this.currentAccount);
                this.q0.setVisibility(g2.b(j) ? 0 : 8);
                long i6 = g2.i(j);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                if (i6 > 0) {
                    double d = i6 / 1.0E9d;
                    if (d > 1000.0d) {
                        spannableStringBuilder.append((CharSequence) "TON ").append((CharSequence) an.p0((int) d, 0));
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
                hod hodVar4 = this.p0;
                if (hodVar4 != null) {
                    if (!g2.a(j) && !g2.b(j)) {
                        z2 = false;
                    }
                    hodVar4.setNeedDivider(z2);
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

    @Override // d06
    public final boolean g() {
        return true;
    }

    @Override // d06
    public final zt8 getCloseIntoObject() {
        return null;
    }

    @Override // d06
    public final String getInitialSearchString() {
        return this.w.getText().toString();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final lga getScrollViewForSimpleGlass() {
        return this.y;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        zc2 zc2Var = this.g0;
        int i = ord.c6;
        arrayList.add(new ssd(zc2Var, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, i));
        arrayList.add(new ssd(this.g0, 4, new Class[]{hod.class}, new String[]{"textView"}, (Drawable[]) null, (rsd) null, ord.o6));
        arrayList.add(new ssd(this.g0, 0, new Class[]{hod.class}, new String[]{"imageView"}, (Drawable[]) null, (rsd) null, ord.p6));
        arrayList.add(new ssd(this.Y, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, i));
        arrayList.add(new ssd(this.b0, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, i));
        arrayList.add(new ssd(this.a0, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, i));
        hod hodVar = this.Z;
        if (hodVar != null) {
            arrayList.add(new ssd(hodVar, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, i));
        }
        arrayList.add(new ssd(this.c0, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, i));
        arrayList.add(new ssd(this.d0, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, i));
        arrayList.add(new ssd(this.M, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, i));
        arrayList.add(new ssd(this.S, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, i));
        arrayList.add(new ssd(this.L, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, i));
        arrayList.add(new ssd(this.w, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.e6));
        arrayList.add(new ssd(this.w, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.f6));
        LinearLayout linearLayout = this.H;
        int i2 = ord.X5;
        arrayList.add(new ssd(linearLayout, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, i2));
        arrayList.add(new ssd(this.J, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, i2));
        arrayList.add(new ssd(this.h0, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, i2));
        arrayList.add(new ssd((View) null, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, i2));
        arrayList.add(new ssd(this.W, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, i2));
        arrayList.add(new ssd(this.i0, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, i));
        arrayList.add(new ssd(this.i0, 4, new Class[]{fqd.class}, new String[]{"textView"}, (Drawable[]) null, (rsd) null, ord.j7));
        arrayList.add(new ssd((View) null, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, i));
        arrayList.add(new ssd(this.T, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, i));
        hod hodVar2 = this.P;
        if (hodVar2 != null) {
            arrayList.add(new ssd(hodVar2, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, i));
        }
        hod hodVar3 = this.f0;
        if (hodVar3 != null) {
            arrayList.add(new ssd(hodVar3, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, i));
        }
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final boolean k0(boolean z) {
        b14 b14Var;
        EditTextBoldCursor editTextBoldCursor;
        String str;
        EditTextBoldCursor editTextBoldCursor2;
        String str2;
        byte b = 1;
        byte b2 = 0;
        String str3 = "";
        if (this.G0 != 0) {
            TLRPC.UserFull userFull = this.I0;
            if (userFull != null && (str2 = userFull.about) != null) {
                str3 = str2;
            }
            b14 b14Var2 = this.w;
            if ((b14Var2 != null && !this.H0.first_name.equals(b14Var2.getText().toString())) || ((editTextBoldCursor2 = this.I) != null && !str3.equals(editTextBoldCursor2.getText().toString()))) {
                if (z) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    String M0 = qo6.M0(2131743175, null);
                    df dfVar = alertDialog$Builder.a;
                    dfVar.V = M0;
                    dfVar.X = qo6.M0(2131752926, null);
                    alertDialog$Builder.j(qo6.M0(2131754169, null), new uc2(this, b2));
                    alertDialog$Builder.g(qo6.M0(2131747145, null), new uc2(this, b));
                    showDialog(dfVar);
                    return false;
                }
                return false;
            }
            return true;
        }
        TLRPC.ChatFull chatFull = this.C0;
        if (chatFull != null && (str = chatFull.about) != null) {
            str3 = str;
        }
        if ((chatFull != null && yg2.T(this.B0) && this.C0.hidden_prehistory != this.O0) || (((b14Var = this.w) != null && !this.B0.title.equals(b14Var.getText().toString())) || (((editTextBoldCursor = this.I) != null && !str3.equals(editTextBoldCursor.getText().toString())) || this.J0 != this.B0.forum))) {
            if (z) {
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
                String M02 = qo6.M0(2131743175, "UserRestrictionsApplyChanges");
                df dfVar2 = alertDialog$Builder2.a;
                dfVar2.V = M02;
                if (this.N0) {
                    dfVar2.X = qo6.M0(2131752230, "ChannelSettingsChangedAlert");
                } else {
                    dfVar2.X = qo6.M0(2131749043, "GroupSettingsChangedAlert");
                }
                alertDialog$Builder2.j(qo6.M0(2131754169, "ApplyTheme"), new uc2(this, (byte) 2));
                alertDialog$Builder2.g(qo6.M0(2131747145, "PassportDiscard"), new uc2(this, (byte) 3));
                showDialog(dfVar2);
            }
            return false;
        }
        return true;
    }

    public final void l0() {
        String str;
        if (this.j0 == null) {
            return;
        }
        ArrayList arrayList = (ArrayList) getMessagesController().M2.f(-this.A0);
        if (arrayList == null || arrayList.isEmpty()) {
            str = null;
        } else {
            vh7 vh7Var = (vh7) w50.g(1, arrayList);
            str = !TextUtils.isEmpty(vh7Var.z) ? vh7Var.z.toString() : !TextUtils.isEmpty(vh7Var.v) ? vh7Var.v.toString() : "";
        }
        TLRPC.ChatFull chatFull = this.C0;
        if (chatFull != null && !chatFull.has_welcome_messages && str == null) {
            str = qo6.M0(2131742238, null);
        }
        this.j0.u(qo6.M0(2131742244, null), str, false, R.drawable.menu_welcome_messages, true);
    }

    public final void n0() {
        uk1 uk1Var = new uk1(-this.B0.id);
        uk1Var.p0 = this;
        presentFragment(uk1Var);
        kq7.w1(this.currentAccount).d4.edit().putInt("boostingappearance", kq7.w1(this.currentAccount).d4.getInt("boostingappearance", 0) + 1).apply();
    }

    public final void o0(df dfVar, opc opcVar, long j, uj1 uj1Var) {
        dfVar.dismiss();
        if (getParentActivity() == null) {
            return;
        }
        kh6 kh6Var = new kh6(35, this.currentAccount, getResourceProvider(), getParentActivity(), this);
        kh6Var.n1(uj1Var);
        kh6Var.m1(opcVar, true);
        kh6Var.o1(j);
        TLRPC.Chat O0 = getMessagesController().O0(Long.valueOf(-j));
        if (O0 != null) {
            kh6Var.K2 = new v02(this, O0, (byte) 25);
        }
        showDialog(kh6Var);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        this.s.h(i, i2, intent);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        b14 b14Var = this.w;
        if (b14Var == null || !b14Var.e) {
            return k0(z);
        }
        if (!z) {
            return false;
        }
        b14Var.m(true);
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onBecomeFullyHidden() {
        UndoView undoView = this.c;
        if (undoView != null) {
            undoView.d(0, true);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0060, code lost:
    
        if (r1 == null) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0127, code lost:
    
        if (java.lang.Math.max(r5 == null ? 0 : r5.participants_count, r1.participants_count) >= getMessagesController().r4.F1.f()) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0131, code lost:
    
        if (r1.linked_chat_id != 0) goto L48;
     */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x015b  */
    @Override // org.telegram.ui.ActionBar.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onFragmentCreate() {
        TLRPC.Chat chat;
        long j = this.A0;
        long j2 = this.G0;
        boolean z = true;
        if (j == 0) {
            TLRPC.User b2 = j2 == 0 ? null : getMessagesController().b2(Long.valueOf(j2));
            this.H0 = b2;
            if (b2 == null) {
                TLRPC.User k0 = at7.b0(this.currentAccount).k0(j2);
                this.H0 = k0;
                if (k0 != null) {
                    getMessagesController().p4(this.H0, true, false);
                    if (this.I0 == null) {
                        HashSet hashSet = new HashSet();
                        hashSet.add(Long.valueOf(j2));
                        ArrayList P0 = at7.b0(this.currentAccount).P0(hashSet);
                        if (!P0.isEmpty()) {
                            this.I0 = (TLRPC.UserFull) P0.get(0);
                        }
                    }
                }
                return false;
            }
            chat = this.B0;
            je0 je0Var = this.r;
            if (chat == null) {
            }
            e06 e06Var = this.s;
            e06Var.a = this;
            e06Var.b = this;
            getNotificationCenter().b(this, 2);
            getNotificationCenter().b(this, e38.A1);
            getNotificationCenter().b(this, e38.d1);
            if (this.C0 != null) {
            }
            return super.onFragmentCreate();
        }
        TLRPC.Chat O0 = getMessagesController().O0(Long.valueOf(this.A0));
        this.B0 = O0;
        if (O0 == null) {
            TLRPC.Chat R = at7.b0(this.currentAccount).R(this.A0);
            this.B0 = R;
            if (R != null) {
                getMessagesController().h4(this.B0, true);
                if (this.C0 == null) {
                    TLRPC.ChatFull I0 = at7.b0(this.currentAccount).I0(this.A0, yg2.T(this.B0), new CountDownLatch(1), false, false, 0);
                    this.C0 = I0;
                }
            }
            return false;
        }
        chat = this.B0;
        je0 je0Var2 = this.r;
        if (chat == null) {
            this.D0 = TLRPC.TL_chatAdminRights.clone(chat.admin_rights);
            this.E0 = TLRPC.TL_chatBannedRights.clone(this.B0.banned_rights);
            this.F0 = TLRPC.TL_chatBannedRights.clone(this.B0.default_banned_rights);
            je0Var2.j(5L, this.B0.title, null, null);
            this.N0 = yg2.T(this.B0) && !this.B0.megagroup;
            TLRPC.Chat chat2 = this.B0;
            boolean z2 = chat2.forum;
            this.J0 = z2;
            this.L0 = chat2.forum_tabs;
            this.M0 = chat2.forum_sidebar;
            if (j2 == 0) {
                if (!z2) {
                    TLRPC.ChatFull chatFull = this.C0;
                }
                TLRPC.ChatFull chatFull2 = this.C0;
                if (chatFull2 != null) {
                }
                this.K0 = z;
                getNotificationCenter().b(this, e38.V);
                getNotificationCenter().b(this, e38.A5);
                getNotificationCenter().b(this, e38.g5);
                getNotificationCenter().b(this, e38.S3);
            }
            z = false;
            this.K0 = z;
            getNotificationCenter().b(this, e38.V);
            getNotificationCenter().b(this, e38.A5);
            getNotificationCenter().b(this, e38.g5);
            getNotificationCenter().b(this, e38.S3);
        } else {
            je0Var2.j(5L, this.H0.first_name, null, null);
            this.N0 = false;
            this.J0 = false;
            this.L0 = false;
            this.M0 = false;
            this.K0 = false;
            getNotificationCenter().b(this, e38.G0);
            if (this.H0.bot) {
                getNotificationCenter().b(this, e38.I3);
            }
        }
        e06 e06Var2 = this.s;
        e06Var2.a = this;
        e06Var2.b = this;
        getNotificationCenter().b(this, 2);
        getNotificationCenter().b(this, e38.A1);
        getNotificationCenter().b(this, e38.d1);
        if (this.C0 != null) {
            u0();
        }
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        e06 e06Var = this.s;
        if (e06Var != null) {
            e06Var.c();
        }
        if (this.B0 != null) {
            getNotificationCenter().n(this, e38.V);
            getNotificationCenter().n(this, e38.A5);
            getNotificationCenter().n(this, e38.g5);
            getNotificationCenter().n(this, e38.S3);
        } else {
            getNotificationCenter().n(this, e38.G0);
            if (this.H0.bot) {
                getNotificationCenter().n(this, e38.I3);
            }
        }
        getNotificationCenter().n(this, 2);
        getNotificationCenter().n(this, e38.A1);
        getNotificationCenter().n(this, e38.d1);
        b14 b14Var = this.w;
        if (b14Var != null) {
            b14Var.q();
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
            ((pn) obj).n(null);
        }
        b14 b14Var = this.w;
        if (b14Var != null) {
            b14Var.u();
        }
        UndoView undoView = this.c;
        if (undoView != null) {
            undoView.d(0, true);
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
        b14 b14Var = this.w;
        if (b14Var != null) {
            b14Var.v();
            this.w.getEditText().requestFocus();
        }
        B0();
        an.a3(getParentActivity(), this.classGuid);
        C0(true, true);
        this.s.k();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            EditTextBoldCursor editTextBoldCursor = this.I;
            if (editTextBoldCursor != null) {
                qsd.l(editTextBoldCursor, 30, ord.A6, null);
            }
            ee0 ee0Var = this.e;
            if (ee0Var != null) {
                ee0Var.invalidate();
            }
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    public final void p0(FrameLayout frameLayout, View view) {
        if (!this.K0) {
            TLRPC.ChatFull chatFull = this.C0;
            x51.b0(this).Q(R.raw.topics, 36, (chatFull == null || chatFull.linked_chat_id == 0) ? an.X2(qo6.G(getMessagesController().r4.F1.f(), "ChannelTopicsForbidden", new Object[0])) : an.X2(qo6.M0(2131752205, "ChannelTopicsDiscussionForbidden"))).j();
            try {
                frameLayout.performHapticFeedback(3);
                return;
            } catch (Exception unused) {
                return;
            }
        }
        long j = -this.A0;
        ca4 ca4Var = new ca4(null);
        ca4Var.a = j;
        ca4Var.setResourceProvider(this.resourceProvider);
        boolean z = this.J0;
        boolean z2 = this.L0;
        boolean z3 = this.M0;
        kr0 kr0Var = new kr0(this, view, (byte) 1);
        ca4Var.c = z;
        ca4Var.d = z2;
        ca4Var.e = z3;
        ca4Var.h = kr0Var;
        presentFragment(ca4Var);
    }

    public final void q0() {
        int i = this.currentAccount;
        TL_bots.BotVerifierSettings botVerifierSettings = this.I0.bot_info.verifier_settings;
        e T = LaunchActivity.T();
        if (T == null) {
            return;
        }
        Bundle k = kl4.k(16, "onlySelect", "dialogsType", true);
        k.putBoolean("resetDelegate", false);
        zp3 zp3Var = new zp3(k);
        zp3Var.setCurrentAccount(i);
        zp3Var.H2 = new ah(zp3Var, i, this.G0, botVerifierSettings);
        T.presentFragment(zp3Var);
    }

    public final void r0(long j, long j2) {
        kq7.w1(this.currentAccount).d3(j, j2, true, false, new hc2(this, (byte) 1));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void restoreSelfArgs(Bundle bundle) {
        e06 e06Var = this.s;
        if (e06Var != null) {
            e06Var.f = bundle.getString("path");
        }
    }

    public final /* synthetic */ void s0() {
        this.T0 = true;
        e38 f = e38.f(this.currentAccount);
        int i = kq7.A5;
        f.k(2, 2);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void saveSelfArgs(Bundle bundle) {
        String str;
        e06 e06Var = this.s;
        if (e06Var != null && (str = e06Var.f) != null) {
            bundle.putString("path", str);
        }
        b14 b14Var = this.w;
        if (b14Var != null) {
            String obj = b14Var.getText().toString();
            if (obj.length() != 0) {
                bundle.putString("nameTextView", obj);
            }
        }
    }

    public final void t0() {
        this.z0 = null;
        long j = this.G0;
        if (j == 0) {
            kq7.w1(this.currentAccount).z(this.A0, null, null, null, null, 0.0d, null, null, null, null);
        } else {
            ehd ehdVar = new ehd();
            ehdVar.bot = getMessagesController().s1(j);
            ehdVar.id = new TLRPC.TL_inputPhotoEmpty();
            getConnectionsManager().sendRequest(ehdVar, new tc2(this, (byte) 2));
        }
        A0(false, true);
        ee0 ee0Var = this.e;
        Object obj = this.H0;
        if (obj == null) {
            obj = this.B0;
        }
        ee0Var.m(null, null, this.r, obj);
        this.W0.I(0);
        this.g0.e.d();
    }

    public final void u0() {
        k6d k6dVar = new k6d();
        k6dVar.peer = getMessagesController().n1(-this.A0);
        k6dVar.admin_id = getMessagesController().u1(getUserConfig().f());
        k6dVar.limit = 0;
        getConnectionsManager().sendRequest(k6dVar, new tc2(this, (byte) 0));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void v0() {
        this.s.n(this.z0 != null, new vc2(this, (byte) 0), new n1(this, (byte) 18), 0);
        this.W0.I(0);
        this.W0.L(43);
        this.g0.e.d();
    }

    public final void w0() {
        b14 b14Var;
        String str;
        String str2;
        if (this.S0 || (b14Var = this.w) == null) {
            return;
        }
        if (b14Var.a.length() == 0) {
            Vibrator vibrator = (Vibrator) getParentActivity().getSystemService("vibrator");
            if (vibrator != null) {
                vibrator.vibrate(200L);
            }
            an.E3(this.w);
            return;
        }
        this.S0 = true;
        String str3 = "";
        if (this.H0 != null) {
            sxc sxcVar = new sxc();
            sxcVar.bot = getMessagesController().u1(this.H0);
            sxcVar.lang_code = "";
            if (!this.H0.first_name.equals(this.w.getText().toString())) {
                sxcVar.name = this.w.getText().toString();
            }
            TLRPC.UserFull userFull = this.I0;
            if (userFull != null && (str2 = userFull.about) != null) {
                str3 = str2;
            }
            EditTextBoldCursor editTextBoldCursor = this.I;
            if (editTextBoldCursor != null && !str3.equals(editTextBoldCursor.getText().toString())) {
                sxcVar.about = this.I.getText().toString();
            }
            this.b = new df(3, null, getParentActivity());
            this.b.setOnCancelListener(new xv0(this, getConnectionsManager().sendRequest(sxcVar, new jn(this, sxcVar, (byte) 20)), (byte) 4));
            this.b.show();
            return;
        }
        byte b = 6;
        if (!yg2.T(this.B0) && (!this.O0 || this.J0)) {
            getMessagesController().R(getParentActivity(), this.A0, this, new uc2(this, b), null);
            return;
        }
        if (this.C0 != null && yg2.T(this.B0)) {
            TLRPC.ChatFull chatFull = this.C0;
            boolean z = chatFull.hidden_prehistory;
            boolean z2 = this.O0;
            if (z != z2) {
                chatFull.hidden_prehistory = z2;
                getMessagesController().w5(this.A0, this.O0);
            }
        }
        if (this.s.g()) {
            this.R0 = true;
            df dfVar = new df(3, null, getParentActivity());
            this.b = dfVar;
            dfVar.setOnCancelListener(new tu0(this, b));
            this.b.show();
            return;
        }
        if (!this.B0.title.equals(this.w.getText().toString())) {
            getMessagesController().A(this.A0, this.w.getText().toString(), null);
        }
        TLRPC.ChatFull chatFull2 = this.C0;
        if (chatFull2 != null && (str = chatFull2.about) != null) {
            str3 = str;
        }
        EditTextBoldCursor editTextBoldCursor2 = this.I;
        if (editTextBoldCursor2 != null && !str3.equals(editTextBoldCursor2.getText().toString())) {
            kq7 messagesController = getMessagesController();
            long j = this.A0;
            String obj = this.I.getText().toString();
            TLRPC.ChatFull chatFull3 = this.C0;
            messagesController.getClass();
            r4d r4dVar = new r4d();
            r4dVar.peer = messagesController.n1(-j);
            r4dVar.about = obj;
            messagesController.getConnectionsManager().sendRequest(r4dVar, new qi5(messagesController, chatFull3, obj, (byte) 23), 64);
        }
        boolean z3 = this.J0;
        TLRPC.Chat chat = this.B0;
        boolean z4 = chat.forum;
        if (z3 != z4 || this.L0 != chat.forum_tabs || this.M0 != chat.forum_sidebar) {
            boolean z5 = this.L0 != chat.forum_tabs;
            boolean z6 = this.M0 != chat.forum_sidebar;
            boolean z7 = z3 != z4;
            getMessagesController().v5(this.A0, this.J0, this.L0, this.M0);
            if (this.J0 && !this.L0 && (z7 || z5)) {
                List fragmentStack = getParentLayout().getFragmentStack();
                for (int i = 0; i < fragmentStack.size(); i++) {
                    if ((fragmentStack.get(i) instanceof rx1) && ((rx1) fragmentStack.get(i)).getArguments().getLong("chat_id") == this.A0) {
                        ((ActionBarLayout) getParentLayout()).a0(i);
                        Bundle bundle = new Bundle();
                        bundle.putLong("chat_id", this.A0);
                        yw5 parentLayout = getParentLayout();
                        HashSet hashSet = u3e.v1;
                        ((ActionBarLayout) parentLayout).b(i, u3e.N0(getMessagesController(), getMessagesStorage(), bundle));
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
        oz5 m;
        if (this.e == null || this.T0) {
            return;
        }
        TLRPC.Chat O0 = getMessagesController().O0(Long.valueOf(this.A0));
        TLRPC.User b2 = this.G0 == 0 ? null : getMessagesController().b2(Long.valueOf(this.G0));
        if (O0 == null && b2 == null) {
            return;
        }
        this.H0 = b2;
        this.B0 = O0;
        if (b2 != null) {
            TLRPC.UserProfilePhoto userProfilePhoto = b2.photo;
            if (userProfilePhoto != null) {
                fileLocation = userProfilePhoto.photo_small;
                this.z0 = fileLocation;
                m = oz5.m(this.currentAccount, 1, b2);
                this.e.g(b2, this.r);
                if (m != null) {
                    z = true;
                }
                z = false;
            }
            this.e.setImageDrawable(this.r);
            z = false;
        } else {
            TLRPC.ChatPhoto chatPhoto = O0.photo;
            if (chatPhoto != null) {
                TLRPC.FileLocation fileLocation2 = chatPhoto.photo_small;
                b2 = O0;
                fileLocation = fileLocation2;
                this.z0 = fileLocation;
                m = oz5.m(this.currentAccount, 1, b2);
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
                this.g0.o(R.drawable.msg_addphoto, qo6.M0(2131752137, "ChatSetNewPhoto"), true);
            } else {
                this.g0.o(R.drawable.msg_addphoto, qo6.M0(2131752136, "ChatSetPhotoOrVideo"), true);
            }
            if (this.W0 == null) {
                this.W0 = new qj9(R.raw.camera_outline, an.M(50.0f), an.M(50.0f), false, null);
            }
            this.g0.e.setTranslationX(-an.M(8.0f));
            this.g0.e.setAnimation(this.W0);
        }
        if (PhotoViewer.D0() && PhotoViewer.s0().W0()) {
            PhotoViewer.s0().s();
        }
        if (this.e0 != null && getMessagesController().r4.T2.f && yg2.V(this.B0)) {
            this.e0.setVisibility(0);
        }
    }

    public final void y0(TLRPC.ChatFull chatFull) {
        pn m;
        this.C0 = chatFull;
        if (chatFull != null) {
            TLRPC.Chat chat = this.B0;
            if (chat == null) {
                chat = getMessagesController().O0(Long.valueOf(this.A0));
                this.B0 = chat;
            }
            this.O0 = !yg2.T(chat) || this.C0.hidden_prehistory;
            this.P0 = this.C0.available_reactions;
            this.U0.clear();
            ArrayList arrayList = this.U0;
            TLRPC.Chat chat2 = this.B0;
            TLRPC.ChatFull chatFull2 = this.C0;
            ArrayList arrayList2 = new ArrayList();
            if (chatFull2 != null && yg2.V(chat2)) {
                e2c e2cVar = chatFull2.available_reactions;
                if (e2cVar instanceof h2c) {
                    ArrayList<TLRPC.Reaction> arrayList3 = ((h2c) e2cVar).reactions;
                    int size = arrayList3.size();
                    int i = 0;
                    while (i < size) {
                        TLRPC.Reaction reaction = arrayList3.get(i);
                        i++;
                        TLRPC.Reaction reaction2 = reaction;
                        if (reaction2 instanceof TLRPC.TL_reactionEmoji) {
                            TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) q57.e0(mfe.w0).r.get(((TLRPC.TL_reactionEmoji) reaction2).emoticon);
                            if (tL_availableReaction != null) {
                                m = pn.l(mfe.w0, pn.f(), tL_availableReaction.activate_animation);
                            }
                        } else {
                            m = reaction2 instanceof TLRPC.TL_reactionCustomEmoji ? pn.m(mfe.w0, ((TLRPC.TL_reactionCustomEmoji) reaction2).document_id, null, pn.f()) : null;
                        }
                        if (m != null) {
                            arrayList2.add(m);
                            m.a(null);
                        }
                    }
                } else if (e2cVar instanceof f2c) {
                    ArrayList arrayList4 = q57.e0(mfe.w0).n;
                    int size2 = arrayList4.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        Object obj = arrayList4.get(i2);
                        i2++;
                        TLRPC.TL_availableReaction tL_availableReaction2 = (TLRPC.TL_availableReaction) obj;
                        if (tL_availableReaction2 != null) {
                            pn l = pn.l(mfe.w0, pn.f(), tL_availableReaction2.activate_animation);
                            arrayList2.add(l);
                            l.a(null);
                        }
                    }
                }
            }
            arrayList.addAll(arrayList2);
            if (this.e0 != null && getMessagesController().r4.T2.f && yg2.V(this.B0)) {
                this.e0.setVisibility(0);
            }
        }
        l0();
    }

    public final void z0(TLRPC.UserFull userFull) {
        TL_bots.BotInfo botInfo;
        TL_bots.BotInfo botInfo2;
        this.I0 = userFull;
        if (userFull != null) {
            if (this.H0 == null) {
                long j = this.G0;
                this.H0 = j == 0 ? null : getMessagesController().b2(Long.valueOf(j));
            }
            hod hodVar = this.s0;
            if (hodVar != null) {
                hodVar.h(45, this.I0 == null, true);
                TLRPC.UserFull userFull2 = this.I0;
                if (userFull2 != null) {
                    this.s0.w(userFull2.starref_program == null ? qo6.M0(2131754330, null) : String.format(Locale.US, "%.1f%%", Float.valueOf(r6.commission_permille / 10.0f)), false);
                }
            }
            hod hodVar2 = this.y0;
            if (hodVar2 != null) {
                TLRPC.UserFull userFull3 = this.I0;
                hodVar2.setVisibility((userFull3 == null || (botInfo2 = userFull3.bot_info) == null || botInfo2.verifier_settings == null) ? 8 : 0);
            }
            xod xodVar = this.x0;
            if (xodVar != null) {
                TLRPC.UserFull userFull4 = this.I0;
                xodVar.setVisibility((userFull4 == null || (botInfo = userFull4.bot_info) == null || botInfo.verifier_settings == null) ? 8 : 0);
            }
        }
    }

    @Override // d06
    public final void a0() {
    }
}
