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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class b96 extends d01 {
    public static final /* synthetic */ int s1 = 0;
    public int k1;
    public final String l1;
    public final e m1;
    public final TLRPC.ChatInvite n1;
    public final TLRPC.Chat o1;
    public final TextView p1;
    public final RadialProgressView q1;
    public w51 r1;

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
    public b96(Context context, TLObject tLObject, String str, e eVar, bqd bqdVar) {
        super(1, bqdVar, context, false);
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
        vaa vaaVar;
        final boolean z4;
        boolean isEmpty;
        TLRPC.ChatInvite chatInvite2;
        boolean z5;
        String format;
        this.x0 = false;
        this.w0 = false;
        G(fqd.X5);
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
                imageView.setBackground(fqd.d0(fqd.u0(fqd.c6, this.K0), 1, -1));
                hrd.s(imageView, fqd.sj, bqdVar, PorterDuff.Mode.SRC_ATOP);
                imageView.setImageResource(R.drawable.ic_layer_close);
                imageView.setOnClickListener(new s75(this, (byte) 20));
                int M = an.M(8.0f);
                imageView.setPadding(M, M, M, M);
                frameLayout.addView(imageView, hyg.d(36, 36.0f, 8388661, 6.0f, 8.0f, 8.0f, 0.0f));
                vg0 vg0Var = new vg0(context);
                vg0Var.setRoundRadius(an.M(45.0f));
                linearLayout.addView(vg0Var, hyg.t(90, 90, 49, 0, 27, 0, 0));
                chatInvite = this.n1;
                if (chatInvite == null) {
                    if (chatInvite.chat != null) {
                        je0 je0Var = new je0(this.n1.chat);
                        TLRPC.ChatInvite chatInvite4 = this.n1;
                        TLRPC.Chat chat2 = chatInvite4.chat;
                        String str5 = chat2.title;
                        i2 = chat2.participants_count;
                        vg0Var.a.T(chat2, je0Var, chatInvite4);
                        vg0Var.f();
                        str4 = str5;
                        i = 20;
                    } else {
                        je0 je0Var2 = new je0((bqd) null);
                        i = 20;
                        je0Var2.j(0L, this.n1.title, null, null);
                        TLRPC.ChatInvite chatInvite5 = this.n1;
                        String str6 = chatInvite5.title;
                        i2 = chatInvite5.participants_count;
                        vg0Var.m(mz5.i(gk4.y(chatInvite5.photo.sizes, 50, false, null, false), this.n1.photo), "50_50", je0Var2, this.n1);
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
                        je0 je0Var3 = new je0(this.o1);
                        str4 = this.o1.title;
                        TLRPC.ChatFull P0 = wp7.w1(this.a).P0(this.o1.id);
                        String str7 = P0 != null ? P0.about : null;
                        i2 = Math.max(this.o1.participants_count, P0 != null ? P0.participants_count : 0);
                        TLRPC.Chat chat3 = this.o1;
                        vg0Var.a.T(chat3, je0Var3, chat3);
                        vg0Var.f();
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
                j4b j4bVar = new j4b(context);
                j4bVar.setTypeface(an.o());
                j4bVar.setTextSize(i);
                int i3 = fqd.d5;
                hrd.W(j4bVar, i3, bqdVar);
                j4bVar.l(str4, false);
                j4bVar.setGravity(17);
                linearLayout.addView(j4bVar, hyg.t(-2, -2, 49, 10, 10, 10, i2 <= 0 ? 0 : i));
                if (!z) {
                    vaaVar = fqd.d1;
                } else {
                    if (!z3) {
                        if (z2) {
                            j4bVar.i(new jr2(fqd.c1, fqd.g1));
                        }
                        TLRPC.ChatInvite chatInvite7 = this.n1;
                        z4 = (chatInvite7 == null && ((chatInvite7.channel && !chatInvite7.megagroup) || xg2.V(chatInvite7.chat))) || (xg2.T(this.o1) && !this.o1.megagroup);
                        isEmpty = TextUtils.isEmpty(str3);
                        TextView k = dd9.k(context, 1, 13.0f);
                        int i4 = fqd.l5;
                        hrd.X(k, i4, bqdVar);
                        k.setSingleLine(true);
                        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                        k.setEllipsize(truncateAt);
                        k.setText(z4 ? oo6.M0(2131752258, null).toLowerCase() : oo6.M0(2131748280, null).toLowerCase());
                        linearLayout.addView(k, hyg.t(-2, -2, 49, 10, 0, 10, !isEmpty ? 0 : 20));
                        if (!isEmpty) {
                            TextView textView = new TextView(context);
                            textView.setGravity(17);
                            textView.setText(str3);
                            hrd.X(textView, i3, bqdVar);
                            textView.setTextSize(1, 15.0f);
                            linearLayout.addView(textView, hyg.t(-1, -2, 48, 24, 10, 24, 20));
                        }
                        chatInvite2 = this.n1;
                        if (chatInvite2 != null || chatInvite2.request_needed) {
                            FrameLayout frameLayout2 = new FrameLayout(getContext());
                            linearLayout.addView(frameLayout2, hyg.o(-1, -2));
                            RadialProgressView radialProgressView = new RadialProgressView(getContext(), bqdVar);
                            this.q1 = radialProgressView;
                            int i5 = fqd.xi;
                            radialProgressView.setProgressColorKey(i5);
                            radialProgressView.setSize(an.M(32.0f));
                            radialProgressView.setVisibility(4);
                            frameLayout2.addView(radialProgressView, hyg.e(48, 48, 17));
                            TextView textView2 = new TextView(getContext());
                            this.p1 = textView2;
                            int M2 = an.M(24.0f);
                            int u0 = fqd.u0(i5, this.K0);
                            int i6 = fqd.zi;
                            int u02 = fqd.u0(i6, this.K0);
                            f3a h0 = fqd.h0(M2, M2, M2, M2, u0, u02, u02);
                            drd M3 = hrd.M(i5);
                            drd M4 = hrd.M(i6);
                            textView2.setBackground(h0);
                            hrd.j(textView2, h0, M3, M4, bqdVar);
                            textView2.setEllipsize(truncateAt);
                            textView2.setGravity(17);
                            textView2.setSingleLine(true);
                            textView2.setText(oo6.M0(z4 ? 2131745736 : 2131745732, null));
                            hrd.X(textView2, fqd.Bi, bqdVar);
                            textView2.setTextSize(1, 14.0f);
                            textView2.setTypeface(an.o());
                            textView2.setOnClickListener(new View.OnClickListener() { // from class: y86
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    final b96 b96Var = b96.this;
                                    TLRPC.Chat chat5 = b96Var.o1;
                                    final byte b = 0;
                                    an.i3(new Runnable() { // from class: z86
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b2 = b;
                                            b96 b96Var2 = b96Var;
                                            switch (b2) {
                                                case 0:
                                                    if (!b96Var2.L) {
                                                        b96Var2.p1.setVisibility(4);
                                                        b96Var2.q1.setVisibility(0);
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    b96Var2.dismiss();
                                                    break;
                                            }
                                        }
                                    }, 400L);
                                    TLRPC.ChatInvite chatInvite8 = b96Var.n1;
                                    boolean z7 = z4;
                                    if (chatInvite8 != null || chat5 == null) {
                                        n7d n7dVar = new n7d();
                                        n7dVar.hash = b96Var.l1;
                                        ConnectionsManager.getInstance(b96Var.a).sendRequest(n7dVar, new xk7(b96Var, j, z7, n7dVar), 2);
                                    } else {
                                        final byte b2 = 1;
                                        wp7.w1(b96Var.a).k(chat5.id, aee.h(b96Var.a).f(), null, null, true, new Runnable() { // from class: z86
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b22 = b2;
                                                b96 b96Var2 = b96Var;
                                                switch (b22) {
                                                    case 0:
                                                        if (!b96Var2.L) {
                                                            b96Var2.p1.setVisibility(4);
                                                            b96Var2.q1.setVisibility(0);
                                                            break;
                                                        }
                                                        break;
                                                    default:
                                                        b96Var2.dismiss();
                                                        break;
                                                }
                                            }
                                        }, new m71((byte) 8, b96Var, z7));
                                    }
                                }
                            });
                            frameLayout2.addView(textView2, hyg.t(-1, 48, 8388611, 14, 0, 14, 0));
                            TextView textView3 = new TextView(getContext());
                            textView3.setGravity(17);
                            textView3.setTextSize(1, 14.0f);
                            textView3.setText(oo6.M0(z4 ? 2131745734 : 2131745730, null));
                            hrd.X(textView3, i4, bqdVar);
                            linearLayout.addView(textView3, hyg.t(-1, -2, 48, 24, 17, 24, 15));
                        }
                        byte b = 3;
                        if (chatInvite2.participants.isEmpty()) {
                            z5 = false;
                        } else {
                            int min = Math.min(this.n1.participants.size(), 3);
                            bf0 bf0Var = new bf0(context, false);
                            bf0Var.setAvatarsTextSize(an.M(20.0f));
                            bf0Var.setSize(an.M(38.0f));
                            bf0Var.setCount(min);
                            bf0Var.setStepFactor(0.65f);
                            for (int i7 = 0; i7 < min; i7++) {
                                bf0Var.b(i7, aee.w0, this.n1.participants.get(i7));
                            }
                            bf0Var.a(false);
                            linearLayout.addView(bf0Var, hyg.t((int) (((min - 1) * 25.699999f) + 38.0f), 44, 17, 0, 2, 0, 4));
                            TextView textView4 = new TextView(context);
                            textView4.setTextSize(1, 13.0f);
                            hrd.X(textView4, fqd.l5, bqdVar);
                            textView4.setGravity(17);
                            if (min == 1) {
                                z5 = false;
                                format = z0(textView4, this.n1, 0).toString();
                            } else {
                                z5 = false;
                                if (min == 2) {
                                    format = oo6.a0("RequestToJoinMembersTwo", null, 2131745724, z0(textView4, this.n1, 0), z0(textView4, this.n1, 1));
                                } else if (i2 == 3) {
                                    format = oo6.a0("RequestToJoinMembersThree", null, 2131745725, z0(textView4, this.n1, 0), z0(textView4, this.n1, 1), z0(textView4, this.n1, 2));
                                    z5 = false;
                                } else {
                                    int max = Math.max(i2 - min, 2);
                                    z5 = false;
                                    format = String.format(oo6.J0(max, "RequestToJoinMembersAll"), z0(textView4, this.n1, 0), z0(textView4, this.n1, 1), Integer.valueOf(max));
                                }
                            }
                            textView4.setText(format);
                            linearLayout.addView(textView4, hyg.t(-2, -2, 49, 10, 0, 10, 24));
                        }
                        TLRPC.ChatInvite chatInvite8 = this.n1;
                        if ((chatInvite8.channel && !chatInvite8.megagroup) || (xg2.T(chatInvite8.chat) && !this.n1.chat.megagroup)) {
                            z5 = true;
                        }
                        TextView textView5 = new TextView(getContext());
                        int M5 = an.M(24.0f);
                        int i8 = fqd.xi;
                        int u03 = fqd.u0(i8, this.K0);
                        int i9 = fqd.zi;
                        int u04 = fqd.u0(i9, this.K0);
                        f3a h02 = fqd.h0(M5, M5, M5, M5, u03, u04, u04);
                        drd M6 = hrd.M(i8);
                        drd M7 = hrd.M(i9);
                        textView5.setBackground(h02);
                        hrd.j(textView5, h02, M6, M7, bqdVar);
                        y4h.b(textView5, 0.02f, 1.2f);
                        textView5.setEllipsize(TextUtils.TruncateAt.END);
                        textView5.setGravity(17);
                        textView5.setSingleLine(true);
                        textView5.setText(oo6.M0(z5 ? 2131746226 : 2131746225, null));
                        jl4.w(textView5, fqd.Bi, bqdVar, 1, 14.0f);
                        linearLayout.addView(textView5, hyg.t(-1, 48, 8388611, 14, 0, 14, 14));
                        textView5.setOnClickListener(new a10(this, j, b));
                        return;
                    }
                    vaaVar = fqd.e1;
                }
                j4bVar.i(vaaVar);
                TLRPC.ChatInvite chatInvite72 = this.n1;
                if (chatInvite72 == null) {
                }
                isEmpty = TextUtils.isEmpty(str3);
                TextView k2 = dd9.k(context, 1, 13.0f);
                int i42 = fqd.l5;
                hrd.X(k2, i42, bqdVar);
                k2.setSingleLine(true);
                TextUtils.TruncateAt truncateAt2 = TextUtils.TruncateAt.END;
                k2.setEllipsize(truncateAt2);
                k2.setText(z4 ? oo6.M0(2131752258, null).toLowerCase() : oo6.M0(2131748280, null).toLowerCase());
                linearLayout.addView(k2, hyg.t(-2, -2, 49, 10, 0, 10, !isEmpty ? 0 : 20));
                if (!isEmpty) {
                }
                chatInvite2 = this.n1;
                if (chatInvite2 != null) {
                }
                FrameLayout frameLayout22 = new FrameLayout(getContext());
                linearLayout.addView(frameLayout22, hyg.o(-1, -2));
                RadialProgressView radialProgressView2 = new RadialProgressView(getContext(), bqdVar);
                this.q1 = radialProgressView2;
                int i52 = fqd.xi;
                radialProgressView2.setProgressColorKey(i52);
                radialProgressView2.setSize(an.M(32.0f));
                radialProgressView2.setVisibility(4);
                frameLayout22.addView(radialProgressView2, hyg.e(48, 48, 17));
                TextView textView22 = new TextView(getContext());
                this.p1 = textView22;
                int M22 = an.M(24.0f);
                int u05 = fqd.u0(i52, this.K0);
                int i62 = fqd.zi;
                int u022 = fqd.u0(i62, this.K0);
                f3a h03 = fqd.h0(M22, M22, M22, M22, u05, u022, u022);
                drd M32 = hrd.M(i52);
                drd M42 = hrd.M(i62);
                textView22.setBackground(h03);
                hrd.j(textView22, h03, M32, M42, bqdVar);
                textView22.setEllipsize(truncateAt2);
                textView22.setGravity(17);
                textView22.setSingleLine(true);
                textView22.setText(oo6.M0(z4 ? 2131745736 : 2131745732, null));
                hrd.X(textView22, fqd.Bi, bqdVar);
                textView22.setTextSize(1, 14.0f);
                textView22.setTypeface(an.o());
                textView22.setOnClickListener(new View.OnClickListener() { // from class: y86
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        final b96 b96Var = b96.this;
                        TLRPC.Chat chat5 = b96Var.o1;
                        final byte b2 = 0;
                        an.i3(new Runnable() { // from class: z86
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b22 = b2;
                                b96 b96Var2 = b96Var;
                                switch (b22) {
                                    case 0:
                                        if (!b96Var2.L) {
                                            b96Var2.p1.setVisibility(4);
                                            b96Var2.q1.setVisibility(0);
                                            break;
                                        }
                                        break;
                                    default:
                                        b96Var2.dismiss();
                                        break;
                                }
                            }
                        }, 400L);
                        TLRPC.ChatInvite chatInvite82 = b96Var.n1;
                        boolean z7 = z4;
                        if (chatInvite82 != null || chat5 == null) {
                            n7d n7dVar = new n7d();
                            n7dVar.hash = b96Var.l1;
                            ConnectionsManager.getInstance(b96Var.a).sendRequest(n7dVar, new xk7(b96Var, j, z7, n7dVar), 2);
                        } else {
                            final byte b22 = 1;
                            wp7.w1(b96Var.a).k(chat5.id, aee.h(b96Var.a).f(), null, null, true, new Runnable() { // from class: z86
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b222 = b22;
                                    b96 b96Var2 = b96Var;
                                    switch (b222) {
                                        case 0:
                                            if (!b96Var2.L) {
                                                b96Var2.p1.setVisibility(4);
                                                b96Var2.q1.setVisibility(0);
                                                break;
                                            }
                                            break;
                                        default:
                                            b96Var2.dismiss();
                                            break;
                                    }
                                }
                            }, new m71((byte) 8, b96Var, z7));
                        }
                    }
                });
                frameLayout22.addView(textView22, hyg.t(-1, 48, 8388611, 14, 0, 14, 0));
                TextView textView32 = new TextView(getContext());
                textView32.setGravity(17);
                textView32.setTextSize(1, 14.0f);
                textView32.setText(oo6.M0(z4 ? 2131745734 : 2131745730, null));
                hrd.X(textView32, i42, bqdVar);
                linearLayout.addView(textView32, hyg.t(-1, -2, 48, 24, 17, 24, 15));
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
        imageView2.setBackground(fqd.d0(fqd.u0(fqd.c6, this.K0), 1, -1));
        hrd.s(imageView2, fqd.sj, bqdVar, PorterDuff.Mode.SRC_ATOP);
        imageView2.setImageResource(R.drawable.ic_layer_close);
        imageView2.setOnClickListener(new s75(this, (byte) 20));
        int M8 = an.M(8.0f);
        imageView2.setPadding(M8, M8, M8, M8);
        frameLayout3.addView(imageView2, hyg.d(36, 36.0f, 8388661, 6.0f, 8.0f, 8.0f, 0.0f));
        vg0 vg0Var2 = new vg0(context);
        vg0Var2.setRoundRadius(an.M(45.0f));
        linearLayout2.addView(vg0Var2, hyg.t(90, 90, 49, 0, 27, 0, 0));
        chatInvite = this.n1;
        if (chatInvite == null) {
        }
        j4b j4bVar2 = new j4b(context);
        j4bVar2.setTypeface(an.o());
        j4bVar2.setTextSize(i);
        int i32 = fqd.d5;
        hrd.W(j4bVar2, i32, bqdVar);
        j4bVar2.l(str4, false);
        j4bVar2.setGravity(17);
        linearLayout2.addView(j4bVar2, hyg.t(-2, -2, 49, 10, 10, 10, i2 <= 0 ? 0 : i));
        if (!z) {
        }
        j4bVar2.i(vaaVar);
        TLRPC.ChatInvite chatInvite722 = this.n1;
        if (chatInvite722 == null) {
        }
        isEmpty = TextUtils.isEmpty(str3);
        TextView k22 = dd9.k(context, 1, 13.0f);
        int i422 = fqd.l5;
        hrd.X(k22, i422, bqdVar);
        k22.setSingleLine(true);
        TextUtils.TruncateAt truncateAt22 = TextUtils.TruncateAt.END;
        k22.setEllipsize(truncateAt22);
        k22.setText(z4 ? oo6.M0(2131752258, null).toLowerCase() : oo6.M0(2131748280, null).toLowerCase());
        linearLayout2.addView(k22, hyg.t(-2, -2, 49, 10, 0, 10, !isEmpty ? 0 : 20));
        if (!isEmpty) {
        }
        chatInvite2 = this.n1;
        if (chatInvite2 != null) {
        }
        FrameLayout frameLayout222 = new FrameLayout(getContext());
        linearLayout2.addView(frameLayout222, hyg.o(-1, -2));
        RadialProgressView radialProgressView22 = new RadialProgressView(getContext(), bqdVar);
        this.q1 = radialProgressView22;
        int i522 = fqd.xi;
        radialProgressView22.setProgressColorKey(i522);
        radialProgressView22.setSize(an.M(32.0f));
        radialProgressView22.setVisibility(4);
        frameLayout222.addView(radialProgressView22, hyg.e(48, 48, 17));
        TextView textView222 = new TextView(getContext());
        this.p1 = textView222;
        int M222 = an.M(24.0f);
        int u052 = fqd.u0(i522, this.K0);
        int i622 = fqd.zi;
        int u0222 = fqd.u0(i622, this.K0);
        f3a h032 = fqd.h0(M222, M222, M222, M222, u052, u0222, u0222);
        drd M322 = hrd.M(i522);
        drd M422 = hrd.M(i622);
        textView222.setBackground(h032);
        hrd.j(textView222, h032, M322, M422, bqdVar);
        textView222.setEllipsize(truncateAt22);
        textView222.setGravity(17);
        textView222.setSingleLine(true);
        textView222.setText(oo6.M0(z4 ? 2131745736 : 2131745732, null));
        hrd.X(textView222, fqd.Bi, bqdVar);
        textView222.setTextSize(1, 14.0f);
        textView222.setTypeface(an.o());
        textView222.setOnClickListener(new View.OnClickListener() { // from class: y86
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                final b96 b96Var = b96.this;
                TLRPC.Chat chat52 = b96Var.o1;
                final byte b2 = 0;
                an.i3(new Runnable() { // from class: z86
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b222 = b2;
                        b96 b96Var2 = b96Var;
                        switch (b222) {
                            case 0:
                                if (!b96Var2.L) {
                                    b96Var2.p1.setVisibility(4);
                                    b96Var2.q1.setVisibility(0);
                                    break;
                                }
                                break;
                            default:
                                b96Var2.dismiss();
                                break;
                        }
                    }
                }, 400L);
                TLRPC.ChatInvite chatInvite82 = b96Var.n1;
                boolean z7 = z4;
                if (chatInvite82 != null || chat52 == null) {
                    n7d n7dVar = new n7d();
                    n7dVar.hash = b96Var.l1;
                    ConnectionsManager.getInstance(b96Var.a).sendRequest(n7dVar, new xk7(b96Var, j, z7, n7dVar), 2);
                } else {
                    final byte b22 = 1;
                    wp7.w1(b96Var.a).k(chat52.id, aee.h(b96Var.a).f(), null, null, true, new Runnable() { // from class: z86
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b222 = b22;
                            b96 b96Var2 = b96Var;
                            switch (b222) {
                                case 0:
                                    if (!b96Var2.L) {
                                        b96Var2.p1.setVisibility(4);
                                        b96Var2.q1.setVisibility(0);
                                        break;
                                    }
                                    break;
                                default:
                                    b96Var2.dismiss();
                                    break;
                            }
                        }
                    }, new m71((byte) 8, b96Var, z7));
                }
            }
        });
        frameLayout222.addView(textView222, hyg.t(-1, 48, 8388611, 14, 0, 14, 0));
        TextView textView322 = new TextView(getContext());
        textView322.setGravity(17);
        textView322.setTextSize(1, 14.0f);
        textView322.setText(oo6.M0(z4 ? 2131745734 : 2131745730, null));
        hrd.X(textView322, i422, bqdVar);
        linearLayout2.addView(textView322, hyg.t(-1, -2, 48, 24, 17, 24, 15));
    }

    public static void A0(Context context, e eVar, w51 w51Var, boolean z) {
        if (context == null) {
            if (eVar != null) {
                eVar.getContext();
                return;
            }
            return;
        }
        if (w51Var == null) {
            w51Var = w51.b0(eVar);
        }
        m51 m51Var = new m51(context, eVar.getResourceProvider());
        m51Var.a.f(R.raw.timer_3, 28, 28, null);
        m51Var.b.setText(oo6.M0(2131745723, null));
        m51Var.c.setText(z ? oo6.M0(2131745733, null) : oo6.M0(2131745729, null));
        w51Var.b(m51Var, 2750).j();
    }

    public static CharSequence z0(TextView textView, TLRPC.ChatInvite chatInvite, int i) {
        String str = chatInvite.participants.get(i).first_name;
        if (str == null) {
            str = "";
        }
        return TextUtils.ellipsize(str.trim(), textView.getPaint(), an.M(120.0f), TextUtils.TruncateAt.END);
    }

    @Override // d01
    public final void m0() {
        int u0;
        super.m0();
        try {
            if (this.I0 != this.k1 || (u0 = fqd.u0(fqd.X5, this.K0)) == this.I0) {
                return;
            }
            E(u0);
            this.k1 = this.I0;
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }
}
