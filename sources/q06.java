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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class q06 extends ly0 {
    public static final /* synthetic */ int p1 = 0;
    public int h1;
    public final String i1;
    public final e j1;
    public final TLRPC.ChatInvite k1;
    public final TLRPC.Chat l1;
    public final TextView m1;
    public final RadialProgressView n1;
    public c41 o1;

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
    public q06(Context context, TLObject tLObject, String str, e eVar, hvb hvbVar) {
        super(1, hvbVar, context, false);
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
        p0a p0aVar;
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
        H(lvb.d6);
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
                imageView.setBackground(lvb.f0(lvb.v0(lvb.i6, this.H0), 1, -1));
                jwb.s(imageView, lvb.Aj, hvbVar, PorterDuff.Mode.SRC_ATOP);
                imageView.setImageResource(R.drawable.ic_layer_close);
                imageView.setOnClickListener(new ve5(this, (byte) 14));
                int M = pl.M(8.0f);
                imageView.setPadding(M, M, M, M);
                frameLayout.addView(imageView, j0f.d(36, 36.0f, 8388661, 6.0f, 8.0f, 8.0f, 0.0f));
                bf0 bf0Var = new bf0(context);
                bf0Var.setRoundRadius(pl.M(45.0f));
                linearLayout.addView(bf0Var, j0f.t(90, 90, 49, 0, 27, 0, 0));
                chatInvite = this.k1;
                if (chatInvite == null) {
                    if (chatInvite.chat != null) {
                        pc0 pc0Var = new pc0(this.k1.chat);
                        TLRPC.ChatInvite chatInvite4 = this.k1;
                        TLRPC.Chat chat2 = chatInvite4.chat;
                        str5 = chat2.title;
                        i = chat2.participants_count;
                        bf0Var.a.U(chat2, pc0Var, chatInvite4);
                        bf0Var.f();
                    } else {
                        pc0 pc0Var2 = new pc0((hvb) null);
                        pc0Var2.j(0L, this.k1.title, null, null);
                        TLRPC.ChatInvite chatInvite5 = this.k1;
                        String str6 = chatInvite5.title;
                        i = chatInvite5.participants_count;
                        bf0Var.n(lr5.i(ze4.x(chatInvite5.photo.sizes, 50, false, null, false), this.k1.photo), "50_50", pc0Var2, this.k1);
                        str5 = str6;
                    }
                    TLRPC.ChatInvite chatInvite6 = this.k1;
                    str3 = chatInvite6.about;
                    z2 = chatInvite6.verified;
                    z3 = chatInvite6.fake;
                    z = chatInvite6.scam;
                    str4 = str5;
                } else if (this.l1 != null) {
                    pc0 pc0Var3 = new pc0(this.l1);
                    String str7 = this.l1.title;
                    TLRPC.ChatFull N0 = kh7.s1(this.a).N0(this.l1.id);
                    String str8 = N0 != null ? N0.about : null;
                    i = Math.max(this.l1.participants_count, N0 != null ? N0.participants_count : 0);
                    TLRPC.Chat chat3 = this.l1;
                    bf0Var.a.U(chat3, pc0Var3, chat3);
                    bf0Var.f();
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
                gta gtaVar = new gta(context);
                gtaVar.setTypeface(pl.o());
                gtaVar.setTextSize(20);
                int i3 = lvb.j5;
                jwb.W(gtaVar, i3, hvbVar);
                gtaVar.l(str4, false);
                gtaVar.setGravity(17);
                linearLayout.addView(gtaVar, j0f.t(-2, -2, 49, 10, 10, 10, i <= 0 ? 0 : 20));
                if (!z) {
                    p0aVar = lvb.f1;
                } else {
                    if (!z3) {
                        if (z2) {
                            gtaVar.i(new qo2(lvb.e1, lvb.i1));
                        }
                        TLRPC.ChatInvite chatInvite7 = this.k1;
                        z4 = (chatInvite7 == null && ((chatInvite7.channel && !chatInvite7.megagroup) || ne2.V(chatInvite7.chat))) || (ne2.T(this.l1) && !this.l1.megagroup);
                        isEmpty = TextUtils.isEmpty(str3);
                        TextView textView = new TextView(context);
                        textView.setTextSize(1, 13.0f);
                        int i4 = lvb.r5;
                        jwb.X(textView, i4, hvbVar);
                        textView.setSingleLine(true);
                        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                        textView.setEllipsize(truncateAt);
                        if (z4) {
                            lowerCase = ag6.M0(2131752291, null).toLowerCase();
                            i2 = 20;
                        } else {
                            i2 = 20;
                            lowerCase = ag6.M0(2131748384, null).toLowerCase();
                        }
                        textView.setText(lowerCase);
                        linearLayout.addView(textView, j0f.t(-2, -2, 49, 10, 0, 10, !isEmpty ? 0 : i2));
                        if (!isEmpty) {
                            TextView textView2 = new TextView(context);
                            textView2.setGravity(17);
                            textView2.setText(str3);
                            jwb.X(textView2, i3, hvbVar);
                            textView2.setTextSize(1, 15.0f);
                            linearLayout.addView(textView2, j0f.t(-1, -2, 48, 24, 10, 24, 20));
                        }
                        chatInvite2 = this.k1;
                        if (chatInvite2 != null || chatInvite2.request_needed) {
                            FrameLayout frameLayout2 = new FrameLayout(getContext());
                            linearLayout.addView(frameLayout2, j0f.o(-1, -2));
                            RadialProgressView radialProgressView = new RadialProgressView(getContext(), hvbVar);
                            this.n1 = radialProgressView;
                            int i5 = lvb.Fi;
                            radialProgressView.setProgressColorKey(i5);
                            radialProgressView.setSize(pl.M(32.0f));
                            radialProgressView.setVisibility(4);
                            frameLayout2.addView(radialProgressView, j0f.e(48, 48, 17));
                            TextView textView3 = new TextView(getContext());
                            this.m1 = textView3;
                            int M2 = pl.M(24.0f);
                            int v0 = lvb.v0(i5, this.H0);
                            int i6 = lvb.Hi;
                            int v02 = lvb.v0(i6, this.H0);
                            fg0 i0 = lvb.i0(M2, M2, M2, M2, v0, v02, v02);
                            fwb M3 = jwb.M(i5);
                            fwb M4 = jwb.M(i6);
                            textView3.setBackground(i0);
                            jwb.j(textView3, i0, M3, M4, hvbVar);
                            textView3.setEllipsize(truncateAt);
                            textView3.setGravity(17);
                            textView3.setSingleLine(true);
                            textView3.setText(ag6.M0(z4 ? 2131745846 : 2131745842, null));
                            jwb.X(textView3, lvb.Ji, hvbVar);
                            textView3.setTextSize(1, 14.0f);
                            textView3.setTypeface(pl.o());
                            textView3.setOnClickListener(new View.OnClickListener() { // from class: n06
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    final q06 q06Var = q06.this;
                                    TLRPC.Chat chat5 = q06Var.l1;
                                    final byte b = 0;
                                    pl.f3(new Runnable() { // from class: o06
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b2 = b;
                                            q06 q06Var2 = q06Var;
                                            switch (b2) {
                                                case 0:
                                                    if (!q06Var2.I) {
                                                        q06Var2.m1.setVisibility(4);
                                                        q06Var2.n1.setVisibility(0);
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    q06Var2.dismiss();
                                                    break;
                                            }
                                        }
                                    }, 400L);
                                    TLRPC.ChatInvite chatInvite8 = q06Var.k1;
                                    boolean z7 = z4;
                                    if (chatInvite8 != null || chat5 == null) {
                                        TLRPC.TL_messages_importChatInvite tL_messages_importChatInvite = new TLRPC.TL_messages_importChatInvite();
                                        tL_messages_importChatInvite.hash = q06Var.i1;
                                        ConnectionsManager.getInstance(q06Var.a).sendRequest(tL_messages_importChatInvite, new qc7(q06Var, j, z7, tL_messages_importChatInvite), 2);
                                    } else {
                                        final byte b2 = 1;
                                        kh7.s1(q06Var.a).k(chat5.id, nic.h(q06Var.a).f(), null, null, true, new Runnable() { // from class: o06
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b22 = b2;
                                                q06 q06Var2 = q06Var;
                                                switch (b22) {
                                                    case 0:
                                                        if (!q06Var2.I) {
                                                            q06Var2.m1.setVisibility(4);
                                                            q06Var2.n1.setVisibility(0);
                                                            break;
                                                        }
                                                        break;
                                                    default:
                                                        q06Var2.dismiss();
                                                        break;
                                                }
                                            }
                                        }, new s51((byte) 8, q06Var, z7));
                                    }
                                }
                            });
                            frameLayout2.addView(textView3, j0f.t(-1, 48, 8388611, 14, 0, 14, 0));
                            TextView textView4 = new TextView(getContext());
                            textView4.setGravity(17);
                            textView4.setTextSize(1, 14.0f);
                            textView4.setText(ag6.M0(z4 ? 2131745844 : 2131745840, null));
                            jwb.X(textView4, i4, hvbVar);
                            linearLayout.addView(textView4, j0f.t(-1, -2, 48, 24, 17, 24, 15));
                        }
                        byte b = 3;
                        if (chatInvite2.participants.isEmpty()) {
                            f = 24.0f;
                            z5 = false;
                        } else {
                            int min = Math.min(this.k1.participants.size(), 3);
                            hd0 hd0Var = new hd0(context, false);
                            hd0Var.setAvatarsTextSize(pl.M(20.0f));
                            hd0Var.setSize(pl.M(38.0f));
                            hd0Var.setCount(min);
                            hd0Var.setStepFactor(0.65f);
                            for (int i7 = 0; i7 < min; i7++) {
                                hd0Var.b(i7, nic.t0, this.k1.participants.get(i7));
                            }
                            hd0Var.a(false);
                            linearLayout.addView(hd0Var, j0f.t((int) (((min - 1) * 25.699999f) + 38.0f), 44, 17, 0, 2, 0, 4));
                            TextView textView5 = new TextView(context);
                            textView5.setTextSize(1, 13.0f);
                            jwb.X(textView5, lvb.r5, hvbVar);
                            textView5.setGravity(17);
                            if (min == 1) {
                                z5 = false;
                                format = y0(textView5, this.k1, 0).toString();
                            } else {
                                z5 = false;
                                if (min == 2) {
                                    format = ag6.a0("RequestToJoinMembersTwo", null, 2131745834, y0(textView5, this.k1, 0), y0(textView5, this.k1, 1));
                                } else {
                                    if (i == 3) {
                                        f = 24.0f;
                                        format = ag6.a0("RequestToJoinMembersThree", null, 2131745835, y0(textView5, this.k1, 0), y0(textView5, this.k1, 1), y0(textView5, this.k1, 2));
                                        z5 = false;
                                    } else {
                                        f = 24.0f;
                                        int max = Math.max(i - min, 2);
                                        z5 = false;
                                        format = String.format(ag6.J0(max, "RequestToJoinMembersAll"), y0(textView5, this.k1, 0), y0(textView5, this.k1, 1), Integer.valueOf(max));
                                    }
                                    textView5.setText(format);
                                    linearLayout.addView(textView5, j0f.t(-2, -2, 49, 10, 0, 10, 24));
                                }
                            }
                            f = 24.0f;
                            textView5.setText(format);
                            linearLayout.addView(textView5, j0f.t(-2, -2, 49, 10, 0, 10, 24));
                        }
                        TLRPC.ChatInvite chatInvite8 = this.k1;
                        if ((chatInvite8.channel && !chatInvite8.megagroup) || (ne2.T(chatInvite8.chat) && !this.k1.chat.megagroup)) {
                            z5 = true;
                        }
                        TextView textView6 = new TextView(getContext());
                        int M5 = pl.M(f);
                        int i8 = lvb.Fi;
                        int v03 = lvb.v0(i8, this.H0);
                        int i9 = lvb.Hi;
                        int v04 = lvb.v0(i9, this.H0);
                        fg0 i02 = lvb.i0(M5, M5, M5, M5, v03, v04, v04);
                        fwb M6 = jwb.M(i8);
                        fwb M7 = jwb.M(i9);
                        textView6.setBackground(i02);
                        jwb.j(textView6, i02, M6, M7, hvbVar);
                        x6f.b(textView6, 0.02f, 1.2f);
                        textView6.setEllipsize(TextUtils.TruncateAt.END);
                        textView6.setGravity(17);
                        textView6.setSingleLine(true);
                        textView6.setText(ag6.M0(z5 ? 2131746336 : 2131746335, null));
                        tg4.x(textView6, lvb.Ji, hvbVar, 1, 14.0f);
                        linearLayout.addView(textView6, j0f.t(-1, 48, 8388611, 14, 0, 14, 14));
                        textView6.setOnClickListener(new lz(this, j, b));
                        return;
                    }
                    p0aVar = lvb.g1;
                }
                gtaVar.i(p0aVar);
                TLRPC.ChatInvite chatInvite72 = this.k1;
                if (chatInvite72 == null) {
                }
                isEmpty = TextUtils.isEmpty(str3);
                TextView textView7 = new TextView(context);
                textView7.setTextSize(1, 13.0f);
                int i42 = lvb.r5;
                jwb.X(textView7, i42, hvbVar);
                textView7.setSingleLine(true);
                TextUtils.TruncateAt truncateAt2 = TextUtils.TruncateAt.END;
                textView7.setEllipsize(truncateAt2);
                if (z4) {
                }
                textView7.setText(lowerCase);
                linearLayout.addView(textView7, j0f.t(-2, -2, 49, 10, 0, 10, !isEmpty ? 0 : i2));
                if (!isEmpty) {
                }
                chatInvite2 = this.k1;
                if (chatInvite2 != null) {
                }
                FrameLayout frameLayout22 = new FrameLayout(getContext());
                linearLayout.addView(frameLayout22, j0f.o(-1, -2));
                RadialProgressView radialProgressView2 = new RadialProgressView(getContext(), hvbVar);
                this.n1 = radialProgressView2;
                int i52 = lvb.Fi;
                radialProgressView2.setProgressColorKey(i52);
                radialProgressView2.setSize(pl.M(32.0f));
                radialProgressView2.setVisibility(4);
                frameLayout22.addView(radialProgressView2, j0f.e(48, 48, 17));
                TextView textView32 = new TextView(getContext());
                this.m1 = textView32;
                int M22 = pl.M(24.0f);
                int v05 = lvb.v0(i52, this.H0);
                int i62 = lvb.Hi;
                int v022 = lvb.v0(i62, this.H0);
                fg0 i03 = lvb.i0(M22, M22, M22, M22, v05, v022, v022);
                fwb M32 = jwb.M(i52);
                fwb M42 = jwb.M(i62);
                textView32.setBackground(i03);
                jwb.j(textView32, i03, M32, M42, hvbVar);
                textView32.setEllipsize(truncateAt2);
                textView32.setGravity(17);
                textView32.setSingleLine(true);
                textView32.setText(ag6.M0(z4 ? 2131745846 : 2131745842, null));
                jwb.X(textView32, lvb.Ji, hvbVar);
                textView32.setTextSize(1, 14.0f);
                textView32.setTypeface(pl.o());
                textView32.setOnClickListener(new View.OnClickListener() { // from class: n06
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        final q06 q06Var = q06.this;
                        TLRPC.Chat chat5 = q06Var.l1;
                        final byte b2 = 0;
                        pl.f3(new Runnable() { // from class: o06
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b22 = b2;
                                q06 q06Var2 = q06Var;
                                switch (b22) {
                                    case 0:
                                        if (!q06Var2.I) {
                                            q06Var2.m1.setVisibility(4);
                                            q06Var2.n1.setVisibility(0);
                                            break;
                                        }
                                        break;
                                    default:
                                        q06Var2.dismiss();
                                        break;
                                }
                            }
                        }, 400L);
                        TLRPC.ChatInvite chatInvite82 = q06Var.k1;
                        boolean z7 = z4;
                        if (chatInvite82 != null || chat5 == null) {
                            TLRPC.TL_messages_importChatInvite tL_messages_importChatInvite = new TLRPC.TL_messages_importChatInvite();
                            tL_messages_importChatInvite.hash = q06Var.i1;
                            ConnectionsManager.getInstance(q06Var.a).sendRequest(tL_messages_importChatInvite, new qc7(q06Var, j, z7, tL_messages_importChatInvite), 2);
                        } else {
                            final byte b22 = 1;
                            kh7.s1(q06Var.a).k(chat5.id, nic.h(q06Var.a).f(), null, null, true, new Runnable() { // from class: o06
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b222 = b22;
                                    q06 q06Var2 = q06Var;
                                    switch (b222) {
                                        case 0:
                                            if (!q06Var2.I) {
                                                q06Var2.m1.setVisibility(4);
                                                q06Var2.n1.setVisibility(0);
                                                break;
                                            }
                                            break;
                                        default:
                                            q06Var2.dismiss();
                                            break;
                                    }
                                }
                            }, new s51((byte) 8, q06Var, z7));
                        }
                    }
                });
                frameLayout22.addView(textView32, j0f.t(-1, 48, 8388611, 14, 0, 14, 0));
                TextView textView42 = new TextView(getContext());
                textView42.setGravity(17);
                textView42.setTextSize(1, 14.0f);
                textView42.setText(ag6.M0(z4 ? 2131745844 : 2131745840, null));
                jwb.X(textView42, i42, hvbVar);
                linearLayout.addView(textView42, j0f.t(-1, -2, 48, 24, 17, 24, 15));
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
        imageView2.setBackground(lvb.f0(lvb.v0(lvb.i6, this.H0), 1, -1));
        jwb.s(imageView2, lvb.Aj, hvbVar, PorterDuff.Mode.SRC_ATOP);
        imageView2.setImageResource(R.drawable.ic_layer_close);
        imageView2.setOnClickListener(new ve5(this, (byte) 14));
        int M8 = pl.M(8.0f);
        imageView2.setPadding(M8, M8, M8, M8);
        frameLayout3.addView(imageView2, j0f.d(36, 36.0f, 8388661, 6.0f, 8.0f, 8.0f, 0.0f));
        bf0 bf0Var2 = new bf0(context);
        bf0Var2.setRoundRadius(pl.M(45.0f));
        linearLayout2.addView(bf0Var2, j0f.t(90, 90, 49, 0, 27, 0, 0));
        chatInvite = this.k1;
        if (chatInvite == null) {
        }
        gta gtaVar2 = new gta(context);
        gtaVar2.setTypeface(pl.o());
        gtaVar2.setTextSize(20);
        int i32 = lvb.j5;
        jwb.W(gtaVar2, i32, hvbVar);
        gtaVar2.l(str4, false);
        gtaVar2.setGravity(17);
        linearLayout2.addView(gtaVar2, j0f.t(-2, -2, 49, 10, 10, 10, i <= 0 ? 0 : 20));
        if (!z) {
        }
        gtaVar2.i(p0aVar);
        TLRPC.ChatInvite chatInvite722 = this.k1;
        if (chatInvite722 == null) {
        }
        isEmpty = TextUtils.isEmpty(str3);
        TextView textView72 = new TextView(context);
        textView72.setTextSize(1, 13.0f);
        int i422 = lvb.r5;
        jwb.X(textView72, i422, hvbVar);
        textView72.setSingleLine(true);
        TextUtils.TruncateAt truncateAt22 = TextUtils.TruncateAt.END;
        textView72.setEllipsize(truncateAt22);
        if (z4) {
        }
        textView72.setText(lowerCase);
        linearLayout2.addView(textView72, j0f.t(-2, -2, 49, 10, 0, 10, !isEmpty ? 0 : i2));
        if (!isEmpty) {
        }
        chatInvite2 = this.k1;
        if (chatInvite2 != null) {
        }
        FrameLayout frameLayout222 = new FrameLayout(getContext());
        linearLayout2.addView(frameLayout222, j0f.o(-1, -2));
        RadialProgressView radialProgressView22 = new RadialProgressView(getContext(), hvbVar);
        this.n1 = radialProgressView22;
        int i522 = lvb.Fi;
        radialProgressView22.setProgressColorKey(i522);
        radialProgressView22.setSize(pl.M(32.0f));
        radialProgressView22.setVisibility(4);
        frameLayout222.addView(radialProgressView22, j0f.e(48, 48, 17));
        TextView textView322 = new TextView(getContext());
        this.m1 = textView322;
        int M222 = pl.M(24.0f);
        int v052 = lvb.v0(i522, this.H0);
        int i622 = lvb.Hi;
        int v0222 = lvb.v0(i622, this.H0);
        fg0 i032 = lvb.i0(M222, M222, M222, M222, v052, v0222, v0222);
        fwb M322 = jwb.M(i522);
        fwb M422 = jwb.M(i622);
        textView322.setBackground(i032);
        jwb.j(textView322, i032, M322, M422, hvbVar);
        textView322.setEllipsize(truncateAt22);
        textView322.setGravity(17);
        textView322.setSingleLine(true);
        textView322.setText(ag6.M0(z4 ? 2131745846 : 2131745842, null));
        jwb.X(textView322, lvb.Ji, hvbVar);
        textView322.setTextSize(1, 14.0f);
        textView322.setTypeface(pl.o());
        textView322.setOnClickListener(new View.OnClickListener() { // from class: n06
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                final q06 q06Var = q06.this;
                TLRPC.Chat chat52 = q06Var.l1;
                final byte b2 = 0;
                pl.f3(new Runnable() { // from class: o06
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b222 = b2;
                        q06 q06Var2 = q06Var;
                        switch (b222) {
                            case 0:
                                if (!q06Var2.I) {
                                    q06Var2.m1.setVisibility(4);
                                    q06Var2.n1.setVisibility(0);
                                    break;
                                }
                                break;
                            default:
                                q06Var2.dismiss();
                                break;
                        }
                    }
                }, 400L);
                TLRPC.ChatInvite chatInvite82 = q06Var.k1;
                boolean z7 = z4;
                if (chatInvite82 != null || chat52 == null) {
                    TLRPC.TL_messages_importChatInvite tL_messages_importChatInvite = new TLRPC.TL_messages_importChatInvite();
                    tL_messages_importChatInvite.hash = q06Var.i1;
                    ConnectionsManager.getInstance(q06Var.a).sendRequest(tL_messages_importChatInvite, new qc7(q06Var, j, z7, tL_messages_importChatInvite), 2);
                } else {
                    final byte b22 = 1;
                    kh7.s1(q06Var.a).k(chat52.id, nic.h(q06Var.a).f(), null, null, true, new Runnable() { // from class: o06
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b222 = b22;
                            q06 q06Var2 = q06Var;
                            switch (b222) {
                                case 0:
                                    if (!q06Var2.I) {
                                        q06Var2.m1.setVisibility(4);
                                        q06Var2.n1.setVisibility(0);
                                        break;
                                    }
                                    break;
                                default:
                                    q06Var2.dismiss();
                                    break;
                            }
                        }
                    }, new s51((byte) 8, q06Var, z7));
                }
            }
        });
        frameLayout222.addView(textView322, j0f.t(-1, 48, 8388611, 14, 0, 14, 0));
        TextView textView422 = new TextView(getContext());
        textView422.setGravity(17);
        textView422.setTextSize(1, 14.0f);
        textView422.setText(ag6.M0(z4 ? 2131745844 : 2131745840, null));
        jwb.X(textView422, i422, hvbVar);
        linearLayout2.addView(textView422, j0f.t(-1, -2, 48, 24, 17, 24, 15));
    }

    public static CharSequence y0(TextView textView, TLRPC.ChatInvite chatInvite, int i) {
        String str = chatInvite.participants.get(i).first_name;
        if (str == null) {
            str = "";
        }
        return TextUtils.ellipsize(str.trim(), textView.getPaint(), pl.M(120.0f), TextUtils.TruncateAt.END);
    }

    public static void z0(Context context, e eVar, c41 c41Var, boolean z) {
        if (context == null) {
            if (eVar != null) {
                eVar.getContext();
                return;
            }
            return;
        }
        if (c41Var == null) {
            c41Var = c41.b0(eVar);
        }
        r31 r31Var = new r31(context, eVar.getResourceProvider());
        r31Var.a.f(R.raw.timer_3, 28, 28, null);
        r31Var.b.setText(ag6.M0(2131745833, null));
        r31Var.c.setText(z ? ag6.M0(2131745843, null) : ag6.M0(2131745839, null));
        c41Var.b(r31Var, 2750).j();
    }

    @Override // ly0
    public final void l0() {
        int v0;
        super.l0();
        try {
            if (this.F0 != this.h1 || (v0 = lvb.v0(lvb.d6, this.H0)) == this.F0) {
                return;
            }
            G(v0);
            this.h1 = this.F0;
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }
}
