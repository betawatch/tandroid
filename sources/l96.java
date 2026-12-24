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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class l96 extends i01 {
    public static final /* synthetic */ int s1 = 0;
    public int k1;
    public final String l1;
    public final e m1;
    public final TLRPC.ChatInvite n1;
    public final TLRPC.Chat o1;
    public final TextView p1;
    public final RadialProgressView q1;
    public d61 r1;

    /* JADX WARN: Removed duplicated region for block: B:100:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x020d  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x022f  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0249  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x027a  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x04c4  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0515  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x051a  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x04c9  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0232  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x021c  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01ca  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x00d5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public l96(Context context, TLObject tLObject, String str, e eVar, h8c h8cVar) {
        super(1, h8cVar, context, false);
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
        cca ccaVar;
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
        H(l8c.X5);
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
                imageView.setBackground(l8c.d0(l8c.u0(l8c.c6, this.K0), 1, -1));
                n9c.s(imageView, l8c.sj, h8cVar, PorterDuff.Mode.SRC_ATOP);
                imageView.setImageResource(R.drawable.ic_layer_close);
                imageView.setOnClickListener(new e95(this, (byte) 19));
                int M = cn.M(8.0f);
                imageView.setPadding(M, M, M, M);
                frameLayout.addView(imageView, mgf.d(36, 36.0f, 8388661, 6.0f, 8.0f, 8.0f, 0.0f));
                yg0 yg0Var = new yg0(context);
                yg0Var.setRoundRadius(cn.M(45.0f));
                linearLayout.addView(yg0Var, mgf.t(90, 90, 49, 0, 27, 0, 0));
                chatInvite = this.n1;
                if (chatInvite == null) {
                    if (chatInvite.chat != null) {
                        le0 le0Var = new le0(this.n1.chat);
                        TLRPC.ChatInvite chatInvite4 = this.n1;
                        TLRPC.Chat chat2 = chatInvite4.chat;
                        str5 = chat2.title;
                        i = chat2.participants_count;
                        yg0Var.a.T(chat2, le0Var, chatInvite4);
                        yg0Var.f();
                    } else {
                        le0 le0Var2 = new le0((h8c) null);
                        le0Var2.j(0L, this.n1.title, null, null);
                        TLRPC.ChatInvite chatInvite5 = this.n1;
                        String str6 = chatInvite5.title;
                        i = chatInvite5.participants_count;
                        yg0Var.m(xz5.i(ok4.y(chatInvite5.photo.sizes, 50, false, null, false), this.n1.photo), "50_50", le0Var2, this.n1);
                        str5 = str6;
                    }
                    TLRPC.ChatInvite chatInvite6 = this.n1;
                    str3 = chatInvite6.about;
                    z2 = chatInvite6.verified;
                    z3 = chatInvite6.fake;
                    z = chatInvite6.scam;
                    str4 = str5;
                } else if (this.o1 != null) {
                    le0 le0Var3 = new le0(this.o1);
                    String str7 = this.o1.title;
                    TLRPC.ChatFull O0 = pq7.v1(this.a).O0(this.o1.id);
                    String str8 = O0 != null ? O0.about : null;
                    i = Math.max(this.o1.participants_count, O0 != null ? O0.participants_count : 0);
                    TLRPC.Chat chat3 = this.o1;
                    yg0Var.a.T(chat3, le0Var3, chat3);
                    yg0Var.f();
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
                p5b p5bVar = new p5b(context);
                p5bVar.setTypeface(cn.o());
                p5bVar.setTextSize(20);
                int i3 = l8c.d5;
                n9c.W(p5bVar, i3, h8cVar);
                p5bVar.l(str4, false);
                p5bVar.setGravity(17);
                linearLayout.addView(p5bVar, mgf.t(-2, -2, 49, 10, 10, 10, i <= 0 ? 0 : 20));
                if (!z) {
                    ccaVar = l8c.d1;
                } else {
                    if (!z3) {
                        if (z2) {
                            p5bVar.i(new sr2(l8c.c1, l8c.g1));
                        }
                        TLRPC.ChatInvite chatInvite7 = this.n1;
                        z4 = (chatInvite7 == null && ((chatInvite7.channel && !chatInvite7.megagroup) || hh2.V(chatInvite7.chat))) || (hh2.T(this.o1) && !this.o1.megagroup);
                        isEmpty = TextUtils.isEmpty(str3);
                        TextView k = dg9.k(context, 1, 13.0f);
                        int i4 = l8c.l5;
                        n9c.X(k, i4, h8cVar);
                        k.setSingleLine(true);
                        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                        k.setEllipsize(truncateAt);
                        if (z4) {
                            lowerCase = xo6.M0(2131752258, null).toLowerCase();
                            i2 = 20;
                        } else {
                            i2 = 20;
                            lowerCase = xo6.M0(2131748277, null).toLowerCase();
                        }
                        k.setText(lowerCase);
                        linearLayout.addView(k, mgf.t(-2, -2, 49, 10, 0, 10, !isEmpty ? 0 : i2));
                        if (!isEmpty) {
                            TextView textView = new TextView(context);
                            textView.setGravity(17);
                            textView.setText(str3);
                            n9c.X(textView, i3, h8cVar);
                            textView.setTextSize(1, 15.0f);
                            linearLayout.addView(textView, mgf.t(-1, -2, 48, 24, 10, 24, 20));
                        }
                        chatInvite2 = this.n1;
                        if (chatInvite2 != null || chatInvite2.request_needed) {
                            FrameLayout frameLayout2 = new FrameLayout(getContext());
                            linearLayout.addView(frameLayout2, mgf.o(-1, -2));
                            RadialProgressView radialProgressView = new RadialProgressView(getContext(), h8cVar);
                            this.q1 = radialProgressView;
                            int i5 = l8c.xi;
                            radialProgressView.setProgressColorKey(i5);
                            radialProgressView.setSize(cn.M(32.0f));
                            radialProgressView.setVisibility(4);
                            frameLayout2.addView(radialProgressView, mgf.e(48, 48, 17));
                            TextView textView2 = new TextView(getContext());
                            this.p1 = textView2;
                            int M2 = cn.M(24.0f);
                            int u0 = l8c.u0(i5, this.K0);
                            int i6 = l8c.zi;
                            int u02 = l8c.u0(i6, this.K0);
                            l4a h0 = l8c.h0(M2, M2, M2, M2, u0, u02, u02);
                            j9c M3 = n9c.M(i5);
                            j9c M4 = n9c.M(i6);
                            textView2.setBackground(h0);
                            n9c.j(textView2, h0, M3, M4, h8cVar);
                            textView2.setEllipsize(truncateAt);
                            textView2.setGravity(17);
                            textView2.setSingleLine(true);
                            textView2.setText(xo6.M0(z4 ? 2131745733 : 2131745729, null));
                            n9c.X(textView2, l8c.Bi, h8cVar);
                            textView2.setTextSize(1, 14.0f);
                            textView2.setTypeface(cn.o());
                            textView2.setOnClickListener(new View.OnClickListener() { // from class: i96
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    final l96 l96Var = l96.this;
                                    TLRPC.Chat chat5 = l96Var.o1;
                                    final byte b = 0;
                                    cn.h3(new Runnable() { // from class: j96
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b2 = b;
                                            l96 l96Var2 = l96Var;
                                            switch (b2) {
                                                case 0:
                                                    if (!l96Var2.L) {
                                                        l96Var2.p1.setVisibility(4);
                                                        l96Var2.q1.setVisibility(0);
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    l96Var2.dismiss();
                                                    break;
                                            }
                                        }
                                    }, 400L);
                                    TLRPC.ChatInvite chatInvite8 = l96Var.n1;
                                    boolean z7 = z4;
                                    if (chatInvite8 != null || chat5 == null) {
                                        TLMethod_messages_importChatInvite tLMethod_messages_importChatInvite = new TLMethod_messages_importChatInvite();
                                        tLMethod_messages_importChatInvite.hash = l96Var.l1;
                                        ConnectionsManager.getInstance(l96Var.a).sendRequest(tLMethod_messages_importChatInvite, new wl7(l96Var, j, z7, tLMethod_messages_importChatInvite), 2);
                                    } else {
                                        final byte b2 = 1;
                                        pq7.v1(l96Var.a).k(chat5.id, hwc.h(l96Var.a).f(), null, null, true, new Runnable() { // from class: j96
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b22 = b2;
                                                l96 l96Var2 = l96Var;
                                                switch (b22) {
                                                    case 0:
                                                        if (!l96Var2.L) {
                                                            l96Var2.p1.setVisibility(4);
                                                            l96Var2.q1.setVisibility(0);
                                                            break;
                                                        }
                                                        break;
                                                    default:
                                                        l96Var2.dismiss();
                                                        break;
                                                }
                                            }
                                        }, new t71((byte) 8, l96Var, z7));
                                    }
                                }
                            });
                            frameLayout2.addView(textView2, mgf.t(-1, 48, 8388611, 14, 0, 14, 0));
                            TextView textView3 = new TextView(getContext());
                            textView3.setGravity(17);
                            textView3.setTextSize(1, 14.0f);
                            textView3.setText(xo6.M0(z4 ? 2131745731 : 2131745727, null));
                            n9c.X(textView3, i4, h8cVar);
                            linearLayout.addView(textView3, mgf.t(-1, -2, 48, 24, 17, 24, 15));
                        }
                        byte b = 3;
                        if (chatInvite2.participants.isEmpty()) {
                            f = 24.0f;
                            z5 = false;
                        } else {
                            int min = Math.min(this.n1.participants.size(), 3);
                            df0 df0Var = new df0(context, false);
                            df0Var.setAvatarsTextSize(cn.M(20.0f));
                            df0Var.setSize(cn.M(38.0f));
                            df0Var.setCount(min);
                            df0Var.setStepFactor(0.65f);
                            for (int i7 = 0; i7 < min; i7++) {
                                df0Var.b(i7, hwc.w0, this.n1.participants.get(i7));
                            }
                            df0Var.a(false);
                            linearLayout.addView(df0Var, mgf.t((int) (((min - 1) * 25.699999f) + 38.0f), 44, 17, 0, 2, 0, 4));
                            TextView textView4 = new TextView(context);
                            textView4.setTextSize(1, 13.0f);
                            n9c.X(textView4, l8c.l5, h8cVar);
                            textView4.setGravity(17);
                            if (min == 1) {
                                z5 = false;
                                format = z0(textView4, this.n1, 0).toString();
                            } else {
                                z5 = false;
                                if (min == 2) {
                                    format = xo6.a0("RequestToJoinMembersTwo", null, 2131745721, z0(textView4, this.n1, 0), z0(textView4, this.n1, 1));
                                } else {
                                    if (i == 3) {
                                        f = 24.0f;
                                        format = xo6.a0("RequestToJoinMembersThree", null, 2131745722, z0(textView4, this.n1, 0), z0(textView4, this.n1, 1), z0(textView4, this.n1, 2));
                                        z5 = false;
                                    } else {
                                        f = 24.0f;
                                        int max = Math.max(i - min, 2);
                                        z5 = false;
                                        format = String.format(xo6.J0(max, "RequestToJoinMembersAll"), z0(textView4, this.n1, 0), z0(textView4, this.n1, 1), Integer.valueOf(max));
                                    }
                                    textView4.setText(format);
                                    linearLayout.addView(textView4, mgf.t(-2, -2, 49, 10, 0, 10, 24));
                                }
                            }
                            f = 24.0f;
                            textView4.setText(format);
                            linearLayout.addView(textView4, mgf.t(-2, -2, 49, 10, 0, 10, 24));
                        }
                        TLRPC.ChatInvite chatInvite8 = this.n1;
                        if ((chatInvite8.channel && !chatInvite8.megagroup) || (hh2.T(chatInvite8.chat) && !this.n1.chat.megagroup)) {
                            z5 = true;
                        }
                        TextView textView5 = new TextView(getContext());
                        int M5 = cn.M(f);
                        int i8 = l8c.xi;
                        int u03 = l8c.u0(i8, this.K0);
                        int i9 = l8c.zi;
                        int u04 = l8c.u0(i9, this.K0);
                        l4a h02 = l8c.h0(M5, M5, M5, M5, u03, u04, u04);
                        j9c M6 = n9c.M(i8);
                        j9c M7 = n9c.M(i9);
                        textView5.setBackground(h02);
                        n9c.j(textView5, h02, M6, M7, h8cVar);
                        anf.b(textView5, 0.02f, 1.2f);
                        textView5.setEllipsize(TextUtils.TruncateAt.END);
                        textView5.setGravity(17);
                        textView5.setSingleLine(true);
                        textView5.setText(xo6.M0(z5 ? 2131746223 : 2131746222, null));
                        rl4.w(textView5, l8c.Bi, h8cVar, 1, 14.0f);
                        linearLayout.addView(textView5, mgf.t(-1, 48, 8388611, 14, 0, 14, 14));
                        textView5.setOnClickListener(new c10(this, j, b));
                        return;
                    }
                    ccaVar = l8c.e1;
                }
                p5bVar.i(ccaVar);
                TLRPC.ChatInvite chatInvite72 = this.n1;
                if (chatInvite72 == null) {
                }
                isEmpty = TextUtils.isEmpty(str3);
                TextView k2 = dg9.k(context, 1, 13.0f);
                int i42 = l8c.l5;
                n9c.X(k2, i42, h8cVar);
                k2.setSingleLine(true);
                TextUtils.TruncateAt truncateAt2 = TextUtils.TruncateAt.END;
                k2.setEllipsize(truncateAt2);
                if (z4) {
                }
                k2.setText(lowerCase);
                linearLayout.addView(k2, mgf.t(-2, -2, 49, 10, 0, 10, !isEmpty ? 0 : i2));
                if (!isEmpty) {
                }
                chatInvite2 = this.n1;
                if (chatInvite2 != null) {
                }
                FrameLayout frameLayout22 = new FrameLayout(getContext());
                linearLayout.addView(frameLayout22, mgf.o(-1, -2));
                RadialProgressView radialProgressView2 = new RadialProgressView(getContext(), h8cVar);
                this.q1 = radialProgressView2;
                int i52 = l8c.xi;
                radialProgressView2.setProgressColorKey(i52);
                radialProgressView2.setSize(cn.M(32.0f));
                radialProgressView2.setVisibility(4);
                frameLayout22.addView(radialProgressView2, mgf.e(48, 48, 17));
                TextView textView22 = new TextView(getContext());
                this.p1 = textView22;
                int M22 = cn.M(24.0f);
                int u05 = l8c.u0(i52, this.K0);
                int i62 = l8c.zi;
                int u022 = l8c.u0(i62, this.K0);
                l4a h03 = l8c.h0(M22, M22, M22, M22, u05, u022, u022);
                j9c M32 = n9c.M(i52);
                j9c M42 = n9c.M(i62);
                textView22.setBackground(h03);
                n9c.j(textView22, h03, M32, M42, h8cVar);
                textView22.setEllipsize(truncateAt2);
                textView22.setGravity(17);
                textView22.setSingleLine(true);
                textView22.setText(xo6.M0(z4 ? 2131745733 : 2131745729, null));
                n9c.X(textView22, l8c.Bi, h8cVar);
                textView22.setTextSize(1, 14.0f);
                textView22.setTypeface(cn.o());
                textView22.setOnClickListener(new View.OnClickListener() { // from class: i96
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        final l96 l96Var = l96.this;
                        TLRPC.Chat chat5 = l96Var.o1;
                        final byte b2 = 0;
                        cn.h3(new Runnable() { // from class: j96
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b22 = b2;
                                l96 l96Var2 = l96Var;
                                switch (b22) {
                                    case 0:
                                        if (!l96Var2.L) {
                                            l96Var2.p1.setVisibility(4);
                                            l96Var2.q1.setVisibility(0);
                                            break;
                                        }
                                        break;
                                    default:
                                        l96Var2.dismiss();
                                        break;
                                }
                            }
                        }, 400L);
                        TLRPC.ChatInvite chatInvite82 = l96Var.n1;
                        boolean z7 = z4;
                        if (chatInvite82 != null || chat5 == null) {
                            TLMethod_messages_importChatInvite tLMethod_messages_importChatInvite = new TLMethod_messages_importChatInvite();
                            tLMethod_messages_importChatInvite.hash = l96Var.l1;
                            ConnectionsManager.getInstance(l96Var.a).sendRequest(tLMethod_messages_importChatInvite, new wl7(l96Var, j, z7, tLMethod_messages_importChatInvite), 2);
                        } else {
                            final byte b22 = 1;
                            pq7.v1(l96Var.a).k(chat5.id, hwc.h(l96Var.a).f(), null, null, true, new Runnable() { // from class: j96
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b222 = b22;
                                    l96 l96Var2 = l96Var;
                                    switch (b222) {
                                        case 0:
                                            if (!l96Var2.L) {
                                                l96Var2.p1.setVisibility(4);
                                                l96Var2.q1.setVisibility(0);
                                                break;
                                            }
                                            break;
                                        default:
                                            l96Var2.dismiss();
                                            break;
                                    }
                                }
                            }, new t71((byte) 8, l96Var, z7));
                        }
                    }
                });
                frameLayout22.addView(textView22, mgf.t(-1, 48, 8388611, 14, 0, 14, 0));
                TextView textView32 = new TextView(getContext());
                textView32.setGravity(17);
                textView32.setTextSize(1, 14.0f);
                textView32.setText(xo6.M0(z4 ? 2131745731 : 2131745727, null));
                n9c.X(textView32, i42, h8cVar);
                linearLayout.addView(textView32, mgf.t(-1, -2, 48, 24, 17, 24, 15));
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
        imageView2.setBackground(l8c.d0(l8c.u0(l8c.c6, this.K0), 1, -1));
        n9c.s(imageView2, l8c.sj, h8cVar, PorterDuff.Mode.SRC_ATOP);
        imageView2.setImageResource(R.drawable.ic_layer_close);
        imageView2.setOnClickListener(new e95(this, (byte) 19));
        int M8 = cn.M(8.0f);
        imageView2.setPadding(M8, M8, M8, M8);
        frameLayout3.addView(imageView2, mgf.d(36, 36.0f, 8388661, 6.0f, 8.0f, 8.0f, 0.0f));
        yg0 yg0Var2 = new yg0(context);
        yg0Var2.setRoundRadius(cn.M(45.0f));
        linearLayout2.addView(yg0Var2, mgf.t(90, 90, 49, 0, 27, 0, 0));
        chatInvite = this.n1;
        if (chatInvite == null) {
        }
        p5b p5bVar2 = new p5b(context);
        p5bVar2.setTypeface(cn.o());
        p5bVar2.setTextSize(20);
        int i32 = l8c.d5;
        n9c.W(p5bVar2, i32, h8cVar);
        p5bVar2.l(str4, false);
        p5bVar2.setGravity(17);
        linearLayout2.addView(p5bVar2, mgf.t(-2, -2, 49, 10, 10, 10, i <= 0 ? 0 : 20));
        if (!z) {
        }
        p5bVar2.i(ccaVar);
        TLRPC.ChatInvite chatInvite722 = this.n1;
        if (chatInvite722 == null) {
        }
        isEmpty = TextUtils.isEmpty(str3);
        TextView k22 = dg9.k(context, 1, 13.0f);
        int i422 = l8c.l5;
        n9c.X(k22, i422, h8cVar);
        k22.setSingleLine(true);
        TextUtils.TruncateAt truncateAt22 = TextUtils.TruncateAt.END;
        k22.setEllipsize(truncateAt22);
        if (z4) {
        }
        k22.setText(lowerCase);
        linearLayout2.addView(k22, mgf.t(-2, -2, 49, 10, 0, 10, !isEmpty ? 0 : i2));
        if (!isEmpty) {
        }
        chatInvite2 = this.n1;
        if (chatInvite2 != null) {
        }
        FrameLayout frameLayout222 = new FrameLayout(getContext());
        linearLayout2.addView(frameLayout222, mgf.o(-1, -2));
        RadialProgressView radialProgressView22 = new RadialProgressView(getContext(), h8cVar);
        this.q1 = radialProgressView22;
        int i522 = l8c.xi;
        radialProgressView22.setProgressColorKey(i522);
        radialProgressView22.setSize(cn.M(32.0f));
        radialProgressView22.setVisibility(4);
        frameLayout222.addView(radialProgressView22, mgf.e(48, 48, 17));
        TextView textView222 = new TextView(getContext());
        this.p1 = textView222;
        int M222 = cn.M(24.0f);
        int u052 = l8c.u0(i522, this.K0);
        int i622 = l8c.zi;
        int u0222 = l8c.u0(i622, this.K0);
        l4a h032 = l8c.h0(M222, M222, M222, M222, u052, u0222, u0222);
        j9c M322 = n9c.M(i522);
        j9c M422 = n9c.M(i622);
        textView222.setBackground(h032);
        n9c.j(textView222, h032, M322, M422, h8cVar);
        textView222.setEllipsize(truncateAt22);
        textView222.setGravity(17);
        textView222.setSingleLine(true);
        textView222.setText(xo6.M0(z4 ? 2131745733 : 2131745729, null));
        n9c.X(textView222, l8c.Bi, h8cVar);
        textView222.setTextSize(1, 14.0f);
        textView222.setTypeface(cn.o());
        textView222.setOnClickListener(new View.OnClickListener() { // from class: i96
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                final l96 l96Var = l96.this;
                TLRPC.Chat chat52 = l96Var.o1;
                final byte b2 = 0;
                cn.h3(new Runnable() { // from class: j96
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b222 = b2;
                        l96 l96Var2 = l96Var;
                        switch (b222) {
                            case 0:
                                if (!l96Var2.L) {
                                    l96Var2.p1.setVisibility(4);
                                    l96Var2.q1.setVisibility(0);
                                    break;
                                }
                                break;
                            default:
                                l96Var2.dismiss();
                                break;
                        }
                    }
                }, 400L);
                TLRPC.ChatInvite chatInvite82 = l96Var.n1;
                boolean z7 = z4;
                if (chatInvite82 != null || chat52 == null) {
                    TLMethod_messages_importChatInvite tLMethod_messages_importChatInvite = new TLMethod_messages_importChatInvite();
                    tLMethod_messages_importChatInvite.hash = l96Var.l1;
                    ConnectionsManager.getInstance(l96Var.a).sendRequest(tLMethod_messages_importChatInvite, new wl7(l96Var, j, z7, tLMethod_messages_importChatInvite), 2);
                } else {
                    final byte b22 = 1;
                    pq7.v1(l96Var.a).k(chat52.id, hwc.h(l96Var.a).f(), null, null, true, new Runnable() { // from class: j96
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b222 = b22;
                            l96 l96Var2 = l96Var;
                            switch (b222) {
                                case 0:
                                    if (!l96Var2.L) {
                                        l96Var2.p1.setVisibility(4);
                                        l96Var2.q1.setVisibility(0);
                                        break;
                                    }
                                    break;
                                default:
                                    l96Var2.dismiss();
                                    break;
                            }
                        }
                    }, new t71((byte) 8, l96Var, z7));
                }
            }
        });
        frameLayout222.addView(textView222, mgf.t(-1, 48, 8388611, 14, 0, 14, 0));
        TextView textView322 = new TextView(getContext());
        textView322.setGravity(17);
        textView322.setTextSize(1, 14.0f);
        textView322.setText(xo6.M0(z4 ? 2131745731 : 2131745727, null));
        n9c.X(textView322, i422, h8cVar);
        linearLayout2.addView(textView322, mgf.t(-1, -2, 48, 24, 17, 24, 15));
    }

    public static void A0(Context context, e eVar, d61 d61Var, boolean z) {
        if (context == null) {
            if (eVar != null) {
                eVar.getContext();
                return;
            }
            return;
        }
        if (d61Var == null) {
            d61Var = d61.b0(eVar);
        }
        t51 t51Var = new t51(context, eVar.getResourceProvider());
        t51Var.a.f(R.raw.timer_3, 28, 28, null);
        t51Var.b.setText(xo6.M0(2131745720, null));
        t51Var.c.setText(z ? xo6.M0(2131745730, null) : xo6.M0(2131745726, null));
        d61Var.b(t51Var, 2750).j();
    }

    public static CharSequence z0(TextView textView, TLRPC.ChatInvite chatInvite, int i) {
        String str = chatInvite.participants.get(i).first_name;
        if (str == null) {
            str = "";
        }
        return TextUtils.ellipsize(str.trim(), textView.getPaint(), cn.M(120.0f), TextUtils.TruncateAt.END);
    }

    @Override // i01
    public final void l0() {
        int u0;
        super.l0();
        try {
            if (this.I0 != this.k1 || (u0 = l8c.u0(l8c.X5, this.K0)) == this.I0) {
                return;
            }
            F(u0);
            this.k1 = this.I0;
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }
}
