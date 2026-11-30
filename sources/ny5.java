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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class ny5 extends nx0 {
    public static final /* synthetic */ int t1 = 0;
    public int l1;
    public final String m1;
    public final e n1;
    public final TLRPC.ChatInvite o1;
    public final TLRPC.Chat p1;
    public final TextView q1;
    public final RadialProgressView r1;
    public e31 s1;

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
    public ny5(Context context, TLObject tLObject, String str, e eVar, trb trbVar) {
        super(1, trbVar, context, false);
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
        px9 px9Var;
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
        L(xrb.d6);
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
                imageView.setBackground(xrb.f0(xrb.v0(xrb.i6, this.J0), 1, -1));
                vsb.s(imageView, xrb.Aj, trbVar, PorterDuff.Mode.SRC_ATOP);
                imageView.setImageResource(R.drawable.ic_layer_close);
                imageView.setOnClickListener(new uc5(this, (byte) 14));
                int M = hl.M(8.0f);
                imageView.setPadding(M, M, M, M);
                frameLayout.addView(imageView, rwe.d(36, 36.0f, 8388661, 6.0f, 8.0f, 8.0f, 0.0f));
                de0 de0Var = new de0(context);
                de0Var.setRoundRadius(hl.M(45.0f));
                linearLayout.addView(de0Var, rwe.t(90, 90, 49, 0, 27, 0, 0));
                chatInvite = this.o1;
                if (chatInvite == null) {
                    if (chatInvite.chat != null) {
                        rb0 rb0Var = new rb0(this.o1.chat);
                        TLRPC.ChatInvite chatInvite4 = this.o1;
                        TLRPC.Chat chat2 = chatInvite4.chat;
                        str5 = chat2.title;
                        i = chat2.participants_count;
                        de0Var.a.U(chat2, rb0Var, chatInvite4);
                        de0Var.f();
                    } else {
                        rb0 rb0Var2 = new rb0((trb) null);
                        rb0Var2.j(0L, this.o1.title, null, null);
                        TLRPC.ChatInvite chatInvite5 = this.o1;
                        String str6 = chatInvite5.title;
                        i = chatInvite5.participants_count;
                        de0Var.n(mp5.i(zc4.x(chatInvite5.photo.sizes, 50, false, null, false), this.o1.photo), "50_50", rb0Var2, this.o1);
                        str5 = str6;
                    }
                    TLRPC.ChatInvite chatInvite6 = this.o1;
                    str3 = chatInvite6.about;
                    z2 = chatInvite6.verified;
                    z3 = chatInvite6.fake;
                    z = chatInvite6.scam;
                    str4 = str5;
                } else if (this.p1 != null) {
                    rb0 rb0Var3 = new rb0(this.p1);
                    String str7 = this.p1.title;
                    TLRPC.ChatFull N0 = ef7.s1(this.a).N0(this.p1.id);
                    String str8 = N0 != null ? N0.about : null;
                    i = Math.max(this.p1.participants_count, N0 != null ? N0.participants_count : 0);
                    TLRPC.Chat chat3 = this.p1;
                    de0Var.a.U(chat3, rb0Var3, chat3);
                    de0Var.f();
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
                xpa xpaVar = new xpa(context);
                xpaVar.setTypeface(hl.o());
                xpaVar.setTextSize(20);
                int i3 = xrb.j5;
                vsb.W(xpaVar, i3, trbVar);
                xpaVar.l(str4, false);
                xpaVar.setGravity(17);
                linearLayout.addView(xpaVar, rwe.t(-2, -2, 49, 10, 10, 10, i <= 0 ? 0 : 20));
                if (!z) {
                    px9Var = xrb.f1;
                } else {
                    if (!z3) {
                        if (z2) {
                            xpaVar.i(new jn2(xrb.e1, xrb.i1));
                        }
                        TLRPC.ChatInvite chatInvite7 = this.o1;
                        z4 = (chatInvite7 == null && ((chatInvite7.channel && !chatInvite7.megagroup) || gd2.V(chatInvite7.chat))) || (gd2.T(this.p1) && !this.p1.megagroup);
                        isEmpty = TextUtils.isEmpty(str3);
                        TextView textView = new TextView(context);
                        textView.setTextSize(1, 13.0f);
                        int i4 = xrb.r5;
                        vsb.X(textView, i4, trbVar);
                        textView.setSingleLine(true);
                        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                        textView.setEllipsize(truncateAt);
                        if (z4) {
                            lowerCase = xd6.M0(2131752291, null).toLowerCase();
                            i2 = 20;
                        } else {
                            i2 = 20;
                            lowerCase = xd6.M0(2131748387, null).toLowerCase();
                        }
                        textView.setText(lowerCase);
                        linearLayout.addView(textView, rwe.t(-2, -2, 49, 10, 0, 10, !isEmpty ? 0 : i2));
                        if (!isEmpty) {
                            TextView textView2 = new TextView(context);
                            textView2.setGravity(17);
                            textView2.setText(str3);
                            vsb.X(textView2, i3, trbVar);
                            textView2.setTextSize(1, 15.0f);
                            linearLayout.addView(textView2, rwe.t(-1, -2, 48, 24, 10, 24, 20));
                        }
                        chatInvite2 = this.o1;
                        if (chatInvite2 != null || chatInvite2.request_needed) {
                            FrameLayout frameLayout2 = new FrameLayout(getContext());
                            linearLayout.addView(frameLayout2, rwe.o(-1, -2));
                            RadialProgressView radialProgressView = new RadialProgressView(getContext(), trbVar);
                            this.r1 = radialProgressView;
                            int i5 = xrb.Fi;
                            radialProgressView.setProgressColorKey(i5);
                            radialProgressView.setSize(hl.M(32.0f));
                            radialProgressView.setVisibility(4);
                            frameLayout2.addView(radialProgressView, rwe.e(48, 48, 17));
                            TextView textView3 = new TextView(getContext());
                            this.q1 = textView3;
                            int M2 = hl.M(24.0f);
                            int v0 = xrb.v0(i5, this.J0);
                            int i6 = xrb.Hi;
                            int v02 = xrb.v0(i6, this.J0);
                            hf0 i0 = xrb.i0(M2, M2, M2, M2, v0, v02, v02);
                            rsb M3 = vsb.M(i5);
                            rsb M4 = vsb.M(i6);
                            textView3.setBackground(i0);
                            vsb.j(textView3, i0, M3, M4, trbVar);
                            textView3.setEllipsize(truncateAt);
                            textView3.setGravity(17);
                            textView3.setSingleLine(true);
                            textView3.setText(xd6.M0(z4 ? 2131745893 : 2131745889, null));
                            vsb.X(textView3, xrb.Ji, trbVar);
                            textView3.setTextSize(1, 14.0f);
                            textView3.setTypeface(hl.o());
                            textView3.setOnClickListener(new View.OnClickListener() { // from class: ky5
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    final ny5 ny5Var = ny5.this;
                                    TLRPC.Chat chat5 = ny5Var.p1;
                                    final byte b = 0;
                                    hl.e3(new Runnable() { // from class: ly5
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b2 = b;
                                            ny5 ny5Var2 = ny5Var;
                                            switch (b2) {
                                                case 0:
                                                    if (!ny5Var2.J) {
                                                        ny5Var2.q1.setVisibility(4);
                                                        ny5Var2.r1.setVisibility(0);
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    ny5Var2.dismiss();
                                                    break;
                                            }
                                        }
                                    }, 400L);
                                    TLRPC.ChatInvite chatInvite8 = ny5Var.o1;
                                    boolean z7 = z4;
                                    if (chatInvite8 != null || chat5 == null) {
                                        TLRPC.TL_messages_importChatInvite tL_messages_importChatInvite = new TLRPC.TL_messages_importChatInvite();
                                        tL_messages_importChatInvite.hash = ny5Var.m1;
                                        ConnectionsManager.getInstance(ny5Var.a).sendRequest(tL_messages_importChatInvite, new na7(ny5Var, j, z7, tL_messages_importChatInvite), 2);
                                    } else {
                                        final byte b2 = 1;
                                        ef7.s1(ny5Var.a).k(chat5.id, wec.h(ny5Var.a).f(), null, null, true, new Runnable() { // from class: ly5
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b22 = b2;
                                                ny5 ny5Var2 = ny5Var;
                                                switch (b22) {
                                                    case 0:
                                                        if (!ny5Var2.J) {
                                                            ny5Var2.q1.setVisibility(4);
                                                            ny5Var2.r1.setVisibility(0);
                                                            break;
                                                        }
                                                        break;
                                                    default:
                                                        ny5Var2.dismiss();
                                                        break;
                                                }
                                            }
                                        }, new u41((byte) 8, ny5Var, z7));
                                    }
                                }
                            });
                            frameLayout2.addView(textView3, rwe.t(-1, 48, 8388611, 14, 0, 14, 0));
                            TextView textView4 = new TextView(getContext());
                            textView4.setGravity(17);
                            textView4.setTextSize(1, 14.0f);
                            textView4.setText(xd6.M0(z4 ? 2131745891 : 2131745887, null));
                            vsb.X(textView4, i4, trbVar);
                            linearLayout.addView(textView4, rwe.t(-1, -2, 48, 24, 17, 24, 15));
                        }
                        byte b = 3;
                        if (chatInvite2.participants.isEmpty()) {
                            f = 24.0f;
                            z5 = false;
                        } else {
                            int min = Math.min(this.o1.participants.size(), 3);
                            jc0 jc0Var = new jc0(context, false);
                            jc0Var.setAvatarsTextSize(hl.M(20.0f));
                            jc0Var.setSize(hl.M(38.0f));
                            jc0Var.setCount(min);
                            jc0Var.setStepFactor(0.65f);
                            for (int i7 = 0; i7 < min; i7++) {
                                jc0Var.b(i7, wec.t0, this.o1.participants.get(i7));
                            }
                            jc0Var.a(false);
                            linearLayout.addView(jc0Var, rwe.t((int) (((min - 1) * 25.699999f) + 38.0f), 44, 17, 0, 2, 0, 4));
                            TextView textView5 = new TextView(context);
                            textView5.setTextSize(1, 13.0f);
                            vsb.X(textView5, xrb.r5, trbVar);
                            textView5.setGravity(17);
                            if (min == 1) {
                                z5 = false;
                                format = E0(textView5, this.o1, 0).toString();
                            } else {
                                z5 = false;
                                if (min == 2) {
                                    format = xd6.a0("RequestToJoinMembersTwo", null, 2131745881, E0(textView5, this.o1, 0), E0(textView5, this.o1, 1));
                                } else {
                                    if (i == 3) {
                                        f = 24.0f;
                                        format = xd6.a0("RequestToJoinMembersThree", null, 2131745882, E0(textView5, this.o1, 0), E0(textView5, this.o1, 1), E0(textView5, this.o1, 2));
                                        z5 = false;
                                    } else {
                                        f = 24.0f;
                                        int max = Math.max(i - min, 2);
                                        z5 = false;
                                        format = String.format(xd6.J0(max, "RequestToJoinMembersAll"), E0(textView5, this.o1, 0), E0(textView5, this.o1, 1), Integer.valueOf(max));
                                    }
                                    textView5.setText(format);
                                    linearLayout.addView(textView5, rwe.t(-2, -2, 49, 10, 0, 10, 24));
                                }
                            }
                            f = 24.0f;
                            textView5.setText(format);
                            linearLayout.addView(textView5, rwe.t(-2, -2, 49, 10, 0, 10, 24));
                        }
                        TLRPC.ChatInvite chatInvite8 = this.o1;
                        if ((chatInvite8.channel && !chatInvite8.megagroup) || (gd2.T(chatInvite8.chat) && !this.o1.chat.megagroup)) {
                            z5 = true;
                        }
                        TextView textView6 = new TextView(getContext());
                        int M5 = hl.M(f);
                        int i8 = xrb.Fi;
                        int v03 = xrb.v0(i8, this.J0);
                        int i9 = xrb.Hi;
                        int v04 = xrb.v0(i9, this.J0);
                        hf0 i02 = xrb.i0(M5, M5, M5, M5, v03, v04, v04);
                        rsb M6 = vsb.M(i8);
                        rsb M7 = vsb.M(i9);
                        textView6.setBackground(i02);
                        vsb.j(textView6, i02, M6, M7, trbVar);
                        c3f.b(textView6, 0.02f, 1.2f);
                        textView6.setEllipsize(TextUtils.TruncateAt.END);
                        textView6.setGravity(17);
                        textView6.setSingleLine(true);
                        textView6.setText(xd6.M0(z5 ? 2131746381 : 2131746380, null));
                        se4.x(textView6, xrb.Ji, trbVar, 1, 14.0f);
                        linearLayout.addView(textView6, rwe.t(-1, 48, 8388611, 14, 0, 14, 14));
                        textView6.setOnClickListener(new ly(this, j, b));
                        return;
                    }
                    px9Var = xrb.g1;
                }
                xpaVar.i(px9Var);
                TLRPC.ChatInvite chatInvite72 = this.o1;
                if (chatInvite72 == null) {
                }
                isEmpty = TextUtils.isEmpty(str3);
                TextView textView7 = new TextView(context);
                textView7.setTextSize(1, 13.0f);
                int i42 = xrb.r5;
                vsb.X(textView7, i42, trbVar);
                textView7.setSingleLine(true);
                TextUtils.TruncateAt truncateAt2 = TextUtils.TruncateAt.END;
                textView7.setEllipsize(truncateAt2);
                if (z4) {
                }
                textView7.setText(lowerCase);
                linearLayout.addView(textView7, rwe.t(-2, -2, 49, 10, 0, 10, !isEmpty ? 0 : i2));
                if (!isEmpty) {
                }
                chatInvite2 = this.o1;
                if (chatInvite2 != null) {
                }
                FrameLayout frameLayout22 = new FrameLayout(getContext());
                linearLayout.addView(frameLayout22, rwe.o(-1, -2));
                RadialProgressView radialProgressView2 = new RadialProgressView(getContext(), trbVar);
                this.r1 = radialProgressView2;
                int i52 = xrb.Fi;
                radialProgressView2.setProgressColorKey(i52);
                radialProgressView2.setSize(hl.M(32.0f));
                radialProgressView2.setVisibility(4);
                frameLayout22.addView(radialProgressView2, rwe.e(48, 48, 17));
                TextView textView32 = new TextView(getContext());
                this.q1 = textView32;
                int M22 = hl.M(24.0f);
                int v05 = xrb.v0(i52, this.J0);
                int i62 = xrb.Hi;
                int v022 = xrb.v0(i62, this.J0);
                hf0 i03 = xrb.i0(M22, M22, M22, M22, v05, v022, v022);
                rsb M32 = vsb.M(i52);
                rsb M42 = vsb.M(i62);
                textView32.setBackground(i03);
                vsb.j(textView32, i03, M32, M42, trbVar);
                textView32.setEllipsize(truncateAt2);
                textView32.setGravity(17);
                textView32.setSingleLine(true);
                textView32.setText(xd6.M0(z4 ? 2131745893 : 2131745889, null));
                vsb.X(textView32, xrb.Ji, trbVar);
                textView32.setTextSize(1, 14.0f);
                textView32.setTypeface(hl.o());
                textView32.setOnClickListener(new View.OnClickListener() { // from class: ky5
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        final ny5 ny5Var = ny5.this;
                        TLRPC.Chat chat5 = ny5Var.p1;
                        final byte b2 = 0;
                        hl.e3(new Runnable() { // from class: ly5
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b22 = b2;
                                ny5 ny5Var2 = ny5Var;
                                switch (b22) {
                                    case 0:
                                        if (!ny5Var2.J) {
                                            ny5Var2.q1.setVisibility(4);
                                            ny5Var2.r1.setVisibility(0);
                                            break;
                                        }
                                        break;
                                    default:
                                        ny5Var2.dismiss();
                                        break;
                                }
                            }
                        }, 400L);
                        TLRPC.ChatInvite chatInvite82 = ny5Var.o1;
                        boolean z7 = z4;
                        if (chatInvite82 != null || chat5 == null) {
                            TLRPC.TL_messages_importChatInvite tL_messages_importChatInvite = new TLRPC.TL_messages_importChatInvite();
                            tL_messages_importChatInvite.hash = ny5Var.m1;
                            ConnectionsManager.getInstance(ny5Var.a).sendRequest(tL_messages_importChatInvite, new na7(ny5Var, j, z7, tL_messages_importChatInvite), 2);
                        } else {
                            final byte b22 = 1;
                            ef7.s1(ny5Var.a).k(chat5.id, wec.h(ny5Var.a).f(), null, null, true, new Runnable() { // from class: ly5
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b222 = b22;
                                    ny5 ny5Var2 = ny5Var;
                                    switch (b222) {
                                        case 0:
                                            if (!ny5Var2.J) {
                                                ny5Var2.q1.setVisibility(4);
                                                ny5Var2.r1.setVisibility(0);
                                                break;
                                            }
                                            break;
                                        default:
                                            ny5Var2.dismiss();
                                            break;
                                    }
                                }
                            }, new u41((byte) 8, ny5Var, z7));
                        }
                    }
                });
                frameLayout22.addView(textView32, rwe.t(-1, 48, 8388611, 14, 0, 14, 0));
                TextView textView42 = new TextView(getContext());
                textView42.setGravity(17);
                textView42.setTextSize(1, 14.0f);
                textView42.setText(xd6.M0(z4 ? 2131745891 : 2131745887, null));
                vsb.X(textView42, i42, trbVar);
                linearLayout.addView(textView42, rwe.t(-1, -2, 48, 24, 17, 24, 15));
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
        imageView2.setBackground(xrb.f0(xrb.v0(xrb.i6, this.J0), 1, -1));
        vsb.s(imageView2, xrb.Aj, trbVar, PorterDuff.Mode.SRC_ATOP);
        imageView2.setImageResource(R.drawable.ic_layer_close);
        imageView2.setOnClickListener(new uc5(this, (byte) 14));
        int M8 = hl.M(8.0f);
        imageView2.setPadding(M8, M8, M8, M8);
        frameLayout3.addView(imageView2, rwe.d(36, 36.0f, 8388661, 6.0f, 8.0f, 8.0f, 0.0f));
        de0 de0Var2 = new de0(context);
        de0Var2.setRoundRadius(hl.M(45.0f));
        linearLayout2.addView(de0Var2, rwe.t(90, 90, 49, 0, 27, 0, 0));
        chatInvite = this.o1;
        if (chatInvite == null) {
        }
        xpa xpaVar2 = new xpa(context);
        xpaVar2.setTypeface(hl.o());
        xpaVar2.setTextSize(20);
        int i32 = xrb.j5;
        vsb.W(xpaVar2, i32, trbVar);
        xpaVar2.l(str4, false);
        xpaVar2.setGravity(17);
        linearLayout2.addView(xpaVar2, rwe.t(-2, -2, 49, 10, 10, 10, i <= 0 ? 0 : 20));
        if (!z) {
        }
        xpaVar2.i(px9Var);
        TLRPC.ChatInvite chatInvite722 = this.o1;
        if (chatInvite722 == null) {
        }
        isEmpty = TextUtils.isEmpty(str3);
        TextView textView72 = new TextView(context);
        textView72.setTextSize(1, 13.0f);
        int i422 = xrb.r5;
        vsb.X(textView72, i422, trbVar);
        textView72.setSingleLine(true);
        TextUtils.TruncateAt truncateAt22 = TextUtils.TruncateAt.END;
        textView72.setEllipsize(truncateAt22);
        if (z4) {
        }
        textView72.setText(lowerCase);
        linearLayout2.addView(textView72, rwe.t(-2, -2, 49, 10, 0, 10, !isEmpty ? 0 : i2));
        if (!isEmpty) {
        }
        chatInvite2 = this.o1;
        if (chatInvite2 != null) {
        }
        FrameLayout frameLayout222 = new FrameLayout(getContext());
        linearLayout2.addView(frameLayout222, rwe.o(-1, -2));
        RadialProgressView radialProgressView22 = new RadialProgressView(getContext(), trbVar);
        this.r1 = radialProgressView22;
        int i522 = xrb.Fi;
        radialProgressView22.setProgressColorKey(i522);
        radialProgressView22.setSize(hl.M(32.0f));
        radialProgressView22.setVisibility(4);
        frameLayout222.addView(radialProgressView22, rwe.e(48, 48, 17));
        TextView textView322 = new TextView(getContext());
        this.q1 = textView322;
        int M222 = hl.M(24.0f);
        int v052 = xrb.v0(i522, this.J0);
        int i622 = xrb.Hi;
        int v0222 = xrb.v0(i622, this.J0);
        hf0 i032 = xrb.i0(M222, M222, M222, M222, v052, v0222, v0222);
        rsb M322 = vsb.M(i522);
        rsb M422 = vsb.M(i622);
        textView322.setBackground(i032);
        vsb.j(textView322, i032, M322, M422, trbVar);
        textView322.setEllipsize(truncateAt22);
        textView322.setGravity(17);
        textView322.setSingleLine(true);
        textView322.setText(xd6.M0(z4 ? 2131745893 : 2131745889, null));
        vsb.X(textView322, xrb.Ji, trbVar);
        textView322.setTextSize(1, 14.0f);
        textView322.setTypeface(hl.o());
        textView322.setOnClickListener(new View.OnClickListener() { // from class: ky5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                final ny5 ny5Var = ny5.this;
                TLRPC.Chat chat52 = ny5Var.p1;
                final byte b2 = 0;
                hl.e3(new Runnable() { // from class: ly5
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b222 = b2;
                        ny5 ny5Var2 = ny5Var;
                        switch (b222) {
                            case 0:
                                if (!ny5Var2.J) {
                                    ny5Var2.q1.setVisibility(4);
                                    ny5Var2.r1.setVisibility(0);
                                    break;
                                }
                                break;
                            default:
                                ny5Var2.dismiss();
                                break;
                        }
                    }
                }, 400L);
                TLRPC.ChatInvite chatInvite82 = ny5Var.o1;
                boolean z7 = z4;
                if (chatInvite82 != null || chat52 == null) {
                    TLRPC.TL_messages_importChatInvite tL_messages_importChatInvite = new TLRPC.TL_messages_importChatInvite();
                    tL_messages_importChatInvite.hash = ny5Var.m1;
                    ConnectionsManager.getInstance(ny5Var.a).sendRequest(tL_messages_importChatInvite, new na7(ny5Var, j, z7, tL_messages_importChatInvite), 2);
                } else {
                    final byte b22 = 1;
                    ef7.s1(ny5Var.a).k(chat52.id, wec.h(ny5Var.a).f(), null, null, true, new Runnable() { // from class: ly5
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b222 = b22;
                            ny5 ny5Var2 = ny5Var;
                            switch (b222) {
                                case 0:
                                    if (!ny5Var2.J) {
                                        ny5Var2.q1.setVisibility(4);
                                        ny5Var2.r1.setVisibility(0);
                                        break;
                                    }
                                    break;
                                default:
                                    ny5Var2.dismiss();
                                    break;
                            }
                        }
                    }, new u41((byte) 8, ny5Var, z7));
                }
            }
        });
        frameLayout222.addView(textView322, rwe.t(-1, 48, 8388611, 14, 0, 14, 0));
        TextView textView422 = new TextView(getContext());
        textView422.setGravity(17);
        textView422.setTextSize(1, 14.0f);
        textView422.setText(xd6.M0(z4 ? 2131745891 : 2131745887, null));
        vsb.X(textView422, i422, trbVar);
        linearLayout2.addView(textView422, rwe.t(-1, -2, 48, 24, 17, 24, 15));
    }

    public static CharSequence E0(TextView textView, TLRPC.ChatInvite chatInvite, int i) {
        String str = chatInvite.participants.get(i).first_name;
        if (str == null) {
            str = "";
        }
        return TextUtils.ellipsize(str.trim(), textView.getPaint(), hl.M(120.0f), TextUtils.TruncateAt.END);
    }

    public static void F0(Context context, e eVar, e31 e31Var, boolean z) {
        if (context == null) {
            if (eVar != null) {
                eVar.getContext();
                return;
            }
            return;
        }
        if (e31Var == null) {
            e31Var = e31.b0(eVar);
        }
        t21 t21Var = new t21(context, eVar.getResourceProvider());
        t21Var.a.f(R.raw.timer_3, 28, 28, null);
        t21Var.b.setText(xd6.M0(2131745880, null));
        t21Var.c.setText(z ? xd6.M0(2131745890, null) : xd6.M0(2131745886, null));
        e31Var.b(t21Var, 2750).j();
    }

    @Override // nx0
    public final void q0() {
        int v0;
        super.q0();
        try {
            if (this.H0 != this.l1 || (v0 = xrb.v0(xrb.d6, this.J0)) == this.H0) {
                return;
            }
            K(v0);
            this.l1 = this.H0;
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }
}
