// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.widget.NestedScrollView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.RadialProgressView;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class fy5 extends my0 {
    public static final /* synthetic */ int t1 = 0;
    public int l1;
    public final String m1;
    public final e n1;
    public final TLRPC.ChatInvite o1;
    public final TLRPC.Chat p1;
    public final TextView q1;
    public final RadialProgressView r1;
    public d41 s1;

    /* JADX WARN: Removed duplicated region for block: B:100:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0211  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0233  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x024d  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x027e  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x04c8  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0519  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x051e  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x04cd  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0236  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0220  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01ca  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x00d5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public fy5(Context context, TLObject tLObject, String str, e eVar, wqb wqbVar) {
        super(1, wqbVar, context, false);
        String str2;
        final long j;
        long j2;
        TLRPC.ChatInvite chatInvite;
        boolean z;
        boolean z2;
        boolean z3;
        int i;
        String str3;
        String str4;
        rw9 rw9Var;
        final boolean z4;
        boolean isEmpty;
        int i2;
        String lowerCase;
        TLRPC.ChatInvite chatInvite2;
        float f;
        boolean z5;
        String format;
        String str5;
        this.w0 = false;
        this.v0 = false;
        L(brb.d6);
        this.l1 = this.H0;
        this.n1 = eVar;
        if (tLObject instanceof TLRPC.ChatInvite) {
            TLRPC.ChatInvite chatInvite3 = (TLRPC.ChatInvite) tLObject;
            this.o1 = chatInvite3;
            TLRPC.Chat chat = chatInvite3.chat;
            j2 = chat != null ? -chat.id : 0L;
        } else {
            if (!(tLObject instanceof TLRPC.Chat)) {
                str2 = str;
                j = 0;
                this.m1 = str2;
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(1);
                linearLayout.setClickable(true);
                FrameLayout frameLayout = new FrameLayout(context);
                frameLayout.addView(linearLayout);
                NestedScrollView nestedScrollView = new NestedScrollView(context);
                nestedScrollView.addView(frameLayout);
                this.O = nestedScrollView;
                ImageView imageView = new ImageView(context);
                imageView.setBackground(brb.f0(brb.v0(brb.i6, this.J0), 1, -1));
                asb.s(imageView, brb.Aj, wqbVar, PorterDuff.Mode.SRC_ATOP);
                imageView.setImageResource(R.drawable.ic_layer_close);
                imageView.setOnClickListener(new fc5(this, (byte) 15));
                int L = hm.L(8.0f);
                imageView.setPadding(L, L, L, L);
                frameLayout.addView(imageView, dve.d(36, 36.0f, 8388661, 6.0f, 8.0f, 8.0f, 0.0f));
                df0 df0Var = new df0(context);
                df0Var.setRoundRadius(hm.L(45.0f));
                linearLayout.addView(df0Var, dve.t(90, 90, 49, 0, 27, 0, 0));
                chatInvite = this.o1;
                if (chatInvite == null) {
                    if (chatInvite.chat != null) {
                        rc0 rc0Var = new rc0(this.o1.chat);
                        TLRPC.ChatInvite chatInvite4 = this.o1;
                        TLRPC.Chat chat2 = chatInvite4.chat;
                        str5 = chat2.title;
                        i = chat2.participants_count;
                        df0Var.a.U(chat2, rc0Var, chatInvite4);
                        df0Var.f();
                    } else {
                        rc0 rc0Var2 = new rc0((wqb) null);
                        rc0Var2.j(0L, this.o1.title, null, null);
                        TLRPC.ChatInvite chatInvite5 = this.o1;
                        String str6 = chatInvite5.title;
                        i = chatInvite5.participants_count;
                        df0Var.n(ep5.i(ad4.w(chatInvite5.photo.sizes, 50, false, null, false), this.o1.photo), "50_50", rc0Var2, this.o1);
                        str5 = str6;
                    }
                    TLRPC.ChatInvite chatInvite6 = this.o1;
                    str3 = chatInvite6.about;
                    z2 = chatInvite6.verified;
                    z3 = chatInvite6.fake;
                    z = chatInvite6.scam;
                    str4 = str5;
                } else if (this.p1 != null) {
                    rc0 rc0Var3 = new rc0(this.p1);
                    String str7 = this.p1.title;
                    TLRPC.ChatFull O0 = ye7.t1(this.a).O0(this.p1.id);
                    String str8 = O0 != null ? O0.about : null;
                    i = Math.max(this.p1.participants_count, O0 != null ? O0.participants_count : 0);
                    TLRPC.Chat chat3 = this.p1;
                    df0Var.a.U(chat3, rc0Var3, chat3);
                    df0Var.f();
                    TLRPC.Chat chat4 = this.p1;
                    boolean z6 = chat4.verified;
                    z3 = chat4.fake;
                    z = chat4.scam;
                    z2 = z6;
                    str3 = str8;
                    str4 = str7;
                } else {
                    z = false;
                    z2 = false;
                    z3 = false;
                    i = 0;
                    str3 = null;
                    str4 = null;
                }
                yoa yoaVar = new yoa(context);
                yoaVar.setTypeface(hm.o());
                yoaVar.setTextSize(20);
                int i3 = brb.j5;
                asb.W(yoaVar, i3, wqbVar);
                yoaVar.l(str4, false);
                yoaVar.setGravity(17);
                linearLayout.addView(yoaVar, dve.t(-2, -2, 49, 10, 10, 10, i <= 0 ? 0 : 20));
                if (!z) {
                    rw9Var = brb.f1;
                } else {
                    if (!z3) {
                        if (z2) {
                            yoaVar.i(new go2(brb.e1, brb.i1));
                        }
                        TLRPC.ChatInvite chatInvite7 = this.o1;
                        z4 = (chatInvite7 == null && ((chatInvite7.channel && !chatInvite7.megagroup) || de2.V(chatInvite7.chat))) || (de2.T(this.p1) && !this.p1.megagroup);
                        isEmpty = TextUtils.isEmpty(str3);
                        TextView textView = new TextView(context);
                        textView.setTextSize(1, 13.0f);
                        int i4 = brb.r5;
                        asb.X(textView, i4, wqbVar);
                        textView.setSingleLine(true);
                        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                        textView.setEllipsize(truncateAt);
                        if (z4) {
                            lowerCase = nd6.M0(2131752267, null).toLowerCase();
                            i2 = 20;
                        } else {
                            i2 = 20;
                            lowerCase = nd6.M0(2131748363, null).toLowerCase();
                        }
                        textView.setText(lowerCase);
                        linearLayout.addView(textView, dve.t(-2, -2, 49, 10, 0, 10, !isEmpty ? 0 : i2));
                        if (!isEmpty) {
                            TextView textView2 = new TextView(context);
                            textView2.setGravity(17);
                            textView2.setText(str3);
                            asb.X(textView2, i3, wqbVar);
                            textView2.setTextSize(1, 15.0f);
                            linearLayout.addView(textView2, dve.t(-1, -2, 48, 24, 10, 24, 20));
                        }
                        chatInvite2 = this.o1;
                        if (chatInvite2 != null || chatInvite2.request_needed) {
                            FrameLayout frameLayout2 = new FrameLayout(getContext());
                            linearLayout.addView(frameLayout2, dve.o(-1, -2));
                            RadialProgressView radialProgressView = new RadialProgressView(getContext(), wqbVar);
                            this.r1 = radialProgressView;
                            int i5 = brb.Fi;
                            radialProgressView.setProgressColorKey(i5);
                            radialProgressView.setSize(hm.L(32.0f));
                            radialProgressView.setVisibility(4);
                            frameLayout2.addView(radialProgressView, dve.e(48, 48, 17));
                            TextView textView3 = new TextView(getContext());
                            this.q1 = textView3;
                            int L2 = hm.L(24.0f);
                            int v0 = brb.v0(i5, this.J0);
                            int i6 = brb.Hi;
                            int v02 = brb.v0(i6, this.J0);
                            hg0 i0 = brb.i0(L2, L2, L2, L2, v0, v02, v02);
                            wrb M = asb.M(i5);
                            wrb M2 = asb.M(i6);
                            textView3.setBackground(i0);
                            asb.j(textView3, i0, M, M2, wqbVar);
                            textView3.setEllipsize(truncateAt);
                            textView3.setGravity(17);
                            textView3.setSingleLine(true);
                            textView3.setText(nd6.M0(z4 ? 2131745869 : 2131745865, null));
                            asb.X(textView3, brb.Ji, wqbVar);
                            textView3.setTextSize(1, 14.0f);
                            textView3.setTypeface(hm.o());
                            textView3.setOnClickListener(new View.OnClickListener() { // from class: cy5
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    final fy5 fy5Var = fy5.this;
                                    TLRPC.Chat chat5 = fy5Var.p1;
                                    final byte b = 0;
                                    hm.d3(new Runnable() { // from class: dy5
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b2 = b;
                                            fy5 fy5Var2 = fy5Var;
                                            switch (b2) {
                                                case 0:
                                                    if (!fy5Var2.J) {
                                                        fy5Var2.q1.setVisibility(4);
                                                        fy5Var2.r1.setVisibility(0);
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    fy5Var2.dismiss();
                                                    break;
                                            }
                                        }
                                    }, 400L);
                                    TLRPC.ChatInvite chatInvite8 = fy5Var.o1;
                                    boolean z7 = z4;
                                    if (chatInvite8 != null || chat5 == null) {
                                        TLRPC.TL_messages_importChatInvite tL_messages_importChatInvite = new TLRPC.TL_messages_importChatInvite();
                                        tL_messages_importChatInvite.hash = fy5Var.m1;
                                        ConnectionsManager.getInstance(fy5Var.a).sendRequest(tL_messages_importChatInvite, new ha7(fy5Var, j, z7, tL_messages_importChatInvite), 2);
                                    } else {
                                        final byte b2 = 1;
                                        ye7.t1(fy5Var.a).k(chat5.id, aec.h(fy5Var.a).f(), null, null, true, new Runnable() { // from class: dy5
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b22 = b2;
                                                fy5 fy5Var2 = fy5Var;
                                                switch (b22) {
                                                    case 0:
                                                        if (!fy5Var2.J) {
                                                            fy5Var2.q1.setVisibility(4);
                                                            fy5Var2.r1.setVisibility(0);
                                                            break;
                                                        }
                                                        break;
                                                    default:
                                                        fy5Var2.dismiss();
                                                        break;
                                                }
                                            }
                                        }, new t51((byte) 8, fy5Var, z7));
                                    }
                                }
                            });
                            frameLayout2.addView(textView3, dve.t(-1, 48, 8388611, 14, 0, 14, 0));
                            TextView textView4 = new TextView(getContext());
                            textView4.setGravity(17);
                            textView4.setTextSize(1, 14.0f);
                            textView4.setText(nd6.M0(z4 ? 2131745867 : 2131745863, null));
                            asb.X(textView4, i4, wqbVar);
                            linearLayout.addView(textView4, dve.t(-1, -2, 48, 24, 17, 24, 15));
                        }
                        byte b = 3;
                        if (chatInvite2.participants.isEmpty()) {
                            f = 24.0f;
                            z5 = false;
                        } else {
                            int min = Math.min(this.o1.participants.size(), 3);
                            jd0 jd0Var = new jd0(context, false);
                            jd0Var.setAvatarsTextSize(hm.L(20.0f));
                            jd0Var.setSize(hm.L(38.0f));
                            jd0Var.setCount(min);
                            jd0Var.setStepFactor(0.65f);
                            for (int i7 = 0; i7 < min; i7++) {
                                jd0Var.b(i7, aec.t0, this.o1.participants.get(i7));
                            }
                            jd0Var.a(false);
                            linearLayout.addView(jd0Var, dve.t((int) (((min - 1) * 25.699999f) + 38.0f), 44, 17, 0, 2, 0, 4));
                            TextView textView5 = new TextView(context);
                            textView5.setTextSize(1, 13.0f);
                            asb.X(textView5, brb.r5, wqbVar);
                            textView5.setGravity(17);
                            if (min == 1) {
                                z5 = false;
                                format = E0(textView5, this.o1, 0).toString();
                            } else {
                                z5 = false;
                                if (min == 2) {
                                    format = nd6.a0("RequestToJoinMembersTwo", null, 2131745857, E0(textView5, this.o1, 0), E0(textView5, this.o1, 1));
                                } else {
                                    if (i == 3) {
                                        f = 24.0f;
                                        format = nd6.a0("RequestToJoinMembersThree", null, 2131745858, E0(textView5, this.o1, 0), E0(textView5, this.o1, 1), E0(textView5, this.o1, 2));
                                        z5 = false;
                                    } else {
                                        f = 24.0f;
                                        int max = Math.max(i - min, 2);
                                        z5 = false;
                                        format = String.format(nd6.J0(max, "RequestToJoinMembersAll"), E0(textView5, this.o1, 0), E0(textView5, this.o1, 1), Integer.valueOf(max));
                                    }
                                    textView5.setText(format);
                                    linearLayout.addView(textView5, dve.t(-2, -2, 49, 10, 0, 10, 24));
                                }
                            }
                            f = 24.0f;
                            textView5.setText(format);
                            linearLayout.addView(textView5, dve.t(-2, -2, 49, 10, 0, 10, 24));
                        }
                        TLRPC.ChatInvite chatInvite8 = this.o1;
                        if ((chatInvite8.channel && !chatInvite8.megagroup) || (de2.T(chatInvite8.chat) && !this.o1.chat.megagroup)) {
                            z5 = true;
                        }
                        TextView textView6 = new TextView(getContext());
                        int L3 = hm.L(f);
                        int i8 = brb.Fi;
                        int v03 = brb.v0(i8, this.J0);
                        int i9 = brb.Hi;
                        int v04 = brb.v0(i9, this.J0);
                        hg0 i02 = brb.i0(L3, L3, L3, L3, v03, v04, v04);
                        wrb M3 = asb.M(i8);
                        wrb M4 = asb.M(i9);
                        textView6.setBackground(i02);
                        asb.j(textView6, i02, M3, M4, wqbVar);
                        s1f.b(textView6, 0.02f, 1.2f);
                        textView6.setEllipsize(TextUtils.TruncateAt.END);
                        textView6.setGravity(17);
                        textView6.setSingleLine(true);
                        textView6.setText(nd6.M0(z5 ? 2131746357 : 2131746356, null));
                        te4.w(textView6, brb.Ji, wqbVar, 1, 14.0f);
                        linearLayout.addView(textView6, dve.t(-1, 48, 8388611, 14, 0, 14, 14));
                        textView6.setOnClickListener(new lz(this, j, b));
                        return;
                    }
                    rw9Var = brb.g1;
                }
                yoaVar.i(rw9Var);
                TLRPC.ChatInvite chatInvite72 = this.o1;
                if (chatInvite72 == null) {
                }
                isEmpty = TextUtils.isEmpty(str3);
                TextView textView7 = new TextView(context);
                textView7.setTextSize(1, 13.0f);
                int i42 = brb.r5;
                asb.X(textView7, i42, wqbVar);
                textView7.setSingleLine(true);
                TextUtils.TruncateAt truncateAt2 = TextUtils.TruncateAt.END;
                textView7.setEllipsize(truncateAt2);
                if (z4) {
                }
                textView7.setText(lowerCase);
                linearLayout.addView(textView7, dve.t(-2, -2, 49, 10, 0, 10, !isEmpty ? 0 : i2));
                if (!isEmpty) {
                }
                chatInvite2 = this.o1;
                if (chatInvite2 != null) {
                }
                FrameLayout frameLayout22 = new FrameLayout(getContext());
                linearLayout.addView(frameLayout22, dve.o(-1, -2));
                RadialProgressView radialProgressView2 = new RadialProgressView(getContext(), wqbVar);
                this.r1 = radialProgressView2;
                int i52 = brb.Fi;
                radialProgressView2.setProgressColorKey(i52);
                radialProgressView2.setSize(hm.L(32.0f));
                radialProgressView2.setVisibility(4);
                frameLayout22.addView(radialProgressView2, dve.e(48, 48, 17));
                TextView textView32 = new TextView(getContext());
                this.q1 = textView32;
                int L22 = hm.L(24.0f);
                int v05 = brb.v0(i52, this.J0);
                int i62 = brb.Hi;
                int v022 = brb.v0(i62, this.J0);
                hg0 i03 = brb.i0(L22, L22, L22, L22, v05, v022, v022);
                wrb M5 = asb.M(i52);
                wrb M22 = asb.M(i62);
                textView32.setBackground(i03);
                asb.j(textView32, i03, M5, M22, wqbVar);
                textView32.setEllipsize(truncateAt2);
                textView32.setGravity(17);
                textView32.setSingleLine(true);
                textView32.setText(nd6.M0(z4 ? 2131745869 : 2131745865, null));
                asb.X(textView32, brb.Ji, wqbVar);
                textView32.setTextSize(1, 14.0f);
                textView32.setTypeface(hm.o());
                textView32.setOnClickListener(new View.OnClickListener() { // from class: cy5
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        final fy5 fy5Var = fy5.this;
                        TLRPC.Chat chat5 = fy5Var.p1;
                        final byte b2 = 0;
                        hm.d3(new Runnable() { // from class: dy5
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b22 = b2;
                                fy5 fy5Var2 = fy5Var;
                                switch (b22) {
                                    case 0:
                                        if (!fy5Var2.J) {
                                            fy5Var2.q1.setVisibility(4);
                                            fy5Var2.r1.setVisibility(0);
                                            break;
                                        }
                                        break;
                                    default:
                                        fy5Var2.dismiss();
                                        break;
                                }
                            }
                        }, 400L);
                        TLRPC.ChatInvite chatInvite82 = fy5Var.o1;
                        boolean z7 = z4;
                        if (chatInvite82 != null || chat5 == null) {
                            TLRPC.TL_messages_importChatInvite tL_messages_importChatInvite = new TLRPC.TL_messages_importChatInvite();
                            tL_messages_importChatInvite.hash = fy5Var.m1;
                            ConnectionsManager.getInstance(fy5Var.a).sendRequest(tL_messages_importChatInvite, new ha7(fy5Var, j, z7, tL_messages_importChatInvite), 2);
                        } else {
                            final byte b22 = 1;
                            ye7.t1(fy5Var.a).k(chat5.id, aec.h(fy5Var.a).f(), null, null, true, new Runnable() { // from class: dy5
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b222 = b22;
                                    fy5 fy5Var2 = fy5Var;
                                    switch (b222) {
                                        case 0:
                                            if (!fy5Var2.J) {
                                                fy5Var2.q1.setVisibility(4);
                                                fy5Var2.r1.setVisibility(0);
                                                break;
                                            }
                                            break;
                                        default:
                                            fy5Var2.dismiss();
                                            break;
                                    }
                                }
                            }, new t51((byte) 8, fy5Var, z7));
                        }
                    }
                });
                frameLayout22.addView(textView32, dve.t(-1, 48, 8388611, 14, 0, 14, 0));
                TextView textView42 = new TextView(getContext());
                textView42.setGravity(17);
                textView42.setTextSize(1, 14.0f);
                textView42.setText(nd6.M0(z4 ? 2131745867 : 2131745863, null));
                asb.X(textView42, i42, wqbVar);
                linearLayout.addView(textView42, dve.t(-1, -2, 48, 24, 17, 24, 15));
            }
            TLRPC.Chat chat5 = (TLRPC.Chat) tLObject;
            this.p1 = chat5;
            j2 = chat5.id;
        }
        str2 = str;
        j = j2;
        this.m1 = str2;
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        linearLayout2.setClickable(true);
        FrameLayout frameLayout3 = new FrameLayout(context);
        frameLayout3.addView(linearLayout2);
        NestedScrollView nestedScrollView2 = new NestedScrollView(context);
        nestedScrollView2.addView(frameLayout3);
        this.O = nestedScrollView2;
        ImageView imageView2 = new ImageView(context);
        imageView2.setBackground(brb.f0(brb.v0(brb.i6, this.J0), 1, -1));
        asb.s(imageView2, brb.Aj, wqbVar, PorterDuff.Mode.SRC_ATOP);
        imageView2.setImageResource(R.drawable.ic_layer_close);
        imageView2.setOnClickListener(new fc5(this, (byte) 15));
        int L4 = hm.L(8.0f);
        imageView2.setPadding(L4, L4, L4, L4);
        frameLayout3.addView(imageView2, dve.d(36, 36.0f, 8388661, 6.0f, 8.0f, 8.0f, 0.0f));
        df0 df0Var2 = new df0(context);
        df0Var2.setRoundRadius(hm.L(45.0f));
        linearLayout2.addView(df0Var2, dve.t(90, 90, 49, 0, 27, 0, 0));
        chatInvite = this.o1;
        if (chatInvite == null) {
        }
        yoa yoaVar2 = new yoa(context);
        yoaVar2.setTypeface(hm.o());
        yoaVar2.setTextSize(20);
        int i32 = brb.j5;
        asb.W(yoaVar2, i32, wqbVar);
        yoaVar2.l(str4, false);
        yoaVar2.setGravity(17);
        linearLayout2.addView(yoaVar2, dve.t(-2, -2, 49, 10, 10, 10, i <= 0 ? 0 : 20));
        if (!z) {
        }
        yoaVar2.i(rw9Var);
        TLRPC.ChatInvite chatInvite722 = this.o1;
        if (chatInvite722 == null) {
        }
        isEmpty = TextUtils.isEmpty(str3);
        TextView textView72 = new TextView(context);
        textView72.setTextSize(1, 13.0f);
        int i422 = brb.r5;
        asb.X(textView72, i422, wqbVar);
        textView72.setSingleLine(true);
        TextUtils.TruncateAt truncateAt22 = TextUtils.TruncateAt.END;
        textView72.setEllipsize(truncateAt22);
        if (z4) {
        }
        textView72.setText(lowerCase);
        linearLayout2.addView(textView72, dve.t(-2, -2, 49, 10, 0, 10, !isEmpty ? 0 : i2));
        if (!isEmpty) {
        }
        chatInvite2 = this.o1;
        if (chatInvite2 != null) {
        }
        FrameLayout frameLayout222 = new FrameLayout(getContext());
        linearLayout2.addView(frameLayout222, dve.o(-1, -2));
        RadialProgressView radialProgressView22 = new RadialProgressView(getContext(), wqbVar);
        this.r1 = radialProgressView22;
        int i522 = brb.Fi;
        radialProgressView22.setProgressColorKey(i522);
        radialProgressView22.setSize(hm.L(32.0f));
        radialProgressView22.setVisibility(4);
        frameLayout222.addView(radialProgressView22, dve.e(48, 48, 17));
        TextView textView322 = new TextView(getContext());
        this.q1 = textView322;
        int L222 = hm.L(24.0f);
        int v052 = brb.v0(i522, this.J0);
        int i622 = brb.Hi;
        int v0222 = brb.v0(i622, this.J0);
        hg0 i032 = brb.i0(L222, L222, L222, L222, v052, v0222, v0222);
        wrb M52 = asb.M(i522);
        wrb M222 = asb.M(i622);
        textView322.setBackground(i032);
        asb.j(textView322, i032, M52, M222, wqbVar);
        textView322.setEllipsize(truncateAt22);
        textView322.setGravity(17);
        textView322.setSingleLine(true);
        textView322.setText(nd6.M0(z4 ? 2131745869 : 2131745865, null));
        asb.X(textView322, brb.Ji, wqbVar);
        textView322.setTextSize(1, 14.0f);
        textView322.setTypeface(hm.o());
        textView322.setOnClickListener(new View.OnClickListener() { // from class: cy5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                final fy5 fy5Var = fy5.this;
                TLRPC.Chat chat52 = fy5Var.p1;
                final byte b2 = 0;
                hm.d3(new Runnable() { // from class: dy5
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b222 = b2;
                        fy5 fy5Var2 = fy5Var;
                        switch (b222) {
                            case 0:
                                if (!fy5Var2.J) {
                                    fy5Var2.q1.setVisibility(4);
                                    fy5Var2.r1.setVisibility(0);
                                    break;
                                }
                                break;
                            default:
                                fy5Var2.dismiss();
                                break;
                        }
                    }
                }, 400L);
                TLRPC.ChatInvite chatInvite82 = fy5Var.o1;
                boolean z7 = z4;
                if (chatInvite82 != null || chat52 == null) {
                    TLRPC.TL_messages_importChatInvite tL_messages_importChatInvite = new TLRPC.TL_messages_importChatInvite();
                    tL_messages_importChatInvite.hash = fy5Var.m1;
                    ConnectionsManager.getInstance(fy5Var.a).sendRequest(tL_messages_importChatInvite, new ha7(fy5Var, j, z7, tL_messages_importChatInvite), 2);
                } else {
                    final byte b22 = 1;
                    ye7.t1(fy5Var.a).k(chat52.id, aec.h(fy5Var.a).f(), null, null, true, new Runnable() { // from class: dy5
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b222 = b22;
                            fy5 fy5Var2 = fy5Var;
                            switch (b222) {
                                case 0:
                                    if (!fy5Var2.J) {
                                        fy5Var2.q1.setVisibility(4);
                                        fy5Var2.r1.setVisibility(0);
                                        break;
                                    }
                                    break;
                                default:
                                    fy5Var2.dismiss();
                                    break;
                            }
                        }
                    }, new t51((byte) 8, fy5Var, z7));
                }
            }
        });
        frameLayout222.addView(textView322, dve.t(-1, 48, 8388611, 14, 0, 14, 0));
        TextView textView422 = new TextView(getContext());
        textView422.setGravity(17);
        textView422.setTextSize(1, 14.0f);
        textView422.setText(nd6.M0(z4 ? 2131745867 : 2131745863, null));
        asb.X(textView422, i422, wqbVar);
        linearLayout2.addView(textView422, dve.t(-1, -2, 48, 24, 17, 24, 15));
    }

    public static CharSequence E0(TextView textView, TLRPC.ChatInvite chatInvite, int i) {
        String str = chatInvite.participants.get(i).first_name;
        if (str == null) {
            str = "";
        }
        return TextUtils.ellipsize(str.trim(), textView.getPaint(), hm.L(120.0f), TextUtils.TruncateAt.END);
    }

    public static void F0(Context context, e eVar, d41 d41Var, boolean z) {
        if (context == null) {
            if (eVar != null) {
                eVar.getContext();
                return;
            }
            return;
        }
        if (d41Var == null) {
            d41Var = d41.b0(eVar);
        }
        s31 s31Var = new s31(context, eVar.getResourceProvider());
        s31Var.a.f(R.raw.timer_3, 28, 28, null);
        s31Var.b.setText(nd6.M0(2131745856, null));
        s31Var.c.setText(z ? nd6.M0(2131745866, null) : nd6.M0(2131745862, null));
        d41Var.b(s31Var, 2750).j();
    }

    @Override // my0
    public final void q0() {
        int v0;
        super.q0();
        try {
            if (this.H0 != this.l1 || (v0 = brb.v0(brb.d6, this.J0)) == this.H0) {
                return;
            }
            K(v0);
            this.l1 = this.H0;
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }
}
