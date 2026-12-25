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
import org.telegram.tlgen.TLMethod_messages_importChatInvite;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.RadialProgressView;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class i96 extends h01 {
    public static final /* synthetic */ int s1 = 0;
    public int k1;
    public final String l1;
    public final e m1;
    public final TLRPC.ChatInvite n1;
    public final TLRPC.Chat o1;
    public final TextView p1;
    public final RadialProgressView q1;
    public b61 r1;

    /* JADX WARN: Removed duplicated region for block: B:101:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0211  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x022f  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0249  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x027c  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x04bb  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x050c  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0511  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x04c0  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0232  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x021e  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x00d6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public i96(Context context, TLObject tLObject, String str, e eVar, z6c z6cVar) {
        super(1, z6cVar, context, false);
        String str2;
        final long j;
        long j2;
        TLRPC.ChatInvite chatInvite;
        int i;
        boolean z;
        boolean z2;
        boolean z3;
        int i2;
        String str3;
        String str4;
        cba cbaVar;
        final boolean z4;
        boolean isEmpty;
        TLRPC.ChatInvite chatInvite2;
        boolean z5;
        String format;
        this.x0 = false;
        this.w0 = false;
        H(d7c.X5);
        this.k1 = this.I0;
        this.m1 = eVar;
        if (tLObject instanceof TLRPC.ChatInvite) {
            TLRPC.ChatInvite chatInvite3 = (TLRPC.ChatInvite) tLObject;
            this.n1 = chatInvite3;
            TLRPC.Chat chat = chatInvite3.chat;
            j2 = chat != null ? -chat.id : 0L;
        } else {
            if (!(tLObject instanceof TLRPC.Chat)) {
                str2 = str;
                j = 0;
                this.l1 = str2;
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(1);
                linearLayout.setClickable(true);
                FrameLayout frameLayout = new FrameLayout(context);
                frameLayout.addView(linearLayout);
                NestedScrollView nestedScrollView = new NestedScrollView(context);
                nestedScrollView.addView(frameLayout);
                this.Q = nestedScrollView;
                ImageView imageView = new ImageView(context);
                imageView.setBackground(d7c.d0(d7c.u0(d7c.c6, this.K0), 1, -1));
                f8c.s(imageView, d7c.sj, z6cVar, PorterDuff.Mode.SRC_ATOP);
                imageView.setImageResource(R.drawable.ic_layer_close);
                imageView.setOnClickListener(new w75(this, (byte) 20));
                int M = cn.M(8.0f);
                imageView.setPadding(M, M, M, M);
                frameLayout.addView(imageView, eff.d(36, 36.0f, 8388661, 6.0f, 8.0f, 8.0f, 0.0f));
                yg0 yg0Var = new yg0(context);
                yg0Var.setRoundRadius(cn.M(45.0f));
                linearLayout.addView(yg0Var, eff.t(90, 90, 49, 0, 27, 0, 0));
                chatInvite = this.n1;
                if (chatInvite == null) {
                    if (chatInvite.chat != null) {
                        le0 le0Var = new le0(this.n1.chat);
                        TLRPC.ChatInvite chatInvite4 = this.n1;
                        TLRPC.Chat chat2 = chatInvite4.chat;
                        String str5 = chat2.title;
                        i2 = chat2.participants_count;
                        yg0Var.a.T(chat2, le0Var, chatInvite4);
                        yg0Var.f();
                        str4 = str5;
                        i = 20;
                    } else {
                        le0 le0Var2 = new le0((z6c) null);
                        i = 20;
                        le0Var2.j(0L, this.n1.title, null, null);
                        TLRPC.ChatInvite chatInvite5 = this.n1;
                        String str6 = chatInvite5.title;
                        i2 = chatInvite5.participants_count;
                        yg0Var.m(tz5.i(mk4.y(chatInvite5.photo.sizes, 50, false, null, false), this.n1.photo), "50_50", le0Var2, this.n1);
                        str4 = str6;
                    }
                    TLRPC.ChatInvite chatInvite6 = this.n1;
                    str3 = chatInvite6.about;
                    z2 = chatInvite6.verified;
                    z3 = chatInvite6.fake;
                    z = chatInvite6.scam;
                } else {
                    i = 20;
                    if (this.o1 != null) {
                        le0 le0Var3 = new le0(this.o1);
                        str4 = this.o1.title;
                        TLRPC.ChatFull P0 = cq7.w1(this.a).P0(this.o1.id);
                        String str7 = P0 != null ? P0.about : null;
                        i2 = Math.max(this.o1.participants_count, P0 != null ? P0.participants_count : 0);
                        TLRPC.Chat chat3 = this.o1;
                        yg0Var.a.T(chat3, le0Var3, chat3);
                        yg0Var.f();
                        TLRPC.Chat chat4 = this.o1;
                        z2 = chat4.verified;
                        boolean z6 = chat4.fake;
                        z = chat4.scam;
                        String str8 = str7;
                        z3 = z6;
                        str3 = str8;
                    } else {
                        z = false;
                        z2 = false;
                        z3 = false;
                        i2 = 0;
                        str3 = null;
                        str4 = null;
                    }
                }
                q4b q4bVar = new q4b(context);
                q4bVar.setTypeface(cn.o());
                q4bVar.setTextSize(i);
                int i3 = d7c.d5;
                f8c.W(q4bVar, i3, z6cVar);
                q4bVar.l(str4, false);
                q4bVar.setGravity(17);
                linearLayout.addView(q4bVar, eff.t(-2, -2, 49, 10, 10, 10, i2 <= 0 ? 0 : i));
                if (!z) {
                    cbaVar = d7c.d1;
                } else {
                    if (!z3) {
                        if (z2) {
                            q4bVar.i(new qr2(d7c.c1, d7c.g1));
                        }
                        TLRPC.ChatInvite chatInvite7 = this.n1;
                        z4 = (chatInvite7 == null && ((chatInvite7.channel && !chatInvite7.megagroup) || fh2.V(chatInvite7.chat))) || (fh2.T(this.o1) && !this.o1.megagroup);
                        isEmpty = TextUtils.isEmpty(str3);
                        TextView k = hd9.k(context, 1, 13.0f);
                        int i4 = d7c.l5;
                        f8c.X(k, i4, z6cVar);
                        k.setSingleLine(true);
                        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                        k.setEllipsize(truncateAt);
                        k.setText(z4 ? uo6.M0(2131752258, null).toLowerCase() : uo6.M0(2131748280, null).toLowerCase());
                        linearLayout.addView(k, eff.t(-2, -2, 49, 10, 0, 10, !isEmpty ? 0 : 20));
                        if (!isEmpty) {
                            TextView textView = new TextView(context);
                            textView.setGravity(17);
                            textView.setText(str3);
                            f8c.X(textView, i3, z6cVar);
                            textView.setTextSize(1, 15.0f);
                            linearLayout.addView(textView, eff.t(-1, -2, 48, 24, 10, 24, 20));
                        }
                        chatInvite2 = this.n1;
                        if (chatInvite2 != null || chatInvite2.request_needed) {
                            FrameLayout frameLayout2 = new FrameLayout(getContext());
                            linearLayout.addView(frameLayout2, eff.o(-1, -2));
                            RadialProgressView radialProgressView = new RadialProgressView(getContext(), z6cVar);
                            this.q1 = radialProgressView;
                            int i5 = d7c.xi;
                            radialProgressView.setProgressColorKey(i5);
                            radialProgressView.setSize(cn.M(32.0f));
                            radialProgressView.setVisibility(4);
                            frameLayout2.addView(radialProgressView, eff.e(48, 48, 17));
                            TextView textView2 = new TextView(getContext());
                            this.p1 = textView2;
                            int M2 = cn.M(24.0f);
                            int u0 = d7c.u0(i5, this.K0);
                            int i6 = d7c.zi;
                            int u02 = d7c.u0(i6, this.K0);
                            k3a h0 = d7c.h0(M2, M2, M2, M2, u0, u02, u02);
                            b8c M3 = f8c.M(i5);
                            b8c M4 = f8c.M(i6);
                            textView2.setBackground(h0);
                            f8c.j(textView2, h0, M3, M4, z6cVar);
                            textView2.setEllipsize(truncateAt);
                            textView2.setGravity(17);
                            textView2.setSingleLine(true);
                            textView2.setText(uo6.M0(z4 ? 2131745736 : 2131745732, null));
                            f8c.X(textView2, d7c.Bi, z6cVar);
                            textView2.setTextSize(1, 14.0f);
                            textView2.setTypeface(cn.o());
                            textView2.setOnClickListener(new View.OnClickListener() { // from class: f96
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    final i96 i96Var = i96.this;
                                    TLRPC.Chat chat5 = i96Var.o1;
                                    final byte b = 0;
                                    cn.h3(new Runnable() { // from class: g96
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b2 = b;
                                            i96 i96Var2 = i96Var;
                                            switch (b2) {
                                                case 0:
                                                    if (!i96Var2.L) {
                                                        i96Var2.p1.setVisibility(4);
                                                        i96Var2.q1.setVisibility(0);
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    i96Var2.dismiss();
                                                    break;
                                            }
                                        }
                                    }, 400L);
                                    TLRPC.ChatInvite chatInvite8 = i96Var.n1;
                                    boolean z7 = z4;
                                    if (chatInvite8 != null || chat5 == null) {
                                        TLMethod_messages_importChatInvite tLMethod_messages_importChatInvite = new TLMethod_messages_importChatInvite();
                                        tLMethod_messages_importChatInvite.hash = i96Var.l1;
                                        ConnectionsManager.getInstance(i96Var.a).sendRequest(tLMethod_messages_importChatInvite, new gl7(i96Var, j, z7, tLMethod_messages_importChatInvite), 2);
                                    } else {
                                        final byte b2 = 1;
                                        cq7.w1(i96Var.a).k(chat5.id, yuc.h(i96Var.a).f(), null, null, true, new Runnable() { // from class: g96
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b22 = b2;
                                                i96 i96Var2 = i96Var;
                                                switch (b22) {
                                                    case 0:
                                                        if (!i96Var2.L) {
                                                            i96Var2.p1.setVisibility(4);
                                                            i96Var2.q1.setVisibility(0);
                                                            break;
                                                        }
                                                        break;
                                                    default:
                                                        i96Var2.dismiss();
                                                        break;
                                                }
                                            }
                                        }, new r71((byte) 8, i96Var, z7));
                                    }
                                }
                            });
                            frameLayout2.addView(textView2, eff.t(-1, 48, 8388611, 14, 0, 14, 0));
                            TextView textView3 = new TextView(getContext());
                            textView3.setGravity(17);
                            textView3.setTextSize(1, 14.0f);
                            textView3.setText(uo6.M0(z4 ? 2131745734 : 2131745730, null));
                            f8c.X(textView3, i4, z6cVar);
                            linearLayout.addView(textView3, eff.t(-1, -2, 48, 24, 17, 24, 15));
                        }
                        byte b = 3;
                        if (chatInvite2.participants.isEmpty()) {
                            z5 = false;
                        } else {
                            int min = Math.min(this.n1.participants.size(), 3);
                            df0 df0Var = new df0(context, false);
                            df0Var.setAvatarsTextSize(cn.M(20.0f));
                            df0Var.setSize(cn.M(38.0f));
                            df0Var.setCount(min);
                            df0Var.setStepFactor(0.65f);
                            for (int i7 = 0; i7 < min; i7++) {
                                df0Var.b(i7, yuc.w0, this.n1.participants.get(i7));
                            }
                            df0Var.a(false);
                            linearLayout.addView(df0Var, eff.t((int) (((min - 1) * 25.699999f) + 38.0f), 44, 17, 0, 2, 0, 4));
                            TextView textView4 = new TextView(context);
                            textView4.setTextSize(1, 13.0f);
                            f8c.X(textView4, d7c.l5, z6cVar);
                            textView4.setGravity(17);
                            if (min == 1) {
                                z5 = false;
                                format = z0(textView4, this.n1, 0).toString();
                            } else {
                                z5 = false;
                                if (min == 2) {
                                    format = uo6.a0("RequestToJoinMembersTwo", null, 2131745724, z0(textView4, this.n1, 0), z0(textView4, this.n1, 1));
                                } else if (i2 == 3) {
                                    format = uo6.a0("RequestToJoinMembersThree", null, 2131745725, z0(textView4, this.n1, 0), z0(textView4, this.n1, 1), z0(textView4, this.n1, 2));
                                    z5 = false;
                                } else {
                                    int max = Math.max(i2 - min, 2);
                                    z5 = false;
                                    format = String.format(uo6.J0(max, "RequestToJoinMembersAll"), z0(textView4, this.n1, 0), z0(textView4, this.n1, 1), Integer.valueOf(max));
                                }
                            }
                            textView4.setText(format);
                            linearLayout.addView(textView4, eff.t(-2, -2, 49, 10, 0, 10, 24));
                        }
                        TLRPC.ChatInvite chatInvite8 = this.n1;
                        if ((chatInvite8.channel && !chatInvite8.megagroup) || (fh2.T(chatInvite8.chat) && !this.n1.chat.megagroup)) {
                            z5 = true;
                        }
                        TextView textView5 = new TextView(getContext());
                        int M5 = cn.M(24.0f);
                        int i8 = d7c.xi;
                        int u03 = d7c.u0(i8, this.K0);
                        int i9 = d7c.zi;
                        int u04 = d7c.u0(i9, this.K0);
                        k3a h02 = d7c.h0(M5, M5, M5, M5, u03, u04, u04);
                        b8c M6 = f8c.M(i8);
                        b8c M7 = f8c.M(i9);
                        textView5.setBackground(h02);
                        f8c.j(textView5, h02, M6, M7, z6cVar);
                        slf.b(textView5, 0.02f, 1.2f);
                        textView5.setEllipsize(TextUtils.TruncateAt.END);
                        textView5.setGravity(17);
                        textView5.setSingleLine(true);
                        textView5.setText(uo6.M0(z5 ? 2131746226 : 2131746225, null));
                        pl4.w(textView5, d7c.Bi, z6cVar, 1, 14.0f);
                        linearLayout.addView(textView5, eff.t(-1, 48, 8388611, 14, 0, 14, 14));
                        textView5.setOnClickListener(new c10(this, j, b));
                        return;
                    }
                    cbaVar = d7c.e1;
                }
                q4bVar.i(cbaVar);
                TLRPC.ChatInvite chatInvite72 = this.n1;
                if (chatInvite72 == null) {
                }
                isEmpty = TextUtils.isEmpty(str3);
                TextView k2 = hd9.k(context, 1, 13.0f);
                int i42 = d7c.l5;
                f8c.X(k2, i42, z6cVar);
                k2.setSingleLine(true);
                TextUtils.TruncateAt truncateAt2 = TextUtils.TruncateAt.END;
                k2.setEllipsize(truncateAt2);
                k2.setText(z4 ? uo6.M0(2131752258, null).toLowerCase() : uo6.M0(2131748280, null).toLowerCase());
                linearLayout.addView(k2, eff.t(-2, -2, 49, 10, 0, 10, !isEmpty ? 0 : 20));
                if (!isEmpty) {
                }
                chatInvite2 = this.n1;
                if (chatInvite2 != null) {
                }
                FrameLayout frameLayout22 = new FrameLayout(getContext());
                linearLayout.addView(frameLayout22, eff.o(-1, -2));
                RadialProgressView radialProgressView2 = new RadialProgressView(getContext(), z6cVar);
                this.q1 = radialProgressView2;
                int i52 = d7c.xi;
                radialProgressView2.setProgressColorKey(i52);
                radialProgressView2.setSize(cn.M(32.0f));
                radialProgressView2.setVisibility(4);
                frameLayout22.addView(radialProgressView2, eff.e(48, 48, 17));
                TextView textView22 = new TextView(getContext());
                this.p1 = textView22;
                int M22 = cn.M(24.0f);
                int u05 = d7c.u0(i52, this.K0);
                int i62 = d7c.zi;
                int u022 = d7c.u0(i62, this.K0);
                k3a h03 = d7c.h0(M22, M22, M22, M22, u05, u022, u022);
                b8c M32 = f8c.M(i52);
                b8c M42 = f8c.M(i62);
                textView22.setBackground(h03);
                f8c.j(textView22, h03, M32, M42, z6cVar);
                textView22.setEllipsize(truncateAt2);
                textView22.setGravity(17);
                textView22.setSingleLine(true);
                textView22.setText(uo6.M0(z4 ? 2131745736 : 2131745732, null));
                f8c.X(textView22, d7c.Bi, z6cVar);
                textView22.setTextSize(1, 14.0f);
                textView22.setTypeface(cn.o());
                textView22.setOnClickListener(new View.OnClickListener() { // from class: f96
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        final i96 i96Var = i96.this;
                        TLRPC.Chat chat5 = i96Var.o1;
                        final byte b2 = 0;
                        cn.h3(new Runnable() { // from class: g96
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b22 = b2;
                                i96 i96Var2 = i96Var;
                                switch (b22) {
                                    case 0:
                                        if (!i96Var2.L) {
                                            i96Var2.p1.setVisibility(4);
                                            i96Var2.q1.setVisibility(0);
                                            break;
                                        }
                                        break;
                                    default:
                                        i96Var2.dismiss();
                                        break;
                                }
                            }
                        }, 400L);
                        TLRPC.ChatInvite chatInvite82 = i96Var.n1;
                        boolean z7 = z4;
                        if (chatInvite82 != null || chat5 == null) {
                            TLMethod_messages_importChatInvite tLMethod_messages_importChatInvite = new TLMethod_messages_importChatInvite();
                            tLMethod_messages_importChatInvite.hash = i96Var.l1;
                            ConnectionsManager.getInstance(i96Var.a).sendRequest(tLMethod_messages_importChatInvite, new gl7(i96Var, j, z7, tLMethod_messages_importChatInvite), 2);
                        } else {
                            final byte b22 = 1;
                            cq7.w1(i96Var.a).k(chat5.id, yuc.h(i96Var.a).f(), null, null, true, new Runnable() { // from class: g96
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b222 = b22;
                                    i96 i96Var2 = i96Var;
                                    switch (b222) {
                                        case 0:
                                            if (!i96Var2.L) {
                                                i96Var2.p1.setVisibility(4);
                                                i96Var2.q1.setVisibility(0);
                                                break;
                                            }
                                            break;
                                        default:
                                            i96Var2.dismiss();
                                            break;
                                    }
                                }
                            }, new r71((byte) 8, i96Var, z7));
                        }
                    }
                });
                frameLayout22.addView(textView22, eff.t(-1, 48, 8388611, 14, 0, 14, 0));
                TextView textView32 = new TextView(getContext());
                textView32.setGravity(17);
                textView32.setTextSize(1, 14.0f);
                textView32.setText(uo6.M0(z4 ? 2131745734 : 2131745730, null));
                f8c.X(textView32, i42, z6cVar);
                linearLayout.addView(textView32, eff.t(-1, -2, 48, 24, 17, 24, 15));
            }
            TLRPC.Chat chat5 = (TLRPC.Chat) tLObject;
            this.o1 = chat5;
            j2 = chat5.id;
        }
        str2 = str;
        j = j2;
        this.l1 = str2;
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        linearLayout2.setClickable(true);
        FrameLayout frameLayout3 = new FrameLayout(context);
        frameLayout3.addView(linearLayout2);
        NestedScrollView nestedScrollView2 = new NestedScrollView(context);
        nestedScrollView2.addView(frameLayout3);
        this.Q = nestedScrollView2;
        ImageView imageView2 = new ImageView(context);
        imageView2.setBackground(d7c.d0(d7c.u0(d7c.c6, this.K0), 1, -1));
        f8c.s(imageView2, d7c.sj, z6cVar, PorterDuff.Mode.SRC_ATOP);
        imageView2.setImageResource(R.drawable.ic_layer_close);
        imageView2.setOnClickListener(new w75(this, (byte) 20));
        int M8 = cn.M(8.0f);
        imageView2.setPadding(M8, M8, M8, M8);
        frameLayout3.addView(imageView2, eff.d(36, 36.0f, 8388661, 6.0f, 8.0f, 8.0f, 0.0f));
        yg0 yg0Var2 = new yg0(context);
        yg0Var2.setRoundRadius(cn.M(45.0f));
        linearLayout2.addView(yg0Var2, eff.t(90, 90, 49, 0, 27, 0, 0));
        chatInvite = this.n1;
        if (chatInvite == null) {
        }
        q4b q4bVar2 = new q4b(context);
        q4bVar2.setTypeface(cn.o());
        q4bVar2.setTextSize(i);
        int i32 = d7c.d5;
        f8c.W(q4bVar2, i32, z6cVar);
        q4bVar2.l(str4, false);
        q4bVar2.setGravity(17);
        linearLayout2.addView(q4bVar2, eff.t(-2, -2, 49, 10, 10, 10, i2 <= 0 ? 0 : i));
        if (!z) {
        }
        q4bVar2.i(cbaVar);
        TLRPC.ChatInvite chatInvite722 = this.n1;
        if (chatInvite722 == null) {
        }
        isEmpty = TextUtils.isEmpty(str3);
        TextView k22 = hd9.k(context, 1, 13.0f);
        int i422 = d7c.l5;
        f8c.X(k22, i422, z6cVar);
        k22.setSingleLine(true);
        TextUtils.TruncateAt truncateAt22 = TextUtils.TruncateAt.END;
        k22.setEllipsize(truncateAt22);
        k22.setText(z4 ? uo6.M0(2131752258, null).toLowerCase() : uo6.M0(2131748280, null).toLowerCase());
        linearLayout2.addView(k22, eff.t(-2, -2, 49, 10, 0, 10, !isEmpty ? 0 : 20));
        if (!isEmpty) {
        }
        chatInvite2 = this.n1;
        if (chatInvite2 != null) {
        }
        FrameLayout frameLayout222 = new FrameLayout(getContext());
        linearLayout2.addView(frameLayout222, eff.o(-1, -2));
        RadialProgressView radialProgressView22 = new RadialProgressView(getContext(), z6cVar);
        this.q1 = radialProgressView22;
        int i522 = d7c.xi;
        radialProgressView22.setProgressColorKey(i522);
        radialProgressView22.setSize(cn.M(32.0f));
        radialProgressView22.setVisibility(4);
        frameLayout222.addView(radialProgressView22, eff.e(48, 48, 17));
        TextView textView222 = new TextView(getContext());
        this.p1 = textView222;
        int M222 = cn.M(24.0f);
        int u052 = d7c.u0(i522, this.K0);
        int i622 = d7c.zi;
        int u0222 = d7c.u0(i622, this.K0);
        k3a h032 = d7c.h0(M222, M222, M222, M222, u052, u0222, u0222);
        b8c M322 = f8c.M(i522);
        b8c M422 = f8c.M(i622);
        textView222.setBackground(h032);
        f8c.j(textView222, h032, M322, M422, z6cVar);
        textView222.setEllipsize(truncateAt22);
        textView222.setGravity(17);
        textView222.setSingleLine(true);
        textView222.setText(uo6.M0(z4 ? 2131745736 : 2131745732, null));
        f8c.X(textView222, d7c.Bi, z6cVar);
        textView222.setTextSize(1, 14.0f);
        textView222.setTypeface(cn.o());
        textView222.setOnClickListener(new View.OnClickListener() { // from class: f96
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                final i96 i96Var = i96.this;
                TLRPC.Chat chat52 = i96Var.o1;
                final byte b2 = 0;
                cn.h3(new Runnable() { // from class: g96
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b222 = b2;
                        i96 i96Var2 = i96Var;
                        switch (b222) {
                            case 0:
                                if (!i96Var2.L) {
                                    i96Var2.p1.setVisibility(4);
                                    i96Var2.q1.setVisibility(0);
                                    break;
                                }
                                break;
                            default:
                                i96Var2.dismiss();
                                break;
                        }
                    }
                }, 400L);
                TLRPC.ChatInvite chatInvite82 = i96Var.n1;
                boolean z7 = z4;
                if (chatInvite82 != null || chat52 == null) {
                    TLMethod_messages_importChatInvite tLMethod_messages_importChatInvite = new TLMethod_messages_importChatInvite();
                    tLMethod_messages_importChatInvite.hash = i96Var.l1;
                    ConnectionsManager.getInstance(i96Var.a).sendRequest(tLMethod_messages_importChatInvite, new gl7(i96Var, j, z7, tLMethod_messages_importChatInvite), 2);
                } else {
                    final byte b22 = 1;
                    cq7.w1(i96Var.a).k(chat52.id, yuc.h(i96Var.a).f(), null, null, true, new Runnable() { // from class: g96
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b222 = b22;
                            i96 i96Var2 = i96Var;
                            switch (b222) {
                                case 0:
                                    if (!i96Var2.L) {
                                        i96Var2.p1.setVisibility(4);
                                        i96Var2.q1.setVisibility(0);
                                        break;
                                    }
                                    break;
                                default:
                                    i96Var2.dismiss();
                                    break;
                            }
                        }
                    }, new r71((byte) 8, i96Var, z7));
                }
            }
        });
        frameLayout222.addView(textView222, eff.t(-1, 48, 8388611, 14, 0, 14, 0));
        TextView textView322 = new TextView(getContext());
        textView322.setGravity(17);
        textView322.setTextSize(1, 14.0f);
        textView322.setText(uo6.M0(z4 ? 2131745734 : 2131745730, null));
        f8c.X(textView322, i422, z6cVar);
        linearLayout2.addView(textView322, eff.t(-1, -2, 48, 24, 17, 24, 15));
    }

    public static void A0(Context context, e eVar, b61 b61Var, boolean z) {
        if (context == null) {
            if (eVar != null) {
                eVar.getContext();
                return;
            }
            return;
        }
        if (b61Var == null) {
            b61Var = b61.b0(eVar);
        }
        r51 r51Var = new r51(context, eVar.getResourceProvider());
        r51Var.a.f(R.raw.timer_3, 28, 28, null);
        r51Var.b.setText(uo6.M0(2131745723, null));
        r51Var.c.setText(z ? uo6.M0(2131745733, null) : uo6.M0(2131745729, null));
        b61Var.b(r51Var, 2750).j();
    }

    public static CharSequence z0(TextView textView, TLRPC.ChatInvite chatInvite, int i) {
        String str = chatInvite.participants.get(i).first_name;
        if (str == null) {
            str = "";
        }
        return TextUtils.ellipsize(str.trim(), textView.getPaint(), cn.M(120.0f), TextUtils.TruncateAt.END);
    }

    @Override // h01
    public final void l0() {
        int u0;
        super.l0();
        try {
            if (this.I0 != this.k1 || (u0 = d7c.u0(d7c.X5, this.K0)) == this.I0) {
                return;
            }
            F(u0);
            this.k1 = this.I0;
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }
}
