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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class j36 extends ry0 {
    public static final /* synthetic */ int p1 = 0;
    public int h1;
    public final String i1;
    public final e j1;
    public final TLRPC.ChatInvite k1;
    public final TLRPC.Chat l1;
    public final TextView m1;
    public final RadialProgressView n1;
    public j41 o1;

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
    public j36(Context context, TLObject tLObject, String str, e eVar, k0c k0cVar) {
        super(1, k0cVar, context, false);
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
        s4a s4aVar;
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
        H(p0c.X5);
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
                imageView.setBackground(p0c.d0(p0c.u0(p0c.c6, this.H0), 1, -1));
                r1c.s(imageView, p0c.sj, k0cVar, PorterDuff.Mode.SRC_ATOP);
                imageView.setImageResource(R.drawable.ic_layer_close);
                imageView.setOnClickListener(new uf5(this, (byte) 18));
                int M = bm.M(8.0f);
                imageView.setPadding(M, M, M, M);
                frameLayout.addView(imageView, n6f.d(36, 36.0f, 8388661, 6.0f, 8.0f, 8.0f, 0.0f));
                mf0 mf0Var = new mf0(context);
                mf0Var.setRoundRadius(bm.M(45.0f));
                linearLayout.addView(mf0Var, n6f.t(90, 90, 49, 0, 27, 0, 0));
                chatInvite = this.k1;
                if (chatInvite == null) {
                    if (chatInvite.chat != null) {
                        ad0 ad0Var = new ad0(this.k1.chat);
                        TLRPC.ChatInvite chatInvite4 = this.k1;
                        TLRPC.Chat chat2 = chatInvite4.chat;
                        str5 = chat2.title;
                        i = chat2.participants_count;
                        mf0Var.a.S(chat2, ad0Var, chatInvite4);
                        mf0Var.f();
                    } else {
                        ad0 ad0Var2 = new ad0((k0c) null);
                        ad0Var2.j(0L, this.k1.title, null, null);
                        TLRPC.ChatInvite chatInvite5 = this.k1;
                        String str6 = chatInvite5.title;
                        i = chatInvite5.participants_count;
                        mf0Var.n(gu5.i(uf4.y(chatInvite5.photo.sizes, 50, false, null, false), this.k1.photo), "50_50", ad0Var2, this.k1);
                        str5 = str6;
                    }
                    TLRPC.ChatInvite chatInvite6 = this.k1;
                    str3 = chatInvite6.about;
                    z2 = chatInvite6.verified;
                    z3 = chatInvite6.fake;
                    z = chatInvite6.scam;
                    str4 = str5;
                } else if (this.l1 != null) {
                    ad0 ad0Var3 = new ad0(this.l1);
                    String str7 = this.l1.title;
                    TLRPC.ChatFull N0 = pk7.u1(this.a).N0(this.l1.id);
                    String str8 = N0 != null ? N0.about : null;
                    i = Math.max(this.l1.participants_count, N0 != null ? N0.participants_count : 0);
                    TLRPC.Chat chat3 = this.l1;
                    mf0Var.a.S(chat3, ad0Var3, chat3);
                    mf0Var.f();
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
                xxa xxaVar = new xxa(context);
                xxaVar.setTypeface(bm.o());
                xxaVar.setTextSize(20);
                int i3 = p0c.d5;
                r1c.W(xxaVar, i3, k0cVar);
                xxaVar.l(str4, false);
                xxaVar.setGravity(17);
                linearLayout.addView(xxaVar, n6f.t(-2, -2, 49, 10, 10, 10, i <= 0 ? 0 : 20));
                if (!z) {
                    s4aVar = p0c.d1;
                } else {
                    if (!z3) {
                        if (z2) {
                            xxaVar.i(new jp2(p0c.c1, p0c.g1));
                        }
                        TLRPC.ChatInvite chatInvite7 = this.k1;
                        z4 = (chatInvite7 == null && ((chatInvite7.channel && !chatInvite7.megagroup) || bf2.V(chatInvite7.chat))) || (bf2.T(this.l1) && !this.l1.megagroup);
                        isEmpty = TextUtils.isEmpty(str3);
                        TextView textView = new TextView(context);
                        textView.setTextSize(1, 13.0f);
                        int i4 = p0c.l5;
                        r1c.X(textView, i4, k0cVar);
                        textView.setSingleLine(true);
                        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                        textView.setEllipsize(truncateAt);
                        if (z4) {
                            lowerCase = wi6.M0(2131752290, null).toLowerCase();
                            i2 = 20;
                        } else {
                            i2 = 20;
                            lowerCase = wi6.M0(2131748310, null).toLowerCase();
                        }
                        textView.setText(lowerCase);
                        linearLayout.addView(textView, n6f.t(-2, -2, 49, 10, 0, 10, !isEmpty ? 0 : i2));
                        if (!isEmpty) {
                            TextView textView2 = new TextView(context);
                            textView2.setGravity(17);
                            textView2.setText(str3);
                            r1c.X(textView2, i3, k0cVar);
                            textView2.setTextSize(1, 15.0f);
                            linearLayout.addView(textView2, n6f.t(-1, -2, 48, 24, 10, 24, 20));
                        }
                        chatInvite2 = this.k1;
                        if (chatInvite2 != null || chatInvite2.request_needed) {
                            FrameLayout frameLayout2 = new FrameLayout(getContext());
                            linearLayout.addView(frameLayout2, n6f.o(-1, -2));
                            RadialProgressView radialProgressView = new RadialProgressView(getContext(), k0cVar);
                            this.n1 = radialProgressView;
                            int i5 = p0c.xi;
                            radialProgressView.setProgressColorKey(i5);
                            radialProgressView.setSize(bm.M(32.0f));
                            radialProgressView.setVisibility(4);
                            frameLayout2.addView(radialProgressView, n6f.e(48, 48, 17));
                            TextView textView3 = new TextView(getContext());
                            this.m1 = textView3;
                            int M2 = bm.M(24.0f);
                            int u0 = p0c.u0(i5, this.H0);
                            int i6 = p0c.zi;
                            int u02 = p0c.u0(i6, this.H0);
                            tx9 h0 = p0c.h0(M2, M2, M2, M2, u0, u02, u02);
                            n1c M3 = r1c.M(i5);
                            n1c M4 = r1c.M(i6);
                            textView3.setBackground(h0);
                            r1c.j(textView3, h0, M3, M4, k0cVar);
                            textView3.setEllipsize(truncateAt);
                            textView3.setGravity(17);
                            textView3.setSingleLine(true);
                            textView3.setText(wi6.M0(z4 ? 2131745764 : 2131745760, null));
                            r1c.X(textView3, p0c.Bi, k0cVar);
                            textView3.setTextSize(1, 14.0f);
                            textView3.setTypeface(bm.o());
                            textView3.setOnClickListener(new View.OnClickListener() { // from class: g36
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    final j36 j36Var = j36.this;
                                    TLRPC.Chat chat5 = j36Var.l1;
                                    final byte b = 0;
                                    bm.h3(new Runnable() { // from class: h36
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b2 = b;
                                            j36 j36Var2 = j36Var;
                                            switch (b2) {
                                                case 0:
                                                    if (!j36Var2.I) {
                                                        j36Var2.m1.setVisibility(4);
                                                        j36Var2.n1.setVisibility(0);
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    j36Var2.dismiss();
                                                    break;
                                            }
                                        }
                                    }, 400L);
                                    TLRPC.ChatInvite chatInvite8 = j36Var.k1;
                                    boolean z7 = z4;
                                    if (chatInvite8 != null || chat5 == null) {
                                        TLMethod_messages_importChatInvite tLMethod_messages_importChatInvite = new TLMethod_messages_importChatInvite();
                                        tLMethod_messages_importChatInvite.hash = j36Var.i1;
                                        ConnectionsManager.getInstance(j36Var.a).sendRequest(tLMethod_messages_importChatInvite, new wf7(j36Var, j, z7, tLMethod_messages_importChatInvite), 2);
                                    } else {
                                        final byte b2 = 1;
                                        pk7.u1(j36Var.a).k(chat5.id, znc.h(j36Var.a).f(), null, null, true, new Runnable() { // from class: h36
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b22 = b2;
                                                j36 j36Var2 = j36Var;
                                                switch (b22) {
                                                    case 0:
                                                        if (!j36Var2.I) {
                                                            j36Var2.m1.setVisibility(4);
                                                            j36Var2.n1.setVisibility(0);
                                                            break;
                                                        }
                                                        break;
                                                    default:
                                                        j36Var2.dismiss();
                                                        break;
                                                }
                                            }
                                        }, new z51((byte) 8, j36Var, z7));
                                    }
                                }
                            });
                            frameLayout2.addView(textView3, n6f.t(-1, 48, 8388611, 14, 0, 14, 0));
                            TextView textView4 = new TextView(getContext());
                            textView4.setGravity(17);
                            textView4.setTextSize(1, 14.0f);
                            textView4.setText(wi6.M0(z4 ? 2131745762 : 2131745758, null));
                            r1c.X(textView4, i4, k0cVar);
                            linearLayout.addView(textView4, n6f.t(-1, -2, 48, 24, 17, 24, 15));
                        }
                        byte b = 3;
                        if (chatInvite2.participants.isEmpty()) {
                            f = 24.0f;
                            z5 = false;
                        } else {
                            int min = Math.min(this.k1.participants.size(), 3);
                            sd0 sd0Var = new sd0(context, false);
                            sd0Var.setAvatarsTextSize(bm.M(20.0f));
                            sd0Var.setSize(bm.M(38.0f));
                            sd0Var.setCount(min);
                            sd0Var.setStepFactor(0.65f);
                            for (int i7 = 0; i7 < min; i7++) {
                                sd0Var.b(i7, znc.t0, this.k1.participants.get(i7));
                            }
                            sd0Var.a(false);
                            linearLayout.addView(sd0Var, n6f.t((int) (((min - 1) * 25.699999f) + 38.0f), 44, 17, 0, 2, 0, 4));
                            TextView textView5 = new TextView(context);
                            textView5.setTextSize(1, 13.0f);
                            r1c.X(textView5, p0c.l5, k0cVar);
                            textView5.setGravity(17);
                            if (min == 1) {
                                z5 = false;
                                format = z0(textView5, this.k1, 0).toString();
                            } else {
                                z5 = false;
                                if (min == 2) {
                                    format = wi6.a0("RequestToJoinMembersTwo", null, 2131745752, z0(textView5, this.k1, 0), z0(textView5, this.k1, 1));
                                } else {
                                    if (i == 3) {
                                        f = 24.0f;
                                        format = wi6.a0("RequestToJoinMembersThree", null, 2131745753, z0(textView5, this.k1, 0), z0(textView5, this.k1, 1), z0(textView5, this.k1, 2));
                                        z5 = false;
                                    } else {
                                        f = 24.0f;
                                        int max = Math.max(i - min, 2);
                                        z5 = false;
                                        format = String.format(wi6.J0(max, "RequestToJoinMembersAll"), z0(textView5, this.k1, 0), z0(textView5, this.k1, 1), Integer.valueOf(max));
                                    }
                                    textView5.setText(format);
                                    linearLayout.addView(textView5, n6f.t(-2, -2, 49, 10, 0, 10, 24));
                                }
                            }
                            f = 24.0f;
                            textView5.setText(format);
                            linearLayout.addView(textView5, n6f.t(-2, -2, 49, 10, 0, 10, 24));
                        }
                        TLRPC.ChatInvite chatInvite8 = this.k1;
                        if ((chatInvite8.channel && !chatInvite8.megagroup) || (bf2.T(chatInvite8.chat) && !this.k1.chat.megagroup)) {
                            z5 = true;
                        }
                        TextView textView6 = new TextView(getContext());
                        int M5 = bm.M(f);
                        int i8 = p0c.xi;
                        int u03 = p0c.u0(i8, this.H0);
                        int i9 = p0c.zi;
                        int u04 = p0c.u0(i9, this.H0);
                        tx9 h02 = p0c.h0(M5, M5, M5, M5, u03, u04, u04);
                        n1c M6 = r1c.M(i8);
                        n1c M7 = r1c.M(i9);
                        textView6.setBackground(h02);
                        r1c.j(textView6, h02, M6, M7, k0cVar);
                        bdf.b(textView6, 0.02f, 1.2f);
                        textView6.setEllipsize(TextUtils.TruncateAt.END);
                        textView6.setGravity(17);
                        textView6.setSingleLine(true);
                        textView6.setText(wi6.M0(z5 ? 2131746254 : 2131746253, null));
                        xu2.s(textView6, p0c.Bi, k0cVar, 1, 14.0f);
                        linearLayout.addView(textView6, n6f.t(-1, 48, 8388611, 14, 0, 14, 14));
                        textView6.setOnClickListener(new xz(this, j, b));
                        return;
                    }
                    s4aVar = p0c.e1;
                }
                xxaVar.i(s4aVar);
                TLRPC.ChatInvite chatInvite72 = this.k1;
                if (chatInvite72 == null) {
                }
                isEmpty = TextUtils.isEmpty(str3);
                TextView textView7 = new TextView(context);
                textView7.setTextSize(1, 13.0f);
                int i42 = p0c.l5;
                r1c.X(textView7, i42, k0cVar);
                textView7.setSingleLine(true);
                TextUtils.TruncateAt truncateAt2 = TextUtils.TruncateAt.END;
                textView7.setEllipsize(truncateAt2);
                if (z4) {
                }
                textView7.setText(lowerCase);
                linearLayout.addView(textView7, n6f.t(-2, -2, 49, 10, 0, 10, !isEmpty ? 0 : i2));
                if (!isEmpty) {
                }
                chatInvite2 = this.k1;
                if (chatInvite2 != null) {
                }
                FrameLayout frameLayout22 = new FrameLayout(getContext());
                linearLayout.addView(frameLayout22, n6f.o(-1, -2));
                RadialProgressView radialProgressView2 = new RadialProgressView(getContext(), k0cVar);
                this.n1 = radialProgressView2;
                int i52 = p0c.xi;
                radialProgressView2.setProgressColorKey(i52);
                radialProgressView2.setSize(bm.M(32.0f));
                radialProgressView2.setVisibility(4);
                frameLayout22.addView(radialProgressView2, n6f.e(48, 48, 17));
                TextView textView32 = new TextView(getContext());
                this.m1 = textView32;
                int M22 = bm.M(24.0f);
                int u05 = p0c.u0(i52, this.H0);
                int i62 = p0c.zi;
                int u022 = p0c.u0(i62, this.H0);
                tx9 h03 = p0c.h0(M22, M22, M22, M22, u05, u022, u022);
                n1c M32 = r1c.M(i52);
                n1c M42 = r1c.M(i62);
                textView32.setBackground(h03);
                r1c.j(textView32, h03, M32, M42, k0cVar);
                textView32.setEllipsize(truncateAt2);
                textView32.setGravity(17);
                textView32.setSingleLine(true);
                textView32.setText(wi6.M0(z4 ? 2131745764 : 2131745760, null));
                r1c.X(textView32, p0c.Bi, k0cVar);
                textView32.setTextSize(1, 14.0f);
                textView32.setTypeface(bm.o());
                textView32.setOnClickListener(new View.OnClickListener() { // from class: g36
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        final j36 j36Var = j36.this;
                        TLRPC.Chat chat5 = j36Var.l1;
                        final byte b2 = 0;
                        bm.h3(new Runnable() { // from class: h36
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b22 = b2;
                                j36 j36Var2 = j36Var;
                                switch (b22) {
                                    case 0:
                                        if (!j36Var2.I) {
                                            j36Var2.m1.setVisibility(4);
                                            j36Var2.n1.setVisibility(0);
                                            break;
                                        }
                                        break;
                                    default:
                                        j36Var2.dismiss();
                                        break;
                                }
                            }
                        }, 400L);
                        TLRPC.ChatInvite chatInvite82 = j36Var.k1;
                        boolean z7 = z4;
                        if (chatInvite82 != null || chat5 == null) {
                            TLMethod_messages_importChatInvite tLMethod_messages_importChatInvite = new TLMethod_messages_importChatInvite();
                            tLMethod_messages_importChatInvite.hash = j36Var.i1;
                            ConnectionsManager.getInstance(j36Var.a).sendRequest(tLMethod_messages_importChatInvite, new wf7(j36Var, j, z7, tLMethod_messages_importChatInvite), 2);
                        } else {
                            final byte b22 = 1;
                            pk7.u1(j36Var.a).k(chat5.id, znc.h(j36Var.a).f(), null, null, true, new Runnable() { // from class: h36
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b222 = b22;
                                    j36 j36Var2 = j36Var;
                                    switch (b222) {
                                        case 0:
                                            if (!j36Var2.I) {
                                                j36Var2.m1.setVisibility(4);
                                                j36Var2.n1.setVisibility(0);
                                                break;
                                            }
                                            break;
                                        default:
                                            j36Var2.dismiss();
                                            break;
                                    }
                                }
                            }, new z51((byte) 8, j36Var, z7));
                        }
                    }
                });
                frameLayout22.addView(textView32, n6f.t(-1, 48, 8388611, 14, 0, 14, 0));
                TextView textView42 = new TextView(getContext());
                textView42.setGravity(17);
                textView42.setTextSize(1, 14.0f);
                textView42.setText(wi6.M0(z4 ? 2131745762 : 2131745758, null));
                r1c.X(textView42, i42, k0cVar);
                linearLayout.addView(textView42, n6f.t(-1, -2, 48, 24, 17, 24, 15));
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
        imageView2.setBackground(p0c.d0(p0c.u0(p0c.c6, this.H0), 1, -1));
        r1c.s(imageView2, p0c.sj, k0cVar, PorterDuff.Mode.SRC_ATOP);
        imageView2.setImageResource(R.drawable.ic_layer_close);
        imageView2.setOnClickListener(new uf5(this, (byte) 18));
        int M8 = bm.M(8.0f);
        imageView2.setPadding(M8, M8, M8, M8);
        frameLayout3.addView(imageView2, n6f.d(36, 36.0f, 8388661, 6.0f, 8.0f, 8.0f, 0.0f));
        mf0 mf0Var2 = new mf0(context);
        mf0Var2.setRoundRadius(bm.M(45.0f));
        linearLayout2.addView(mf0Var2, n6f.t(90, 90, 49, 0, 27, 0, 0));
        chatInvite = this.k1;
        if (chatInvite == null) {
        }
        xxa xxaVar2 = new xxa(context);
        xxaVar2.setTypeface(bm.o());
        xxaVar2.setTextSize(20);
        int i32 = p0c.d5;
        r1c.W(xxaVar2, i32, k0cVar);
        xxaVar2.l(str4, false);
        xxaVar2.setGravity(17);
        linearLayout2.addView(xxaVar2, n6f.t(-2, -2, 49, 10, 10, 10, i <= 0 ? 0 : 20));
        if (!z) {
        }
        xxaVar2.i(s4aVar);
        TLRPC.ChatInvite chatInvite722 = this.k1;
        if (chatInvite722 == null) {
        }
        isEmpty = TextUtils.isEmpty(str3);
        TextView textView72 = new TextView(context);
        textView72.setTextSize(1, 13.0f);
        int i422 = p0c.l5;
        r1c.X(textView72, i422, k0cVar);
        textView72.setSingleLine(true);
        TextUtils.TruncateAt truncateAt22 = TextUtils.TruncateAt.END;
        textView72.setEllipsize(truncateAt22);
        if (z4) {
        }
        textView72.setText(lowerCase);
        linearLayout2.addView(textView72, n6f.t(-2, -2, 49, 10, 0, 10, !isEmpty ? 0 : i2));
        if (!isEmpty) {
        }
        chatInvite2 = this.k1;
        if (chatInvite2 != null) {
        }
        FrameLayout frameLayout222 = new FrameLayout(getContext());
        linearLayout2.addView(frameLayout222, n6f.o(-1, -2));
        RadialProgressView radialProgressView22 = new RadialProgressView(getContext(), k0cVar);
        this.n1 = radialProgressView22;
        int i522 = p0c.xi;
        radialProgressView22.setProgressColorKey(i522);
        radialProgressView22.setSize(bm.M(32.0f));
        radialProgressView22.setVisibility(4);
        frameLayout222.addView(radialProgressView22, n6f.e(48, 48, 17));
        TextView textView322 = new TextView(getContext());
        this.m1 = textView322;
        int M222 = bm.M(24.0f);
        int u052 = p0c.u0(i522, this.H0);
        int i622 = p0c.zi;
        int u0222 = p0c.u0(i622, this.H0);
        tx9 h032 = p0c.h0(M222, M222, M222, M222, u052, u0222, u0222);
        n1c M322 = r1c.M(i522);
        n1c M422 = r1c.M(i622);
        textView322.setBackground(h032);
        r1c.j(textView322, h032, M322, M422, k0cVar);
        textView322.setEllipsize(truncateAt22);
        textView322.setGravity(17);
        textView322.setSingleLine(true);
        textView322.setText(wi6.M0(z4 ? 2131745764 : 2131745760, null));
        r1c.X(textView322, p0c.Bi, k0cVar);
        textView322.setTextSize(1, 14.0f);
        textView322.setTypeface(bm.o());
        textView322.setOnClickListener(new View.OnClickListener() { // from class: g36
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                final j36 j36Var = j36.this;
                TLRPC.Chat chat52 = j36Var.l1;
                final byte b2 = 0;
                bm.h3(new Runnable() { // from class: h36
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b222 = b2;
                        j36 j36Var2 = j36Var;
                        switch (b222) {
                            case 0:
                                if (!j36Var2.I) {
                                    j36Var2.m1.setVisibility(4);
                                    j36Var2.n1.setVisibility(0);
                                    break;
                                }
                                break;
                            default:
                                j36Var2.dismiss();
                                break;
                        }
                    }
                }, 400L);
                TLRPC.ChatInvite chatInvite82 = j36Var.k1;
                boolean z7 = z4;
                if (chatInvite82 != null || chat52 == null) {
                    TLMethod_messages_importChatInvite tLMethod_messages_importChatInvite = new TLMethod_messages_importChatInvite();
                    tLMethod_messages_importChatInvite.hash = j36Var.i1;
                    ConnectionsManager.getInstance(j36Var.a).sendRequest(tLMethod_messages_importChatInvite, new wf7(j36Var, j, z7, tLMethod_messages_importChatInvite), 2);
                } else {
                    final byte b22 = 1;
                    pk7.u1(j36Var.a).k(chat52.id, znc.h(j36Var.a).f(), null, null, true, new Runnable() { // from class: h36
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b222 = b22;
                            j36 j36Var2 = j36Var;
                            switch (b222) {
                                case 0:
                                    if (!j36Var2.I) {
                                        j36Var2.m1.setVisibility(4);
                                        j36Var2.n1.setVisibility(0);
                                        break;
                                    }
                                    break;
                                default:
                                    j36Var2.dismiss();
                                    break;
                            }
                        }
                    }, new z51((byte) 8, j36Var, z7));
                }
            }
        });
        frameLayout222.addView(textView322, n6f.t(-1, 48, 8388611, 14, 0, 14, 0));
        TextView textView422 = new TextView(getContext());
        textView422.setGravity(17);
        textView422.setTextSize(1, 14.0f);
        textView422.setText(wi6.M0(z4 ? 2131745762 : 2131745758, null));
        r1c.X(textView422, i422, k0cVar);
        linearLayout2.addView(textView422, n6f.t(-1, -2, 48, 24, 17, 24, 15));
    }

    public static void A0(Context context, e eVar, j41 j41Var, boolean z) {
        if (context == null) {
            if (eVar != null) {
                eVar.getContext();
                return;
            }
            return;
        }
        if (j41Var == null) {
            j41Var = j41.b0(eVar);
        }
        y31 y31Var = new y31(context, eVar.getResourceProvider());
        y31Var.a.f(R.raw.timer_3, 28, 28, null);
        y31Var.b.setText(wi6.M0(2131745751, null));
        y31Var.c.setText(z ? wi6.M0(2131745761, null) : wi6.M0(2131745757, null));
        j41Var.b(y31Var, 2750).j();
    }

    public static CharSequence z0(TextView textView, TLRPC.ChatInvite chatInvite, int i) {
        String str = chatInvite.participants.get(i).first_name;
        if (str == null) {
            str = "";
        }
        return TextUtils.ellipsize(str.trim(), textView.getPaint(), bm.M(120.0f), TextUtils.TruncateAt.END);
    }

    @Override // ry0
    public final void l0() {
        int u0;
        super.l0();
        try {
            if (this.F0 != this.h1 || (u0 = p0c.u0(p0c.X5, this.H0)) == this.F0) {
                return;
            }
            G(u0);
            this.h1 = this.F0;
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }
}
