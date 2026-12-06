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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class v06 extends qy0 {
    public static final /* synthetic */ int p1 = 0;
    public int h1;
    public final String i1;
    public final e j1;
    public final TLRPC.ChatInvite k1;
    public final TLRPC.Chat l1;
    public final TextView m1;
    public final RadialProgressView n1;
    public h41 o1;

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
    public v06(Context context, TLObject tLObject, String str, e eVar, nvb nvbVar) {
        super(1, nvbVar, context, false);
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
        a1a a1aVar;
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
        H(svb.d6);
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
                imageView.setBackground(svb.f0(svb.w0(svb.i6, this.H0), 1, -1));
                qwb.s(imageView, svb.yj, nvbVar, PorterDuff.Mode.SRC_ATOP);
                imageView.setImageResource(R.drawable.ic_layer_close);
                imageView.setOnClickListener(new bf5(this, (byte) 14));
                int M = ul.M(8.0f);
                imageView.setPadding(M, M, M, M);
                frameLayout.addView(imageView, n0f.d(36, 36.0f, 8388661, 6.0f, 8.0f, 8.0f, 0.0f));
                gf0 gf0Var = new gf0(context);
                gf0Var.setRoundRadius(ul.M(45.0f));
                linearLayout.addView(gf0Var, n0f.t(90, 90, 49, 0, 27, 0, 0));
                chatInvite = this.k1;
                if (chatInvite == null) {
                    if (chatInvite.chat != null) {
                        uc0 uc0Var = new uc0(this.k1.chat);
                        TLRPC.ChatInvite chatInvite4 = this.k1;
                        TLRPC.Chat chat2 = chatInvite4.chat;
                        str5 = chat2.title;
                        i = chat2.participants_count;
                        gf0Var.a.U(chat2, uc0Var, chatInvite4);
                        gf0Var.f();
                    } else {
                        uc0 uc0Var2 = new uc0((nvb) null);
                        uc0Var2.j(0L, this.k1.title, null, null);
                        TLRPC.ChatInvite chatInvite5 = this.k1;
                        String str6 = chatInvite5.title;
                        i = chatInvite5.participants_count;
                        gf0Var.n(sr5.i(df4.x(chatInvite5.photo.sizes, 50, false, null, false), this.k1.photo), "50_50", uc0Var2, this.k1);
                        str5 = str6;
                    }
                    TLRPC.ChatInvite chatInvite6 = this.k1;
                    str3 = chatInvite6.about;
                    z2 = chatInvite6.verified;
                    z3 = chatInvite6.fake;
                    z = chatInvite6.scam;
                    str4 = str5;
                } else if (this.l1 != null) {
                    uc0 uc0Var3 = new uc0(this.l1);
                    String str7 = this.l1.title;
                    TLRPC.ChatFull N0 = qh7.s1(this.a).N0(this.l1.id);
                    String str8 = N0 != null ? N0.about : null;
                    i = Math.max(this.l1.participants_count, N0 != null ? N0.participants_count : 0);
                    TLRPC.Chat chat3 = this.l1;
                    gf0Var.a.U(chat3, uc0Var3, chat3);
                    gf0Var.f();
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
                tta ttaVar = new tta(context);
                ttaVar.setTypeface(ul.o());
                ttaVar.setTextSize(20);
                int i3 = svb.j5;
                qwb.W(ttaVar, i3, nvbVar);
                ttaVar.l(str4, false);
                ttaVar.setGravity(17);
                linearLayout.addView(ttaVar, n0f.t(-2, -2, 49, 10, 10, 10, i <= 0 ? 0 : 20));
                if (!z) {
                    a1aVar = svb.f1;
                } else {
                    if (!z3) {
                        if (z2) {
                            ttaVar.i(new uo2(svb.e1, svb.i1));
                        }
                        TLRPC.ChatInvite chatInvite7 = this.k1;
                        z4 = (chatInvite7 == null && ((chatInvite7.channel && !chatInvite7.megagroup) || se2.V(chatInvite7.chat))) || (se2.T(this.l1) && !this.l1.megagroup);
                        isEmpty = TextUtils.isEmpty(str3);
                        TextView textView = new TextView(context);
                        textView.setTextSize(1, 13.0f);
                        int i4 = svb.r5;
                        qwb.X(textView, i4, nvbVar);
                        textView.setSingleLine(true);
                        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                        textView.setEllipsize(truncateAt);
                        if (z4) {
                            lowerCase = fg6.M0(2131752292, null).toLowerCase();
                            i2 = 20;
                        } else {
                            i2 = 20;
                            lowerCase = fg6.M0(2131748385, null).toLowerCase();
                        }
                        textView.setText(lowerCase);
                        linearLayout.addView(textView, n0f.t(-2, -2, 49, 10, 0, 10, !isEmpty ? 0 : i2));
                        if (!isEmpty) {
                            TextView textView2 = new TextView(context);
                            textView2.setGravity(17);
                            textView2.setText(str3);
                            qwb.X(textView2, i3, nvbVar);
                            textView2.setTextSize(1, 15.0f);
                            linearLayout.addView(textView2, n0f.t(-1, -2, 48, 24, 10, 24, 20));
                        }
                        chatInvite2 = this.k1;
                        if (chatInvite2 != null || chatInvite2.request_needed) {
                            FrameLayout frameLayout2 = new FrameLayout(getContext());
                            linearLayout.addView(frameLayout2, n0f.o(-1, -2));
                            RadialProgressView radialProgressView = new RadialProgressView(getContext(), nvbVar);
                            this.n1 = radialProgressView;
                            int i5 = svb.Di;
                            radialProgressView.setProgressColorKey(i5);
                            radialProgressView.setSize(ul.M(32.0f));
                            radialProgressView.setVisibility(4);
                            frameLayout2.addView(radialProgressView, n0f.e(48, 48, 17));
                            TextView textView3 = new TextView(getContext());
                            this.m1 = textView3;
                            int M2 = ul.M(24.0f);
                            int w0 = svb.w0(i5, this.H0);
                            int i6 = svb.Fi;
                            int w02 = svb.w0(i6, this.H0);
                            kg0 i0 = svb.i0(M2, M2, M2, M2, w0, w02, w02);
                            mwb M3 = qwb.M(i5);
                            mwb M4 = qwb.M(i6);
                            textView3.setBackground(i0);
                            qwb.j(textView3, i0, M3, M4, nvbVar);
                            textView3.setEllipsize(truncateAt);
                            textView3.setGravity(17);
                            textView3.setSingleLine(true);
                            textView3.setText(fg6.M0(z4 ? 2131745847 : 2131745843, null));
                            qwb.X(textView3, svb.Hi, nvbVar);
                            textView3.setTextSize(1, 14.0f);
                            textView3.setTypeface(ul.o());
                            textView3.setOnClickListener(new View.OnClickListener() { // from class: s06
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    final v06 v06Var = v06.this;
                                    TLRPC.Chat chat5 = v06Var.l1;
                                    final byte b = 0;
                                    ul.f3(new Runnable() { // from class: t06
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b2 = b;
                                            v06 v06Var2 = v06Var;
                                            switch (b2) {
                                                case 0:
                                                    if (!v06Var2.I) {
                                                        v06Var2.m1.setVisibility(4);
                                                        v06Var2.n1.setVisibility(0);
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    v06Var2.dismiss();
                                                    break;
                                            }
                                        }
                                    }, 400L);
                                    TLRPC.ChatInvite chatInvite8 = v06Var.k1;
                                    boolean z7 = z4;
                                    if (chatInvite8 != null || chat5 == null) {
                                        TLRPC.TL_messages_importChatInvite tL_messages_importChatInvite = new TLRPC.TL_messages_importChatInvite();
                                        tL_messages_importChatInvite.hash = v06Var.i1;
                                        ConnectionsManager.getInstance(v06Var.a).sendRequest(tL_messages_importChatInvite, new xc7(v06Var, j, z7, tL_messages_importChatInvite), 2);
                                    } else {
                                        final byte b2 = 1;
                                        qh7.s1(v06Var.a).k(chat5.id, uic.h(v06Var.a).f(), null, null, true, new Runnable() { // from class: t06
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b22 = b2;
                                                v06 v06Var2 = v06Var;
                                                switch (b22) {
                                                    case 0:
                                                        if (!v06Var2.I) {
                                                            v06Var2.m1.setVisibility(4);
                                                            v06Var2.n1.setVisibility(0);
                                                            break;
                                                        }
                                                        break;
                                                    default:
                                                        v06Var2.dismiss();
                                                        break;
                                                }
                                            }
                                        }, new x51((byte) 8, v06Var, z7));
                                    }
                                }
                            });
                            frameLayout2.addView(textView3, n0f.t(-1, 48, 8388611, 14, 0, 14, 0));
                            TextView textView4 = new TextView(getContext());
                            textView4.setGravity(17);
                            textView4.setTextSize(1, 14.0f);
                            textView4.setText(fg6.M0(z4 ? 2131745845 : 2131745841, null));
                            qwb.X(textView4, i4, nvbVar);
                            linearLayout.addView(textView4, n0f.t(-1, -2, 48, 24, 17, 24, 15));
                        }
                        byte b = 3;
                        if (chatInvite2.participants.isEmpty()) {
                            f = 24.0f;
                            z5 = false;
                        } else {
                            int min = Math.min(this.k1.participants.size(), 3);
                            md0 md0Var = new md0(context, false);
                            md0Var.setAvatarsTextSize(ul.M(20.0f));
                            md0Var.setSize(ul.M(38.0f));
                            md0Var.setCount(min);
                            md0Var.setStepFactor(0.65f);
                            for (int i7 = 0; i7 < min; i7++) {
                                md0Var.b(i7, uic.t0, this.k1.participants.get(i7));
                            }
                            md0Var.a(false);
                            linearLayout.addView(md0Var, n0f.t((int) (((min - 1) * 25.699999f) + 38.0f), 44, 17, 0, 2, 0, 4));
                            TextView textView5 = new TextView(context);
                            textView5.setTextSize(1, 13.0f);
                            qwb.X(textView5, svb.r5, nvbVar);
                            textView5.setGravity(17);
                            if (min == 1) {
                                z5 = false;
                                format = y0(textView5, this.k1, 0).toString();
                            } else {
                                z5 = false;
                                if (min == 2) {
                                    format = fg6.a0("RequestToJoinMembersTwo", null, 2131745835, y0(textView5, this.k1, 0), y0(textView5, this.k1, 1));
                                } else {
                                    if (i == 3) {
                                        f = 24.0f;
                                        format = fg6.a0("RequestToJoinMembersThree", null, 2131745836, y0(textView5, this.k1, 0), y0(textView5, this.k1, 1), y0(textView5, this.k1, 2));
                                        z5 = false;
                                    } else {
                                        f = 24.0f;
                                        int max = Math.max(i - min, 2);
                                        z5 = false;
                                        format = String.format(fg6.J0(max, "RequestToJoinMembersAll"), y0(textView5, this.k1, 0), y0(textView5, this.k1, 1), Integer.valueOf(max));
                                    }
                                    textView5.setText(format);
                                    linearLayout.addView(textView5, n0f.t(-2, -2, 49, 10, 0, 10, 24));
                                }
                            }
                            f = 24.0f;
                            textView5.setText(format);
                            linearLayout.addView(textView5, n0f.t(-2, -2, 49, 10, 0, 10, 24));
                        }
                        TLRPC.ChatInvite chatInvite8 = this.k1;
                        if ((chatInvite8.channel && !chatInvite8.megagroup) || (se2.T(chatInvite8.chat) && !this.k1.chat.megagroup)) {
                            z5 = true;
                        }
                        TextView textView6 = new TextView(getContext());
                        int M5 = ul.M(f);
                        int i8 = svb.Di;
                        int w03 = svb.w0(i8, this.H0);
                        int i9 = svb.Fi;
                        int w04 = svb.w0(i9, this.H0);
                        kg0 i02 = svb.i0(M5, M5, M5, M5, w03, w04, w04);
                        mwb M6 = qwb.M(i8);
                        mwb M7 = qwb.M(i9);
                        textView6.setBackground(i02);
                        qwb.j(textView6, i02, M6, M7, nvbVar);
                        b7f.b(textView6, 0.02f, 1.2f);
                        textView6.setEllipsize(TextUtils.TruncateAt.END);
                        textView6.setGravity(17);
                        textView6.setSingleLine(true);
                        textView6.setText(fg6.M0(z5 ? 2131746337 : 2131746336, null));
                        xg4.w(textView6, svb.Hi, nvbVar, 1, 14.0f);
                        linearLayout.addView(textView6, n0f.t(-1, 48, 8388611, 14, 0, 14, 14));
                        textView6.setOnClickListener(new qz(this, j, b));
                        return;
                    }
                    a1aVar = svb.g1;
                }
                ttaVar.i(a1aVar);
                TLRPC.ChatInvite chatInvite72 = this.k1;
                if (chatInvite72 == null) {
                }
                isEmpty = TextUtils.isEmpty(str3);
                TextView textView7 = new TextView(context);
                textView7.setTextSize(1, 13.0f);
                int i42 = svb.r5;
                qwb.X(textView7, i42, nvbVar);
                textView7.setSingleLine(true);
                TextUtils.TruncateAt truncateAt2 = TextUtils.TruncateAt.END;
                textView7.setEllipsize(truncateAt2);
                if (z4) {
                }
                textView7.setText(lowerCase);
                linearLayout.addView(textView7, n0f.t(-2, -2, 49, 10, 0, 10, !isEmpty ? 0 : i2));
                if (!isEmpty) {
                }
                chatInvite2 = this.k1;
                if (chatInvite2 != null) {
                }
                FrameLayout frameLayout22 = new FrameLayout(getContext());
                linearLayout.addView(frameLayout22, n0f.o(-1, -2));
                RadialProgressView radialProgressView2 = new RadialProgressView(getContext(), nvbVar);
                this.n1 = radialProgressView2;
                int i52 = svb.Di;
                radialProgressView2.setProgressColorKey(i52);
                radialProgressView2.setSize(ul.M(32.0f));
                radialProgressView2.setVisibility(4);
                frameLayout22.addView(radialProgressView2, n0f.e(48, 48, 17));
                TextView textView32 = new TextView(getContext());
                this.m1 = textView32;
                int M22 = ul.M(24.0f);
                int w05 = svb.w0(i52, this.H0);
                int i62 = svb.Fi;
                int w022 = svb.w0(i62, this.H0);
                kg0 i03 = svb.i0(M22, M22, M22, M22, w05, w022, w022);
                mwb M32 = qwb.M(i52);
                mwb M42 = qwb.M(i62);
                textView32.setBackground(i03);
                qwb.j(textView32, i03, M32, M42, nvbVar);
                textView32.setEllipsize(truncateAt2);
                textView32.setGravity(17);
                textView32.setSingleLine(true);
                textView32.setText(fg6.M0(z4 ? 2131745847 : 2131745843, null));
                qwb.X(textView32, svb.Hi, nvbVar);
                textView32.setTextSize(1, 14.0f);
                textView32.setTypeface(ul.o());
                textView32.setOnClickListener(new View.OnClickListener() { // from class: s06
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        final v06 v06Var = v06.this;
                        TLRPC.Chat chat5 = v06Var.l1;
                        final byte b2 = 0;
                        ul.f3(new Runnable() { // from class: t06
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b22 = b2;
                                v06 v06Var2 = v06Var;
                                switch (b22) {
                                    case 0:
                                        if (!v06Var2.I) {
                                            v06Var2.m1.setVisibility(4);
                                            v06Var2.n1.setVisibility(0);
                                            break;
                                        }
                                        break;
                                    default:
                                        v06Var2.dismiss();
                                        break;
                                }
                            }
                        }, 400L);
                        TLRPC.ChatInvite chatInvite82 = v06Var.k1;
                        boolean z7 = z4;
                        if (chatInvite82 != null || chat5 == null) {
                            TLRPC.TL_messages_importChatInvite tL_messages_importChatInvite = new TLRPC.TL_messages_importChatInvite();
                            tL_messages_importChatInvite.hash = v06Var.i1;
                            ConnectionsManager.getInstance(v06Var.a).sendRequest(tL_messages_importChatInvite, new xc7(v06Var, j, z7, tL_messages_importChatInvite), 2);
                        } else {
                            final byte b22 = 1;
                            qh7.s1(v06Var.a).k(chat5.id, uic.h(v06Var.a).f(), null, null, true, new Runnable() { // from class: t06
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b222 = b22;
                                    v06 v06Var2 = v06Var;
                                    switch (b222) {
                                        case 0:
                                            if (!v06Var2.I) {
                                                v06Var2.m1.setVisibility(4);
                                                v06Var2.n1.setVisibility(0);
                                                break;
                                            }
                                            break;
                                        default:
                                            v06Var2.dismiss();
                                            break;
                                    }
                                }
                            }, new x51((byte) 8, v06Var, z7));
                        }
                    }
                });
                frameLayout22.addView(textView32, n0f.t(-1, 48, 8388611, 14, 0, 14, 0));
                TextView textView42 = new TextView(getContext());
                textView42.setGravity(17);
                textView42.setTextSize(1, 14.0f);
                textView42.setText(fg6.M0(z4 ? 2131745845 : 2131745841, null));
                qwb.X(textView42, i42, nvbVar);
                linearLayout.addView(textView42, n0f.t(-1, -2, 48, 24, 17, 24, 15));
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
        imageView2.setBackground(svb.f0(svb.w0(svb.i6, this.H0), 1, -1));
        qwb.s(imageView2, svb.yj, nvbVar, PorterDuff.Mode.SRC_ATOP);
        imageView2.setImageResource(R.drawable.ic_layer_close);
        imageView2.setOnClickListener(new bf5(this, (byte) 14));
        int M8 = ul.M(8.0f);
        imageView2.setPadding(M8, M8, M8, M8);
        frameLayout3.addView(imageView2, n0f.d(36, 36.0f, 8388661, 6.0f, 8.0f, 8.0f, 0.0f));
        gf0 gf0Var2 = new gf0(context);
        gf0Var2.setRoundRadius(ul.M(45.0f));
        linearLayout2.addView(gf0Var2, n0f.t(90, 90, 49, 0, 27, 0, 0));
        chatInvite = this.k1;
        if (chatInvite == null) {
        }
        tta ttaVar2 = new tta(context);
        ttaVar2.setTypeface(ul.o());
        ttaVar2.setTextSize(20);
        int i32 = svb.j5;
        qwb.W(ttaVar2, i32, nvbVar);
        ttaVar2.l(str4, false);
        ttaVar2.setGravity(17);
        linearLayout2.addView(ttaVar2, n0f.t(-2, -2, 49, 10, 10, 10, i <= 0 ? 0 : 20));
        if (!z) {
        }
        ttaVar2.i(a1aVar);
        TLRPC.ChatInvite chatInvite722 = this.k1;
        if (chatInvite722 == null) {
        }
        isEmpty = TextUtils.isEmpty(str3);
        TextView textView72 = new TextView(context);
        textView72.setTextSize(1, 13.0f);
        int i422 = svb.r5;
        qwb.X(textView72, i422, nvbVar);
        textView72.setSingleLine(true);
        TextUtils.TruncateAt truncateAt22 = TextUtils.TruncateAt.END;
        textView72.setEllipsize(truncateAt22);
        if (z4) {
        }
        textView72.setText(lowerCase);
        linearLayout2.addView(textView72, n0f.t(-2, -2, 49, 10, 0, 10, !isEmpty ? 0 : i2));
        if (!isEmpty) {
        }
        chatInvite2 = this.k1;
        if (chatInvite2 != null) {
        }
        FrameLayout frameLayout222 = new FrameLayout(getContext());
        linearLayout2.addView(frameLayout222, n0f.o(-1, -2));
        RadialProgressView radialProgressView22 = new RadialProgressView(getContext(), nvbVar);
        this.n1 = radialProgressView22;
        int i522 = svb.Di;
        radialProgressView22.setProgressColorKey(i522);
        radialProgressView22.setSize(ul.M(32.0f));
        radialProgressView22.setVisibility(4);
        frameLayout222.addView(radialProgressView22, n0f.e(48, 48, 17));
        TextView textView322 = new TextView(getContext());
        this.m1 = textView322;
        int M222 = ul.M(24.0f);
        int w052 = svb.w0(i522, this.H0);
        int i622 = svb.Fi;
        int w0222 = svb.w0(i622, this.H0);
        kg0 i032 = svb.i0(M222, M222, M222, M222, w052, w0222, w0222);
        mwb M322 = qwb.M(i522);
        mwb M422 = qwb.M(i622);
        textView322.setBackground(i032);
        qwb.j(textView322, i032, M322, M422, nvbVar);
        textView322.setEllipsize(truncateAt22);
        textView322.setGravity(17);
        textView322.setSingleLine(true);
        textView322.setText(fg6.M0(z4 ? 2131745847 : 2131745843, null));
        qwb.X(textView322, svb.Hi, nvbVar);
        textView322.setTextSize(1, 14.0f);
        textView322.setTypeface(ul.o());
        textView322.setOnClickListener(new View.OnClickListener() { // from class: s06
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                final v06 v06Var = v06.this;
                TLRPC.Chat chat52 = v06Var.l1;
                final byte b2 = 0;
                ul.f3(new Runnable() { // from class: t06
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b222 = b2;
                        v06 v06Var2 = v06Var;
                        switch (b222) {
                            case 0:
                                if (!v06Var2.I) {
                                    v06Var2.m1.setVisibility(4);
                                    v06Var2.n1.setVisibility(0);
                                    break;
                                }
                                break;
                            default:
                                v06Var2.dismiss();
                                break;
                        }
                    }
                }, 400L);
                TLRPC.ChatInvite chatInvite82 = v06Var.k1;
                boolean z7 = z4;
                if (chatInvite82 != null || chat52 == null) {
                    TLRPC.TL_messages_importChatInvite tL_messages_importChatInvite = new TLRPC.TL_messages_importChatInvite();
                    tL_messages_importChatInvite.hash = v06Var.i1;
                    ConnectionsManager.getInstance(v06Var.a).sendRequest(tL_messages_importChatInvite, new xc7(v06Var, j, z7, tL_messages_importChatInvite), 2);
                } else {
                    final byte b22 = 1;
                    qh7.s1(v06Var.a).k(chat52.id, uic.h(v06Var.a).f(), null, null, true, new Runnable() { // from class: t06
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b222 = b22;
                            v06 v06Var2 = v06Var;
                            switch (b222) {
                                case 0:
                                    if (!v06Var2.I) {
                                        v06Var2.m1.setVisibility(4);
                                        v06Var2.n1.setVisibility(0);
                                        break;
                                    }
                                    break;
                                default:
                                    v06Var2.dismiss();
                                    break;
                            }
                        }
                    }, new x51((byte) 8, v06Var, z7));
                }
            }
        });
        frameLayout222.addView(textView322, n0f.t(-1, 48, 8388611, 14, 0, 14, 0));
        TextView textView422 = new TextView(getContext());
        textView422.setGravity(17);
        textView422.setTextSize(1, 14.0f);
        textView422.setText(fg6.M0(z4 ? 2131745845 : 2131745841, null));
        qwb.X(textView422, i422, nvbVar);
        linearLayout2.addView(textView422, n0f.t(-1, -2, 48, 24, 17, 24, 15));
    }

    public static CharSequence y0(TextView textView, TLRPC.ChatInvite chatInvite, int i) {
        String str = chatInvite.participants.get(i).first_name;
        if (str == null) {
            str = "";
        }
        return TextUtils.ellipsize(str.trim(), textView.getPaint(), ul.M(120.0f), TextUtils.TruncateAt.END);
    }

    public static void z0(Context context, e eVar, h41 h41Var, boolean z) {
        if (context == null) {
            if (eVar != null) {
                eVar.getContext();
                return;
            }
            return;
        }
        if (h41Var == null) {
            h41Var = h41.b0(eVar);
        }
        w31 w31Var = new w31(context, eVar.getResourceProvider());
        w31Var.a.f(R.raw.timer_3, 28, 28, null);
        w31Var.b.setText(fg6.M0(2131745834, null));
        w31Var.c.setText(z ? fg6.M0(2131745844, null) : fg6.M0(2131745840, null));
        h41Var.b(w31Var, 2750).j();
    }

    @Override // qy0
    public final void l0() {
        int w0;
        super.l0();
        try {
            if (this.F0 != this.h1 || (w0 = svb.w0(svb.d6, this.H0)) == this.F0) {
                return;
            }
            G(w0);
            this.h1 = this.F0;
        } catch (Exception e) {
            if4.g(e, true);
        }
    }
}
