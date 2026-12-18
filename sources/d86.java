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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class d86 extends jz0 {
    public static final /* synthetic */ int s1 = 0;
    public int k1;
    public final String l1;
    public final e m1;
    public final TLRPC.ChatInvite n1;
    public final TLRPC.Chat o1;
    public final TextView p1;
    public final RadialProgressView q1;
    public d51 r1;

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
    public d86(Context context, TLObject tLObject, String str, e eVar, f6c f6cVar) {
        super(1, f6cVar, context, false);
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
        oaa oaaVar;
        final boolean z4;
        boolean isEmpty;
        int i2;
        String lowerCase;
        TLRPC.ChatInvite chatInvite2;
        float f;
        boolean z5;
        String format;
        String str5;
        this.x0 = false;
        this.w0 = false;
        G(j6c.X5);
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
                imageView.setBackground(j6c.c0(j6c.u0(j6c.c6, this.K0), 1, -1));
                m7c.s(imageView, j6c.sj, f6cVar, PorterDuff.Mode.SRC_ATOP);
                imageView.setImageResource(R.drawable.ic_layer_close);
                imageView.setOnClickListener(new ck5(this, (byte) 18));
                int M = cm.M(8.0f);
                imageView.setPadding(M, M, M, M);
                frameLayout.addView(imageView, zdf.d(36, 36.0f, 8388661, 6.0f, 8.0f, 8.0f, 0.0f));
                xf0 xf0Var = new xf0(context);
                xf0Var.setRoundRadius(cm.M(45.0f));
                linearLayout.addView(xf0Var, zdf.t(90, 90, 49, 0, 27, 0, 0));
                chatInvite = this.n1;
                if (chatInvite == null) {
                    if (chatInvite.chat != null) {
                        ld0 ld0Var = new ld0(this.n1.chat);
                        TLRPC.ChatInvite chatInvite4 = this.n1;
                        TLRPC.Chat chat2 = chatInvite4.chat;
                        str5 = chat2.title;
                        i = chat2.participants_count;
                        xf0Var.a.T(chat2, ld0Var, chatInvite4);
                        xf0Var.f();
                    } else {
                        ld0 ld0Var2 = new ld0((f6c) null);
                        ld0Var2.j(0L, this.n1.title, null, null);
                        TLRPC.ChatInvite chatInvite5 = this.n1;
                        String str6 = chatInvite5.title;
                        i = chatInvite5.participants_count;
                        xf0Var.m(qy5.i(kj4.x(chatInvite5.photo.sizes, 50, false, null, false), this.n1.photo), "50_50", ld0Var2, this.n1);
                        str5 = str6;
                    }
                    TLRPC.ChatInvite chatInvite6 = this.n1;
                    str3 = chatInvite6.about;
                    z2 = chatInvite6.verified;
                    z3 = chatInvite6.fake;
                    z = chatInvite6.scam;
                    str4 = str5;
                } else if (this.o1 != null) {
                    ld0 ld0Var3 = new ld0(this.o1);
                    String str7 = this.o1.title;
                    TLRPC.ChatFull N0 = ep7.s1(this.a).N0(this.o1.id);
                    String str8 = N0 != null ? N0.about : null;
                    i = Math.max(this.o1.participants_count, N0 != null ? N0.participants_count : 0);
                    TLRPC.Chat chat3 = this.o1;
                    xf0Var.a.T(chat3, ld0Var3, chat3);
                    xf0Var.f();
                    TLRPC.Chat chat4 = this.o1;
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
                t3b t3bVar = new t3b(context);
                t3bVar.setTypeface(cm.o());
                t3bVar.setTextSize(20);
                int i3 = j6c.d5;
                m7c.W(t3bVar, i3, f6cVar);
                t3bVar.l(str4, false);
                t3bVar.setGravity(17);
                linearLayout.addView(t3bVar, zdf.t(-2, -2, 49, 10, 10, 10, i <= 0 ? 0 : 20));
                if (!z) {
                    oaaVar = j6c.d1;
                } else {
                    if (!z3) {
                        if (z2) {
                            t3bVar.i(new pq2(j6c.c1, j6c.g1));
                        }
                        TLRPC.ChatInvite chatInvite7 = this.n1;
                        z4 = (chatInvite7 == null && ((chatInvite7.channel && !chatInvite7.megagroup) || dg2.V(chatInvite7.chat))) || (dg2.T(this.o1) && !this.o1.megagroup);
                        isEmpty = TextUtils.isEmpty(str3);
                        TextView textView = new TextView(context);
                        textView.setTextSize(1, 13.0f);
                        int i4 = j6c.l5;
                        m7c.X(textView, i4, f6cVar);
                        textView.setSingleLine(true);
                        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                        textView.setEllipsize(truncateAt);
                        if (z4) {
                            lowerCase = on6.M0(2131752293, null).toLowerCase();
                            i2 = 20;
                        } else {
                            i2 = 20;
                            lowerCase = on6.M0(2131748323, null).toLowerCase();
                        }
                        textView.setText(lowerCase);
                        linearLayout.addView(textView, zdf.t(-2, -2, 49, 10, 0, 10, !isEmpty ? 0 : i2));
                        if (!isEmpty) {
                            TextView textView2 = new TextView(context);
                            textView2.setGravity(17);
                            textView2.setText(str3);
                            m7c.X(textView2, i3, f6cVar);
                            textView2.setTextSize(1, 15.0f);
                            linearLayout.addView(textView2, zdf.t(-1, -2, 48, 24, 10, 24, 20));
                        }
                        chatInvite2 = this.n1;
                        if (chatInvite2 != null || chatInvite2.request_needed) {
                            FrameLayout frameLayout2 = new FrameLayout(getContext());
                            linearLayout.addView(frameLayout2, zdf.o(-1, -2));
                            RadialProgressView radialProgressView = new RadialProgressView(getContext(), f6cVar);
                            this.q1 = radialProgressView;
                            int i5 = j6c.xi;
                            radialProgressView.setProgressColorKey(i5);
                            radialProgressView.setSize(cm.M(32.0f));
                            radialProgressView.setVisibility(4);
                            frameLayout2.addView(radialProgressView, zdf.e(48, 48, 17));
                            TextView textView3 = new TextView(getContext());
                            this.p1 = textView3;
                            int M2 = cm.M(24.0f);
                            int u0 = j6c.u0(i5, this.K0);
                            int i6 = j6c.zi;
                            int u02 = j6c.u0(i6, this.K0);
                            w2a g0 = j6c.g0(M2, M2, M2, M2, u0, u02, u02);
                            i7c M3 = m7c.M(i5);
                            i7c M4 = m7c.M(i6);
                            textView3.setBackground(g0);
                            m7c.j(textView3, g0, M3, M4, f6cVar);
                            textView3.setEllipsize(truncateAt);
                            textView3.setGravity(17);
                            textView3.setSingleLine(true);
                            textView3.setText(on6.M0(z4 ? 2131745778 : 2131745774, null));
                            m7c.X(textView3, j6c.Bi, f6cVar);
                            textView3.setTextSize(1, 14.0f);
                            textView3.setTypeface(cm.o());
                            textView3.setOnClickListener(new View.OnClickListener() { // from class: a86
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    final d86 d86Var = d86.this;
                                    TLRPC.Chat chat5 = d86Var.o1;
                                    final byte b = 0;
                                    cm.g3(new Runnable() { // from class: b86
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b2 = b;
                                            d86 d86Var2 = d86Var;
                                            switch (b2) {
                                                case 0:
                                                    if (!d86Var2.L) {
                                                        d86Var2.p1.setVisibility(4);
                                                        d86Var2.q1.setVisibility(0);
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    d86Var2.dismiss();
                                                    break;
                                            }
                                        }
                                    }, 400L);
                                    TLRPC.ChatInvite chatInvite8 = d86Var.n1;
                                    boolean z7 = z4;
                                    if (chatInvite8 != null || chat5 == null) {
                                        TLRPC.TL_messages_importChatInvite tL_messages_importChatInvite = new TLRPC.TL_messages_importChatInvite();
                                        tL_messages_importChatInvite.hash = d86Var.l1;
                                        ConnectionsManager.getInstance(d86Var.a).sendRequest(tL_messages_importChatInvite, new jk7(d86Var, j, z7, tL_messages_importChatInvite), 2);
                                    } else {
                                        final byte b2 = 1;
                                        ep7.s1(d86Var.a).k(chat5.id, ztc.h(d86Var.a).f(), null, null, true, new Runnable() { // from class: b86
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b22 = b2;
                                                d86 d86Var2 = d86Var;
                                                switch (b22) {
                                                    case 0:
                                                        if (!d86Var2.L) {
                                                            d86Var2.p1.setVisibility(4);
                                                            d86Var2.q1.setVisibility(0);
                                                            break;
                                                        }
                                                        break;
                                                    default:
                                                        d86Var2.dismiss();
                                                        break;
                                                }
                                            }
                                        }, new t61((byte) 8, d86Var, z7));
                                    }
                                }
                            });
                            frameLayout2.addView(textView3, zdf.t(-1, 48, 8388611, 14, 0, 14, 0));
                            TextView textView4 = new TextView(getContext());
                            textView4.setGravity(17);
                            textView4.setTextSize(1, 14.0f);
                            textView4.setText(on6.M0(z4 ? 2131745776 : 2131745772, null));
                            m7c.X(textView4, i4, f6cVar);
                            linearLayout.addView(textView4, zdf.t(-1, -2, 48, 24, 17, 24, 15));
                        }
                        byte b = 3;
                        if (chatInvite2.participants.isEmpty()) {
                            f = 24.0f;
                            z5 = false;
                        } else {
                            int min = Math.min(this.n1.participants.size(), 3);
                            de0 de0Var = new de0(context, false);
                            de0Var.setAvatarsTextSize(cm.M(20.0f));
                            de0Var.setSize(cm.M(38.0f));
                            de0Var.setCount(min);
                            de0Var.setStepFactor(0.65f);
                            for (int i7 = 0; i7 < min; i7++) {
                                de0Var.b(i7, ztc.w0, this.n1.participants.get(i7));
                            }
                            de0Var.a(false);
                            linearLayout.addView(de0Var, zdf.t((int) (((min - 1) * 25.699999f) + 38.0f), 44, 17, 0, 2, 0, 4));
                            TextView textView5 = new TextView(context);
                            textView5.setTextSize(1, 13.0f);
                            m7c.X(textView5, j6c.l5, f6cVar);
                            textView5.setGravity(17);
                            if (min == 1) {
                                z5 = false;
                                format = x0(textView5, this.n1, 0).toString();
                            } else {
                                z5 = false;
                                if (min == 2) {
                                    format = on6.a0("RequestToJoinMembersTwo", null, 2131745766, x0(textView5, this.n1, 0), x0(textView5, this.n1, 1));
                                } else {
                                    if (i == 3) {
                                        f = 24.0f;
                                        format = on6.a0("RequestToJoinMembersThree", null, 2131745767, x0(textView5, this.n1, 0), x0(textView5, this.n1, 1), x0(textView5, this.n1, 2));
                                        z5 = false;
                                    } else {
                                        f = 24.0f;
                                        int max = Math.max(i - min, 2);
                                        z5 = false;
                                        format = String.format(on6.J0(max, "RequestToJoinMembersAll"), x0(textView5, this.n1, 0), x0(textView5, this.n1, 1), Integer.valueOf(max));
                                    }
                                    textView5.setText(format);
                                    linearLayout.addView(textView5, zdf.t(-2, -2, 49, 10, 0, 10, 24));
                                }
                            }
                            f = 24.0f;
                            textView5.setText(format);
                            linearLayout.addView(textView5, zdf.t(-2, -2, 49, 10, 0, 10, 24));
                        }
                        TLRPC.ChatInvite chatInvite8 = this.n1;
                        if ((chatInvite8.channel && !chatInvite8.megagroup) || (dg2.T(chatInvite8.chat) && !this.n1.chat.megagroup)) {
                            z5 = true;
                        }
                        TextView textView6 = new TextView(getContext());
                        int M5 = cm.M(f);
                        int i8 = j6c.xi;
                        int u03 = j6c.u0(i8, this.K0);
                        int i9 = j6c.zi;
                        int u04 = j6c.u0(i9, this.K0);
                        w2a g02 = j6c.g0(M5, M5, M5, M5, u03, u04, u04);
                        i7c M6 = m7c.M(i8);
                        i7c M7 = m7c.M(i9);
                        textView6.setBackground(g02);
                        m7c.j(textView6, g02, M6, M7, f6cVar);
                        nkf.b(textView6, 0.02f, 1.2f);
                        textView6.setEllipsize(TextUtils.TruncateAt.END);
                        textView6.setGravity(17);
                        textView6.setSingleLine(true);
                        textView6.setText(on6.M0(z5 ? 2131746268 : 2131746267, null));
                        nk4.w(textView6, j6c.Bi, f6cVar, 1, 14.0f);
                        linearLayout.addView(textView6, zdf.t(-1, 48, 8388611, 14, 0, 14, 14));
                        textView6.setOnClickListener(new c00(this, j, b));
                        return;
                    }
                    oaaVar = j6c.e1;
                }
                t3bVar.i(oaaVar);
                TLRPC.ChatInvite chatInvite72 = this.n1;
                if (chatInvite72 == null) {
                }
                isEmpty = TextUtils.isEmpty(str3);
                TextView textView7 = new TextView(context);
                textView7.setTextSize(1, 13.0f);
                int i42 = j6c.l5;
                m7c.X(textView7, i42, f6cVar);
                textView7.setSingleLine(true);
                TextUtils.TruncateAt truncateAt2 = TextUtils.TruncateAt.END;
                textView7.setEllipsize(truncateAt2);
                if (z4) {
                }
                textView7.setText(lowerCase);
                linearLayout.addView(textView7, zdf.t(-2, -2, 49, 10, 0, 10, !isEmpty ? 0 : i2));
                if (!isEmpty) {
                }
                chatInvite2 = this.n1;
                if (chatInvite2 != null) {
                }
                FrameLayout frameLayout22 = new FrameLayout(getContext());
                linearLayout.addView(frameLayout22, zdf.o(-1, -2));
                RadialProgressView radialProgressView2 = new RadialProgressView(getContext(), f6cVar);
                this.q1 = radialProgressView2;
                int i52 = j6c.xi;
                radialProgressView2.setProgressColorKey(i52);
                radialProgressView2.setSize(cm.M(32.0f));
                radialProgressView2.setVisibility(4);
                frameLayout22.addView(radialProgressView2, zdf.e(48, 48, 17));
                TextView textView32 = new TextView(getContext());
                this.p1 = textView32;
                int M22 = cm.M(24.0f);
                int u05 = j6c.u0(i52, this.K0);
                int i62 = j6c.zi;
                int u022 = j6c.u0(i62, this.K0);
                w2a g03 = j6c.g0(M22, M22, M22, M22, u05, u022, u022);
                i7c M32 = m7c.M(i52);
                i7c M42 = m7c.M(i62);
                textView32.setBackground(g03);
                m7c.j(textView32, g03, M32, M42, f6cVar);
                textView32.setEllipsize(truncateAt2);
                textView32.setGravity(17);
                textView32.setSingleLine(true);
                textView32.setText(on6.M0(z4 ? 2131745778 : 2131745774, null));
                m7c.X(textView32, j6c.Bi, f6cVar);
                textView32.setTextSize(1, 14.0f);
                textView32.setTypeface(cm.o());
                textView32.setOnClickListener(new View.OnClickListener() { // from class: a86
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        final d86 d86Var = d86.this;
                        TLRPC.Chat chat5 = d86Var.o1;
                        final byte b2 = 0;
                        cm.g3(new Runnable() { // from class: b86
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b22 = b2;
                                d86 d86Var2 = d86Var;
                                switch (b22) {
                                    case 0:
                                        if (!d86Var2.L) {
                                            d86Var2.p1.setVisibility(4);
                                            d86Var2.q1.setVisibility(0);
                                            break;
                                        }
                                        break;
                                    default:
                                        d86Var2.dismiss();
                                        break;
                                }
                            }
                        }, 400L);
                        TLRPC.ChatInvite chatInvite82 = d86Var.n1;
                        boolean z7 = z4;
                        if (chatInvite82 != null || chat5 == null) {
                            TLRPC.TL_messages_importChatInvite tL_messages_importChatInvite = new TLRPC.TL_messages_importChatInvite();
                            tL_messages_importChatInvite.hash = d86Var.l1;
                            ConnectionsManager.getInstance(d86Var.a).sendRequest(tL_messages_importChatInvite, new jk7(d86Var, j, z7, tL_messages_importChatInvite), 2);
                        } else {
                            final byte b22 = 1;
                            ep7.s1(d86Var.a).k(chat5.id, ztc.h(d86Var.a).f(), null, null, true, new Runnable() { // from class: b86
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b222 = b22;
                                    d86 d86Var2 = d86Var;
                                    switch (b222) {
                                        case 0:
                                            if (!d86Var2.L) {
                                                d86Var2.p1.setVisibility(4);
                                                d86Var2.q1.setVisibility(0);
                                                break;
                                            }
                                            break;
                                        default:
                                            d86Var2.dismiss();
                                            break;
                                    }
                                }
                            }, new t61((byte) 8, d86Var, z7));
                        }
                    }
                });
                frameLayout22.addView(textView32, zdf.t(-1, 48, 8388611, 14, 0, 14, 0));
                TextView textView42 = new TextView(getContext());
                textView42.setGravity(17);
                textView42.setTextSize(1, 14.0f);
                textView42.setText(on6.M0(z4 ? 2131745776 : 2131745772, null));
                m7c.X(textView42, i42, f6cVar);
                linearLayout.addView(textView42, zdf.t(-1, -2, 48, 24, 17, 24, 15));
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
        imageView2.setBackground(j6c.c0(j6c.u0(j6c.c6, this.K0), 1, -1));
        m7c.s(imageView2, j6c.sj, f6cVar, PorterDuff.Mode.SRC_ATOP);
        imageView2.setImageResource(R.drawable.ic_layer_close);
        imageView2.setOnClickListener(new ck5(this, (byte) 18));
        int M8 = cm.M(8.0f);
        imageView2.setPadding(M8, M8, M8, M8);
        frameLayout3.addView(imageView2, zdf.d(36, 36.0f, 8388661, 6.0f, 8.0f, 8.0f, 0.0f));
        xf0 xf0Var2 = new xf0(context);
        xf0Var2.setRoundRadius(cm.M(45.0f));
        linearLayout2.addView(xf0Var2, zdf.t(90, 90, 49, 0, 27, 0, 0));
        chatInvite = this.n1;
        if (chatInvite == null) {
        }
        t3b t3bVar2 = new t3b(context);
        t3bVar2.setTypeface(cm.o());
        t3bVar2.setTextSize(20);
        int i32 = j6c.d5;
        m7c.W(t3bVar2, i32, f6cVar);
        t3bVar2.l(str4, false);
        t3bVar2.setGravity(17);
        linearLayout2.addView(t3bVar2, zdf.t(-2, -2, 49, 10, 10, 10, i <= 0 ? 0 : 20));
        if (!z) {
        }
        t3bVar2.i(oaaVar);
        TLRPC.ChatInvite chatInvite722 = this.n1;
        if (chatInvite722 == null) {
        }
        isEmpty = TextUtils.isEmpty(str3);
        TextView textView72 = new TextView(context);
        textView72.setTextSize(1, 13.0f);
        int i422 = j6c.l5;
        m7c.X(textView72, i422, f6cVar);
        textView72.setSingleLine(true);
        TextUtils.TruncateAt truncateAt22 = TextUtils.TruncateAt.END;
        textView72.setEllipsize(truncateAt22);
        if (z4) {
        }
        textView72.setText(lowerCase);
        linearLayout2.addView(textView72, zdf.t(-2, -2, 49, 10, 0, 10, !isEmpty ? 0 : i2));
        if (!isEmpty) {
        }
        chatInvite2 = this.n1;
        if (chatInvite2 != null) {
        }
        FrameLayout frameLayout222 = new FrameLayout(getContext());
        linearLayout2.addView(frameLayout222, zdf.o(-1, -2));
        RadialProgressView radialProgressView22 = new RadialProgressView(getContext(), f6cVar);
        this.q1 = radialProgressView22;
        int i522 = j6c.xi;
        radialProgressView22.setProgressColorKey(i522);
        radialProgressView22.setSize(cm.M(32.0f));
        radialProgressView22.setVisibility(4);
        frameLayout222.addView(radialProgressView22, zdf.e(48, 48, 17));
        TextView textView322 = new TextView(getContext());
        this.p1 = textView322;
        int M222 = cm.M(24.0f);
        int u052 = j6c.u0(i522, this.K0);
        int i622 = j6c.zi;
        int u0222 = j6c.u0(i622, this.K0);
        w2a g032 = j6c.g0(M222, M222, M222, M222, u052, u0222, u0222);
        i7c M322 = m7c.M(i522);
        i7c M422 = m7c.M(i622);
        textView322.setBackground(g032);
        m7c.j(textView322, g032, M322, M422, f6cVar);
        textView322.setEllipsize(truncateAt22);
        textView322.setGravity(17);
        textView322.setSingleLine(true);
        textView322.setText(on6.M0(z4 ? 2131745778 : 2131745774, null));
        m7c.X(textView322, j6c.Bi, f6cVar);
        textView322.setTextSize(1, 14.0f);
        textView322.setTypeface(cm.o());
        textView322.setOnClickListener(new View.OnClickListener() { // from class: a86
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                final d86 d86Var = d86.this;
                TLRPC.Chat chat52 = d86Var.o1;
                final byte b2 = 0;
                cm.g3(new Runnable() { // from class: b86
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b222 = b2;
                        d86 d86Var2 = d86Var;
                        switch (b222) {
                            case 0:
                                if (!d86Var2.L) {
                                    d86Var2.p1.setVisibility(4);
                                    d86Var2.q1.setVisibility(0);
                                    break;
                                }
                                break;
                            default:
                                d86Var2.dismiss();
                                break;
                        }
                    }
                }, 400L);
                TLRPC.ChatInvite chatInvite82 = d86Var.n1;
                boolean z7 = z4;
                if (chatInvite82 != null || chat52 == null) {
                    TLRPC.TL_messages_importChatInvite tL_messages_importChatInvite = new TLRPC.TL_messages_importChatInvite();
                    tL_messages_importChatInvite.hash = d86Var.l1;
                    ConnectionsManager.getInstance(d86Var.a).sendRequest(tL_messages_importChatInvite, new jk7(d86Var, j, z7, tL_messages_importChatInvite), 2);
                } else {
                    final byte b22 = 1;
                    ep7.s1(d86Var.a).k(chat52.id, ztc.h(d86Var.a).f(), null, null, true, new Runnable() { // from class: b86
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b222 = b22;
                            d86 d86Var2 = d86Var;
                            switch (b222) {
                                case 0:
                                    if (!d86Var2.L) {
                                        d86Var2.p1.setVisibility(4);
                                        d86Var2.q1.setVisibility(0);
                                        break;
                                    }
                                    break;
                                default:
                                    d86Var2.dismiss();
                                    break;
                            }
                        }
                    }, new t61((byte) 8, d86Var, z7));
                }
            }
        });
        frameLayout222.addView(textView322, zdf.t(-1, 48, 8388611, 14, 0, 14, 0));
        TextView textView422 = new TextView(getContext());
        textView422.setGravity(17);
        textView422.setTextSize(1, 14.0f);
        textView422.setText(on6.M0(z4 ? 2131745776 : 2131745772, null));
        m7c.X(textView422, i422, f6cVar);
        linearLayout2.addView(textView422, zdf.t(-1, -2, 48, 24, 17, 24, 15));
    }

    public static CharSequence x0(TextView textView, TLRPC.ChatInvite chatInvite, int i) {
        String str = chatInvite.participants.get(i).first_name;
        if (str == null) {
            str = "";
        }
        return TextUtils.ellipsize(str.trim(), textView.getPaint(), cm.M(120.0f), TextUtils.TruncateAt.END);
    }

    public static void y0(Context context, e eVar, d51 d51Var, boolean z) {
        if (context == null) {
            if (eVar != null) {
                eVar.getContext();
                return;
            }
            return;
        }
        if (d51Var == null) {
            d51Var = d51.b0(eVar);
        }
        t41 t41Var = new t41(context, eVar.getResourceProvider());
        t41Var.a.f(R.raw.timer_3, 28, 28, null);
        t41Var.b.setText(on6.M0(2131745765, null));
        t41Var.c.setText(z ? on6.M0(2131745775, null) : on6.M0(2131745771, null));
        d51Var.b(t41Var, 2750).j();
    }

    @Override // jz0
    public final void k0() {
        int u0;
        super.k0();
        try {
            if (this.I0 != this.k1 || (u0 = j6c.u0(j6c.X5, this.K0)) == this.I0) {
                return;
            }
            E(u0);
            this.k1 = this.I0;
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }
}
