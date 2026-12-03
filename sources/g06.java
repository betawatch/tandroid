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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class g06 extends ky0 {
    public static final /* synthetic */ int p1 = 0;
    public int h1;
    public final String i1;
    public final e j1;
    public final TLRPC.ChatInvite k1;
    public final TLRPC.Chat l1;
    public final TextView m1;
    public final RadialProgressView n1;
    public b41 o1;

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
    public g06(Context context, TLObject tLObject, String str, e eVar, stb stbVar) {
        super(1, stbVar, context, false);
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
        iz9 iz9Var;
        final boolean z4;
        boolean isEmpty;
        int i2;
        String lowerCase;
        TLRPC.ChatInvite chatInvite2;
        float f;
        boolean z5;
        String format;
        String str5;
        this.u0 = false;
        this.t0 = false;
        I(xtb.d6);
        this.h1 = this.F0;
        this.j1 = eVar;
        if (tLObject instanceof TLRPC.ChatInvite) {
            TLRPC.ChatInvite chatInvite3 = (TLRPC.ChatInvite) tLObject;
            this.k1 = chatInvite3;
            TLRPC.Chat chat = chatInvite3.chat;
            j2 = chat != null ? -chat.id : 0L;
        } else {
            if (!(tLObject instanceof TLRPC.Chat)) {
                str2 = str;
                j = 0;
                this.i1 = str2;
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(1);
                linearLayout.setClickable(true);
                FrameLayout frameLayout = new FrameLayout(context);
                frameLayout.addView(linearLayout);
                NestedScrollView nestedScrollView = new NestedScrollView(context);
                nestedScrollView.addView(frameLayout);
                this.N = nestedScrollView;
                ImageView imageView = new ImageView(context);
                imageView.setBackground(xtb.f0(xtb.v0(xtb.i6, this.H0), 1, -1));
                vub.s(imageView, xtb.Aj, stbVar, PorterDuff.Mode.SRC_ATOP);
                imageView.setImageResource(R.drawable.ic_layer_close);
                imageView.setOnClickListener(new ne5(this, (byte) 14));
                int M = ol.M(8.0f);
                imageView.setPadding(M, M, M, M);
                frameLayout.addView(imageView, tye.d(36, 36.0f, 8388661, 6.0f, 8.0f, 8.0f, 0.0f));
                af0 af0Var = new af0(context);
                af0Var.setRoundRadius(ol.M(45.0f));
                linearLayout.addView(af0Var, tye.t(90, 90, 49, 0, 27, 0, 0));
                chatInvite = this.k1;
                if (chatInvite == null) {
                    if (chatInvite.chat != null) {
                        oc0 oc0Var = new oc0(this.k1.chat);
                        TLRPC.ChatInvite chatInvite4 = this.k1;
                        TLRPC.Chat chat2 = chatInvite4.chat;
                        str5 = chat2.title;
                        i = chat2.participants_count;
                        af0Var.a.U(chat2, oc0Var, chatInvite4);
                        af0Var.f();
                    } else {
                        oc0 oc0Var2 = new oc0((stb) null);
                        oc0Var2.j(0L, this.k1.title, null, null);
                        TLRPC.ChatInvite chatInvite5 = this.k1;
                        String str6 = chatInvite5.title;
                        i = chatInvite5.participants_count;
                        af0Var.n(dr5.i(qe4.x(chatInvite5.photo.sizes, 50, false, null, false), this.k1.photo), "50_50", oc0Var2, this.k1);
                        str5 = str6;
                    }
                    TLRPC.ChatInvite chatInvite6 = this.k1;
                    str3 = chatInvite6.about;
                    z2 = chatInvite6.verified;
                    z3 = chatInvite6.fake;
                    z = chatInvite6.scam;
                    str4 = str5;
                } else if (this.l1 != null) {
                    oc0 oc0Var3 = new oc0(this.l1);
                    String str7 = this.l1.title;
                    TLRPC.ChatFull N0 = zg7.s1(this.a).N0(this.l1.id);
                    String str8 = N0 != null ? N0.about : null;
                    i = Math.max(this.l1.participants_count, N0 != null ? N0.participants_count : 0);
                    TLRPC.Chat chat3 = this.l1;
                    af0Var.a.U(chat3, oc0Var3, chat3);
                    af0Var.f();
                    TLRPC.Chat chat4 = this.l1;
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
                ura uraVar = new ura(context);
                uraVar.setTypeface(ol.o());
                uraVar.setTextSize(20);
                int i3 = xtb.j5;
                vub.W(uraVar, i3, stbVar);
                uraVar.l(str4, false);
                uraVar.setGravity(17);
                linearLayout.addView(uraVar, tye.t(-2, -2, 49, 10, 10, 10, i <= 0 ? 0 : 20));
                if (!z) {
                    iz9Var = xtb.f1;
                } else {
                    if (!z3) {
                        if (z2) {
                            uraVar.i(new po2(xtb.e1, xtb.i1));
                        }
                        TLRPC.ChatInvite chatInvite7 = this.k1;
                        z4 = (chatInvite7 == null && ((chatInvite7.channel && !chatInvite7.megagroup) || ne2.V(chatInvite7.chat))) || (ne2.T(this.l1) && !this.l1.megagroup);
                        isEmpty = TextUtils.isEmpty(str3);
                        TextView textView = new TextView(context);
                        textView.setTextSize(1, 13.0f);
                        int i4 = xtb.r5;
                        vub.X(textView, i4, stbVar);
                        textView.setSingleLine(true);
                        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                        textView.setEllipsize(truncateAt);
                        if (z4) {
                            lowerCase = pf6.M0(2131752291, null).toLowerCase();
                            i2 = 20;
                        } else {
                            i2 = 20;
                            lowerCase = pf6.M0(2131748384, null).toLowerCase();
                        }
                        textView.setText(lowerCase);
                        linearLayout.addView(textView, tye.t(-2, -2, 49, 10, 0, 10, !isEmpty ? 0 : i2));
                        if (!isEmpty) {
                            TextView textView2 = new TextView(context);
                            textView2.setGravity(17);
                            textView2.setText(str3);
                            vub.X(textView2, i3, stbVar);
                            textView2.setTextSize(1, 15.0f);
                            linearLayout.addView(textView2, tye.t(-1, -2, 48, 24, 10, 24, 20));
                        }
                        chatInvite2 = this.k1;
                        if (chatInvite2 != null || chatInvite2.request_needed) {
                            FrameLayout frameLayout2 = new FrameLayout(getContext());
                            linearLayout.addView(frameLayout2, tye.o(-1, -2));
                            RadialProgressView radialProgressView = new RadialProgressView(getContext(), stbVar);
                            this.n1 = radialProgressView;
                            int i5 = xtb.Fi;
                            radialProgressView.setProgressColorKey(i5);
                            radialProgressView.setSize(ol.M(32.0f));
                            radialProgressView.setVisibility(4);
                            frameLayout2.addView(radialProgressView, tye.e(48, 48, 17));
                            TextView textView3 = new TextView(getContext());
                            this.m1 = textView3;
                            int M2 = ol.M(24.0f);
                            int v0 = xtb.v0(i5, this.H0);
                            int i6 = xtb.Hi;
                            int v02 = xtb.v0(i6, this.H0);
                            eg0 i0 = xtb.i0(M2, M2, M2, M2, v0, v02, v02);
                            rub M3 = vub.M(i5);
                            rub M4 = vub.M(i6);
                            textView3.setBackground(i0);
                            vub.j(textView3, i0, M3, M4, stbVar);
                            textView3.setEllipsize(truncateAt);
                            textView3.setGravity(17);
                            textView3.setSingleLine(true);
                            textView3.setText(pf6.M0(z4 ? 2131745888 : 2131745884, null));
                            vub.X(textView3, xtb.Ji, stbVar);
                            textView3.setTextSize(1, 14.0f);
                            textView3.setTypeface(ol.o());
                            textView3.setOnClickListener(new View.OnClickListener() { // from class: d06
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    final g06 g06Var = g06.this;
                                    TLRPC.Chat chat5 = g06Var.l1;
                                    final byte b = 0;
                                    ol.e3(new Runnable() { // from class: e06
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b2 = b;
                                            g06 g06Var2 = g06Var;
                                            switch (b2) {
                                                case 0:
                                                    if (!g06Var2.I) {
                                                        g06Var2.m1.setVisibility(4);
                                                        g06Var2.n1.setVisibility(0);
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    g06Var2.dismiss();
                                                    break;
                                            }
                                        }
                                    }, 400L);
                                    TLRPC.ChatInvite chatInvite8 = g06Var.k1;
                                    boolean z7 = z4;
                                    if (chatInvite8 != null || chat5 == null) {
                                        TLRPC.TL_messages_importChatInvite tL_messages_importChatInvite = new TLRPC.TL_messages_importChatInvite();
                                        tL_messages_importChatInvite.hash = g06Var.i1;
                                        ConnectionsManager.getInstance(g06Var.a).sendRequest(tL_messages_importChatInvite, new hc7(g06Var, j, z7, tL_messages_importChatInvite), 2);
                                    } else {
                                        final byte b2 = 1;
                                        zg7.s1(g06Var.a).k(chat5.id, ygc.h(g06Var.a).f(), null, null, true, new Runnable() { // from class: e06
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b22 = b2;
                                                g06 g06Var2 = g06Var;
                                                switch (b22) {
                                                    case 0:
                                                        if (!g06Var2.I) {
                                                            g06Var2.m1.setVisibility(4);
                                                            g06Var2.n1.setVisibility(0);
                                                            break;
                                                        }
                                                        break;
                                                    default:
                                                        g06Var2.dismiss();
                                                        break;
                                                }
                                            }
                                        }, new r51((byte) 8, g06Var, z7));
                                    }
                                }
                            });
                            frameLayout2.addView(textView3, tye.t(-1, 48, 8388611, 14, 0, 14, 0));
                            TextView textView4 = new TextView(getContext());
                            textView4.setGravity(17);
                            textView4.setTextSize(1, 14.0f);
                            textView4.setText(pf6.M0(z4 ? 2131745886 : 2131745882, null));
                            vub.X(textView4, i4, stbVar);
                            linearLayout.addView(textView4, tye.t(-1, -2, 48, 24, 17, 24, 15));
                        }
                        byte b = 3;
                        if (chatInvite2.participants.isEmpty()) {
                            f = 24.0f;
                            z5 = false;
                        } else {
                            int min = Math.min(this.k1.participants.size(), 3);
                            gd0 gd0Var = new gd0(context, false);
                            gd0Var.setAvatarsTextSize(ol.M(20.0f));
                            gd0Var.setSize(ol.M(38.0f));
                            gd0Var.setCount(min);
                            gd0Var.setStepFactor(0.65f);
                            for (int i7 = 0; i7 < min; i7++) {
                                gd0Var.b(i7, ygc.t0, this.k1.participants.get(i7));
                            }
                            gd0Var.a(false);
                            linearLayout.addView(gd0Var, tye.t((int) (((min - 1) * 25.699999f) + 38.0f), 44, 17, 0, 2, 0, 4));
                            TextView textView5 = new TextView(context);
                            textView5.setTextSize(1, 13.0f);
                            vub.X(textView5, xtb.r5, stbVar);
                            textView5.setGravity(17);
                            if (min == 1) {
                                z5 = false;
                                format = y0(textView5, this.k1, 0).toString();
                            } else {
                                z5 = false;
                                if (min == 2) {
                                    format = pf6.a0("RequestToJoinMembersTwo", null, 2131745876, y0(textView5, this.k1, 0), y0(textView5, this.k1, 1));
                                } else {
                                    if (i == 3) {
                                        f = 24.0f;
                                        format = pf6.a0("RequestToJoinMembersThree", null, 2131745877, y0(textView5, this.k1, 0), y0(textView5, this.k1, 1), y0(textView5, this.k1, 2));
                                        z5 = false;
                                    } else {
                                        f = 24.0f;
                                        int max = Math.max(i - min, 2);
                                        z5 = false;
                                        format = String.format(pf6.J0(max, "RequestToJoinMembersAll"), y0(textView5, this.k1, 0), y0(textView5, this.k1, 1), Integer.valueOf(max));
                                    }
                                    textView5.setText(format);
                                    linearLayout.addView(textView5, tye.t(-2, -2, 49, 10, 0, 10, 24));
                                }
                            }
                            f = 24.0f;
                            textView5.setText(format);
                            linearLayout.addView(textView5, tye.t(-2, -2, 49, 10, 0, 10, 24));
                        }
                        TLRPC.ChatInvite chatInvite8 = this.k1;
                        if ((chatInvite8.channel && !chatInvite8.megagroup) || (ne2.T(chatInvite8.chat) && !this.k1.chat.megagroup)) {
                            z5 = true;
                        }
                        TextView textView6 = new TextView(getContext());
                        int M5 = ol.M(f);
                        int i8 = xtb.Fi;
                        int v03 = xtb.v0(i8, this.H0);
                        int i9 = xtb.Hi;
                        int v04 = xtb.v0(i9, this.H0);
                        eg0 i02 = xtb.i0(M5, M5, M5, M5, v03, v04, v04);
                        rub M6 = vub.M(i8);
                        rub M7 = vub.M(i9);
                        textView6.setBackground(i02);
                        vub.j(textView6, i02, M6, M7, stbVar);
                        e5f.b(textView6, 0.02f, 1.2f);
                        textView6.setEllipsize(TextUtils.TruncateAt.END);
                        textView6.setGravity(17);
                        textView6.setSingleLine(true);
                        textView6.setText(pf6.M0(z5 ? 2131746376 : 2131746375, null));
                        jg4.w(textView6, xtb.Ji, stbVar, 1, 14.0f);
                        linearLayout.addView(textView6, tye.t(-1, 48, 8388611, 14, 0, 14, 14));
                        textView6.setOnClickListener(new kz(this, j, b));
                        return;
                    }
                    iz9Var = xtb.g1;
                }
                uraVar.i(iz9Var);
                TLRPC.ChatInvite chatInvite72 = this.k1;
                if (chatInvite72 == null) {
                }
                isEmpty = TextUtils.isEmpty(str3);
                TextView textView7 = new TextView(context);
                textView7.setTextSize(1, 13.0f);
                int i42 = xtb.r5;
                vub.X(textView7, i42, stbVar);
                textView7.setSingleLine(true);
                TextUtils.TruncateAt truncateAt2 = TextUtils.TruncateAt.END;
                textView7.setEllipsize(truncateAt2);
                if (z4) {
                }
                textView7.setText(lowerCase);
                linearLayout.addView(textView7, tye.t(-2, -2, 49, 10, 0, 10, !isEmpty ? 0 : i2));
                if (!isEmpty) {
                }
                chatInvite2 = this.k1;
                if (chatInvite2 != null) {
                }
                FrameLayout frameLayout22 = new FrameLayout(getContext());
                linearLayout.addView(frameLayout22, tye.o(-1, -2));
                RadialProgressView radialProgressView2 = new RadialProgressView(getContext(), stbVar);
                this.n1 = radialProgressView2;
                int i52 = xtb.Fi;
                radialProgressView2.setProgressColorKey(i52);
                radialProgressView2.setSize(ol.M(32.0f));
                radialProgressView2.setVisibility(4);
                frameLayout22.addView(radialProgressView2, tye.e(48, 48, 17));
                TextView textView32 = new TextView(getContext());
                this.m1 = textView32;
                int M22 = ol.M(24.0f);
                int v05 = xtb.v0(i52, this.H0);
                int i62 = xtb.Hi;
                int v022 = xtb.v0(i62, this.H0);
                eg0 i03 = xtb.i0(M22, M22, M22, M22, v05, v022, v022);
                rub M32 = vub.M(i52);
                rub M42 = vub.M(i62);
                textView32.setBackground(i03);
                vub.j(textView32, i03, M32, M42, stbVar);
                textView32.setEllipsize(truncateAt2);
                textView32.setGravity(17);
                textView32.setSingleLine(true);
                textView32.setText(pf6.M0(z4 ? 2131745888 : 2131745884, null));
                vub.X(textView32, xtb.Ji, stbVar);
                textView32.setTextSize(1, 14.0f);
                textView32.setTypeface(ol.o());
                textView32.setOnClickListener(new View.OnClickListener() { // from class: d06
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        final g06 g06Var = g06.this;
                        TLRPC.Chat chat5 = g06Var.l1;
                        final byte b2 = 0;
                        ol.e3(new Runnable() { // from class: e06
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b22 = b2;
                                g06 g06Var2 = g06Var;
                                switch (b22) {
                                    case 0:
                                        if (!g06Var2.I) {
                                            g06Var2.m1.setVisibility(4);
                                            g06Var2.n1.setVisibility(0);
                                            break;
                                        }
                                        break;
                                    default:
                                        g06Var2.dismiss();
                                        break;
                                }
                            }
                        }, 400L);
                        TLRPC.ChatInvite chatInvite82 = g06Var.k1;
                        boolean z7 = z4;
                        if (chatInvite82 != null || chat5 == null) {
                            TLRPC.TL_messages_importChatInvite tL_messages_importChatInvite = new TLRPC.TL_messages_importChatInvite();
                            tL_messages_importChatInvite.hash = g06Var.i1;
                            ConnectionsManager.getInstance(g06Var.a).sendRequest(tL_messages_importChatInvite, new hc7(g06Var, j, z7, tL_messages_importChatInvite), 2);
                        } else {
                            final byte b22 = 1;
                            zg7.s1(g06Var.a).k(chat5.id, ygc.h(g06Var.a).f(), null, null, true, new Runnable() { // from class: e06
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b222 = b22;
                                    g06 g06Var2 = g06Var;
                                    switch (b222) {
                                        case 0:
                                            if (!g06Var2.I) {
                                                g06Var2.m1.setVisibility(4);
                                                g06Var2.n1.setVisibility(0);
                                                break;
                                            }
                                            break;
                                        default:
                                            g06Var2.dismiss();
                                            break;
                                    }
                                }
                            }, new r51((byte) 8, g06Var, z7));
                        }
                    }
                });
                frameLayout22.addView(textView32, tye.t(-1, 48, 8388611, 14, 0, 14, 0));
                TextView textView42 = new TextView(getContext());
                textView42.setGravity(17);
                textView42.setTextSize(1, 14.0f);
                textView42.setText(pf6.M0(z4 ? 2131745886 : 2131745882, null));
                vub.X(textView42, i42, stbVar);
                linearLayout.addView(textView42, tye.t(-1, -2, 48, 24, 17, 24, 15));
            }
            TLRPC.Chat chat5 = (TLRPC.Chat) tLObject;
            this.l1 = chat5;
            j2 = chat5.id;
        }
        str2 = str;
        j = j2;
        this.i1 = str2;
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        linearLayout2.setClickable(true);
        FrameLayout frameLayout3 = new FrameLayout(context);
        frameLayout3.addView(linearLayout2);
        NestedScrollView nestedScrollView2 = new NestedScrollView(context);
        nestedScrollView2.addView(frameLayout3);
        this.N = nestedScrollView2;
        ImageView imageView2 = new ImageView(context);
        imageView2.setBackground(xtb.f0(xtb.v0(xtb.i6, this.H0), 1, -1));
        vub.s(imageView2, xtb.Aj, stbVar, PorterDuff.Mode.SRC_ATOP);
        imageView2.setImageResource(R.drawable.ic_layer_close);
        imageView2.setOnClickListener(new ne5(this, (byte) 14));
        int M8 = ol.M(8.0f);
        imageView2.setPadding(M8, M8, M8, M8);
        frameLayout3.addView(imageView2, tye.d(36, 36.0f, 8388661, 6.0f, 8.0f, 8.0f, 0.0f));
        af0 af0Var2 = new af0(context);
        af0Var2.setRoundRadius(ol.M(45.0f));
        linearLayout2.addView(af0Var2, tye.t(90, 90, 49, 0, 27, 0, 0));
        chatInvite = this.k1;
        if (chatInvite == null) {
        }
        ura uraVar2 = new ura(context);
        uraVar2.setTypeface(ol.o());
        uraVar2.setTextSize(20);
        int i32 = xtb.j5;
        vub.W(uraVar2, i32, stbVar);
        uraVar2.l(str4, false);
        uraVar2.setGravity(17);
        linearLayout2.addView(uraVar2, tye.t(-2, -2, 49, 10, 10, 10, i <= 0 ? 0 : 20));
        if (!z) {
        }
        uraVar2.i(iz9Var);
        TLRPC.ChatInvite chatInvite722 = this.k1;
        if (chatInvite722 == null) {
        }
        isEmpty = TextUtils.isEmpty(str3);
        TextView textView72 = new TextView(context);
        textView72.setTextSize(1, 13.0f);
        int i422 = xtb.r5;
        vub.X(textView72, i422, stbVar);
        textView72.setSingleLine(true);
        TextUtils.TruncateAt truncateAt22 = TextUtils.TruncateAt.END;
        textView72.setEllipsize(truncateAt22);
        if (z4) {
        }
        textView72.setText(lowerCase);
        linearLayout2.addView(textView72, tye.t(-2, -2, 49, 10, 0, 10, !isEmpty ? 0 : i2));
        if (!isEmpty) {
        }
        chatInvite2 = this.k1;
        if (chatInvite2 != null) {
        }
        FrameLayout frameLayout222 = new FrameLayout(getContext());
        linearLayout2.addView(frameLayout222, tye.o(-1, -2));
        RadialProgressView radialProgressView22 = new RadialProgressView(getContext(), stbVar);
        this.n1 = radialProgressView22;
        int i522 = xtb.Fi;
        radialProgressView22.setProgressColorKey(i522);
        radialProgressView22.setSize(ol.M(32.0f));
        radialProgressView22.setVisibility(4);
        frameLayout222.addView(radialProgressView22, tye.e(48, 48, 17));
        TextView textView322 = new TextView(getContext());
        this.m1 = textView322;
        int M222 = ol.M(24.0f);
        int v052 = xtb.v0(i522, this.H0);
        int i622 = xtb.Hi;
        int v0222 = xtb.v0(i622, this.H0);
        eg0 i032 = xtb.i0(M222, M222, M222, M222, v052, v0222, v0222);
        rub M322 = vub.M(i522);
        rub M422 = vub.M(i622);
        textView322.setBackground(i032);
        vub.j(textView322, i032, M322, M422, stbVar);
        textView322.setEllipsize(truncateAt22);
        textView322.setGravity(17);
        textView322.setSingleLine(true);
        textView322.setText(pf6.M0(z4 ? 2131745888 : 2131745884, null));
        vub.X(textView322, xtb.Ji, stbVar);
        textView322.setTextSize(1, 14.0f);
        textView322.setTypeface(ol.o());
        textView322.setOnClickListener(new View.OnClickListener() { // from class: d06
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                final g06 g06Var = g06.this;
                TLRPC.Chat chat52 = g06Var.l1;
                final byte b2 = 0;
                ol.e3(new Runnable() { // from class: e06
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b222 = b2;
                        g06 g06Var2 = g06Var;
                        switch (b222) {
                            case 0:
                                if (!g06Var2.I) {
                                    g06Var2.m1.setVisibility(4);
                                    g06Var2.n1.setVisibility(0);
                                    break;
                                }
                                break;
                            default:
                                g06Var2.dismiss();
                                break;
                        }
                    }
                }, 400L);
                TLRPC.ChatInvite chatInvite82 = g06Var.k1;
                boolean z7 = z4;
                if (chatInvite82 != null || chat52 == null) {
                    TLRPC.TL_messages_importChatInvite tL_messages_importChatInvite = new TLRPC.TL_messages_importChatInvite();
                    tL_messages_importChatInvite.hash = g06Var.i1;
                    ConnectionsManager.getInstance(g06Var.a).sendRequest(tL_messages_importChatInvite, new hc7(g06Var, j, z7, tL_messages_importChatInvite), 2);
                } else {
                    final byte b22 = 1;
                    zg7.s1(g06Var.a).k(chat52.id, ygc.h(g06Var.a).f(), null, null, true, new Runnable() { // from class: e06
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b222 = b22;
                            g06 g06Var2 = g06Var;
                            switch (b222) {
                                case 0:
                                    if (!g06Var2.I) {
                                        g06Var2.m1.setVisibility(4);
                                        g06Var2.n1.setVisibility(0);
                                        break;
                                    }
                                    break;
                                default:
                                    g06Var2.dismiss();
                                    break;
                            }
                        }
                    }, new r51((byte) 8, g06Var, z7));
                }
            }
        });
        frameLayout222.addView(textView322, tye.t(-1, 48, 8388611, 14, 0, 14, 0));
        TextView textView422 = new TextView(getContext());
        textView422.setGravity(17);
        textView422.setTextSize(1, 14.0f);
        textView422.setText(pf6.M0(z4 ? 2131745886 : 2131745882, null));
        vub.X(textView422, i422, stbVar);
        linearLayout2.addView(textView422, tye.t(-1, -2, 48, 24, 17, 24, 15));
    }

    public static CharSequence y0(TextView textView, TLRPC.ChatInvite chatInvite, int i) {
        String str = chatInvite.participants.get(i).first_name;
        if (str == null) {
            str = "";
        }
        return TextUtils.ellipsize(str.trim(), textView.getPaint(), ol.M(120.0f), TextUtils.TruncateAt.END);
    }

    public static void z0(Context context, e eVar, b41 b41Var, boolean z) {
        if (context == null) {
            if (eVar != null) {
                eVar.getContext();
                return;
            }
            return;
        }
        if (b41Var == null) {
            b41Var = b41.b0(eVar);
        }
        q31 q31Var = new q31(context, eVar.getResourceProvider());
        q31Var.a.f(R.raw.timer_3, 28, 28, null);
        q31Var.b.setText(pf6.M0(2131745875, null));
        q31Var.c.setText(z ? pf6.M0(2131745885, null) : pf6.M0(2131745881, null));
        b41Var.b(q31Var, 2750).j();
    }

    @Override // ky0
    public final void l0() {
        int v0;
        super.l0();
        try {
            if (this.F0 != this.h1 || (v0 = xtb.v0(xtb.d6, this.H0)) == this.F0) {
                return;
            }
            H(v0);
            this.h1 = this.F0;
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }
}
