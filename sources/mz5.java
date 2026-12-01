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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class mz5 extends yx0 {
    public static final /* synthetic */ int p1 = 0;
    public int h1;
    public final String i1;
    public final e j1;
    public final TLRPC.ChatInvite k1;
    public final TLRPC.Chat l1;
    public final TextView m1;
    public final RadialProgressView n1;
    public p31 o1;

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
    public mz5(Context context, TLObject tLObject, String str, e eVar, ysb ysbVar) {
        super(1, ysbVar, context, false);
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
        ry9 ry9Var;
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
        I(ctb.d6);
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
                imageView.setBackground(ctb.f0(ctb.v0(ctb.i6, this.H0), 1, -1));
                aub.s(imageView, ctb.Aj, ysbVar, PorterDuff.Mode.SRC_ATOP);
                imageView.setImageResource(R.drawable.ic_layer_close);
                imageView.setOnClickListener(new td5(this, (byte) 14));
                int M = gl.M(8.0f);
                imageView.setPadding(M, M, M, M);
                frameLayout.addView(imageView, uxe.d(36, 36.0f, 8388661, 6.0f, 8.0f, 8.0f, 0.0f));
                ne0 ne0Var = new ne0(context);
                ne0Var.setRoundRadius(gl.M(45.0f));
                linearLayout.addView(ne0Var, uxe.t(90, 90, 49, 0, 27, 0, 0));
                chatInvite = this.k1;
                if (chatInvite == null) {
                    if (chatInvite.chat != null) {
                        bc0 bc0Var = new bc0(this.k1.chat);
                        TLRPC.ChatInvite chatInvite4 = this.k1;
                        TLRPC.Chat chat2 = chatInvite4.chat;
                        str5 = chat2.title;
                        i = chat2.participants_count;
                        ne0Var.a.U(chat2, bc0Var, chatInvite4);
                        ne0Var.f();
                    } else {
                        bc0 bc0Var2 = new bc0((ysb) null);
                        bc0Var2.j(0L, this.k1.title, null, null);
                        TLRPC.ChatInvite chatInvite5 = this.k1;
                        String str6 = chatInvite5.title;
                        i = chatInvite5.participants_count;
                        ne0Var.n(jq5.i(vd4.x(chatInvite5.photo.sizes, 50, false, null, false), this.k1.photo), "50_50", bc0Var2, this.k1);
                        str5 = str6;
                    }
                    TLRPC.ChatInvite chatInvite6 = this.k1;
                    str3 = chatInvite6.about;
                    z2 = chatInvite6.verified;
                    z3 = chatInvite6.fake;
                    z = chatInvite6.scam;
                    str4 = str5;
                } else if (this.l1 != null) {
                    bc0 bc0Var3 = new bc0(this.l1);
                    String str7 = this.l1.title;
                    TLRPC.ChatFull N0 = fg7.s1(this.a).N0(this.l1.id);
                    String str8 = N0 != null ? N0.about : null;
                    i = Math.max(this.l1.participants_count, N0 != null ? N0.participants_count : 0);
                    TLRPC.Chat chat3 = this.l1;
                    ne0Var.a.U(chat3, bc0Var3, chat3);
                    ne0Var.f();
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
                dra draVar = new dra(context);
                draVar.setTypeface(gl.o());
                draVar.setTextSize(20);
                int i3 = ctb.j5;
                aub.W(draVar, i3, ysbVar);
                draVar.l(str4, false);
                draVar.setGravity(17);
                linearLayout.addView(draVar, uxe.t(-2, -2, 49, 10, 10, 10, i <= 0 ? 0 : 20));
                if (!z) {
                    ry9Var = ctb.f1;
                } else {
                    if (!z3) {
                        if (z2) {
                            draVar.i(new co2(ctb.e1, ctb.i1));
                        }
                        TLRPC.ChatInvite chatInvite7 = this.k1;
                        z4 = (chatInvite7 == null && ((chatInvite7.channel && !chatInvite7.megagroup) || ae2.V(chatInvite7.chat))) || (ae2.T(this.l1) && !this.l1.megagroup);
                        isEmpty = TextUtils.isEmpty(str3);
                        TextView textView = new TextView(context);
                        textView.setTextSize(1, 13.0f);
                        int i4 = ctb.r5;
                        aub.X(textView, i4, ysbVar);
                        textView.setSingleLine(true);
                        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                        textView.setEllipsize(truncateAt);
                        if (z4) {
                            lowerCase = ve6.M0(2131752291, null).toLowerCase();
                            i2 = 20;
                        } else {
                            i2 = 20;
                            lowerCase = ve6.M0(2131748387, null).toLowerCase();
                        }
                        textView.setText(lowerCase);
                        linearLayout.addView(textView, uxe.t(-2, -2, 49, 10, 0, 10, !isEmpty ? 0 : i2));
                        if (!isEmpty) {
                            TextView textView2 = new TextView(context);
                            textView2.setGravity(17);
                            textView2.setText(str3);
                            aub.X(textView2, i3, ysbVar);
                            textView2.setTextSize(1, 15.0f);
                            linearLayout.addView(textView2, uxe.t(-1, -2, 48, 24, 10, 24, 20));
                        }
                        chatInvite2 = this.k1;
                        if (chatInvite2 != null || chatInvite2.request_needed) {
                            FrameLayout frameLayout2 = new FrameLayout(getContext());
                            linearLayout.addView(frameLayout2, uxe.o(-1, -2));
                            RadialProgressView radialProgressView = new RadialProgressView(getContext(), ysbVar);
                            this.n1 = radialProgressView;
                            int i5 = ctb.Fi;
                            radialProgressView.setProgressColorKey(i5);
                            radialProgressView.setSize(gl.M(32.0f));
                            radialProgressView.setVisibility(4);
                            frameLayout2.addView(radialProgressView, uxe.e(48, 48, 17));
                            TextView textView3 = new TextView(getContext());
                            this.m1 = textView3;
                            int M2 = gl.M(24.0f);
                            int v0 = ctb.v0(i5, this.H0);
                            int i6 = ctb.Hi;
                            int v02 = ctb.v0(i6, this.H0);
                            rf0 i0 = ctb.i0(M2, M2, M2, M2, v0, v02, v02);
                            wtb M3 = aub.M(i5);
                            wtb M4 = aub.M(i6);
                            textView3.setBackground(i0);
                            aub.j(textView3, i0, M3, M4, ysbVar);
                            textView3.setEllipsize(truncateAt);
                            textView3.setGravity(17);
                            textView3.setSingleLine(true);
                            textView3.setText(ve6.M0(z4 ? 2131745893 : 2131745889, null));
                            aub.X(textView3, ctb.Ji, ysbVar);
                            textView3.setTextSize(1, 14.0f);
                            textView3.setTypeface(gl.o());
                            textView3.setOnClickListener(new View.OnClickListener() { // from class: jz5
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    final mz5 mz5Var = mz5.this;
                                    TLRPC.Chat chat5 = mz5Var.l1;
                                    final byte b = 0;
                                    gl.e3(new Runnable() { // from class: kz5
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b2 = b;
                                            mz5 mz5Var2 = mz5Var;
                                            switch (b2) {
                                                case 0:
                                                    if (!mz5Var2.I) {
                                                        mz5Var2.m1.setVisibility(4);
                                                        mz5Var2.n1.setVisibility(0);
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    mz5Var2.dismiss();
                                                    break;
                                            }
                                        }
                                    }, 400L);
                                    TLRPC.ChatInvite chatInvite8 = mz5Var.k1;
                                    boolean z7 = z4;
                                    if (chatInvite8 != null || chat5 == null) {
                                        TLRPC.TL_messages_importChatInvite tL_messages_importChatInvite = new TLRPC.TL_messages_importChatInvite();
                                        tL_messages_importChatInvite.hash = mz5Var.i1;
                                        ConnectionsManager.getInstance(mz5Var.a).sendRequest(tL_messages_importChatInvite, new ob7(mz5Var, j, z7, tL_messages_importChatInvite), 2);
                                    } else {
                                        final byte b2 = 1;
                                        fg7.s1(mz5Var.a).k(chat5.id, bgc.h(mz5Var.a).f(), null, null, true, new Runnable() { // from class: kz5
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b22 = b2;
                                                mz5 mz5Var2 = mz5Var;
                                                switch (b22) {
                                                    case 0:
                                                        if (!mz5Var2.I) {
                                                            mz5Var2.m1.setVisibility(4);
                                                            mz5Var2.n1.setVisibility(0);
                                                            break;
                                                        }
                                                        break;
                                                    default:
                                                        mz5Var2.dismiss();
                                                        break;
                                                }
                                            }
                                        }, new f51((byte) 8, mz5Var, z7));
                                    }
                                }
                            });
                            frameLayout2.addView(textView3, uxe.t(-1, 48, 8388611, 14, 0, 14, 0));
                            TextView textView4 = new TextView(getContext());
                            textView4.setGravity(17);
                            textView4.setTextSize(1, 14.0f);
                            textView4.setText(ve6.M0(z4 ? 2131745891 : 2131745887, null));
                            aub.X(textView4, i4, ysbVar);
                            linearLayout.addView(textView4, uxe.t(-1, -2, 48, 24, 17, 24, 15));
                        }
                        byte b = 3;
                        if (chatInvite2.participants.isEmpty()) {
                            f = 24.0f;
                            z5 = false;
                        } else {
                            int min = Math.min(this.k1.participants.size(), 3);
                            tc0 tc0Var = new tc0(context, false);
                            tc0Var.setAvatarsTextSize(gl.M(20.0f));
                            tc0Var.setSize(gl.M(38.0f));
                            tc0Var.setCount(min);
                            tc0Var.setStepFactor(0.65f);
                            for (int i7 = 0; i7 < min; i7++) {
                                tc0Var.b(i7, bgc.t0, this.k1.participants.get(i7));
                            }
                            tc0Var.a(false);
                            linearLayout.addView(tc0Var, uxe.t((int) (((min - 1) * 25.699999f) + 38.0f), 44, 17, 0, 2, 0, 4));
                            TextView textView5 = new TextView(context);
                            textView5.setTextSize(1, 13.0f);
                            aub.X(textView5, ctb.r5, ysbVar);
                            textView5.setGravity(17);
                            if (min == 1) {
                                z5 = false;
                                format = y0(textView5, this.k1, 0).toString();
                            } else {
                                z5 = false;
                                if (min == 2) {
                                    format = ve6.a0("RequestToJoinMembersTwo", null, 2131745881, y0(textView5, this.k1, 0), y0(textView5, this.k1, 1));
                                } else {
                                    if (i == 3) {
                                        f = 24.0f;
                                        format = ve6.a0("RequestToJoinMembersThree", null, 2131745882, y0(textView5, this.k1, 0), y0(textView5, this.k1, 1), y0(textView5, this.k1, 2));
                                        z5 = false;
                                    } else {
                                        f = 24.0f;
                                        int max = Math.max(i - min, 2);
                                        z5 = false;
                                        format = String.format(ve6.J0(max, "RequestToJoinMembersAll"), y0(textView5, this.k1, 0), y0(textView5, this.k1, 1), Integer.valueOf(max));
                                    }
                                    textView5.setText(format);
                                    linearLayout.addView(textView5, uxe.t(-2, -2, 49, 10, 0, 10, 24));
                                }
                            }
                            f = 24.0f;
                            textView5.setText(format);
                            linearLayout.addView(textView5, uxe.t(-2, -2, 49, 10, 0, 10, 24));
                        }
                        TLRPC.ChatInvite chatInvite8 = this.k1;
                        if ((chatInvite8.channel && !chatInvite8.megagroup) || (ae2.T(chatInvite8.chat) && !this.k1.chat.megagroup)) {
                            z5 = true;
                        }
                        TextView textView6 = new TextView(getContext());
                        int M5 = gl.M(f);
                        int i8 = ctb.Fi;
                        int v03 = ctb.v0(i8, this.H0);
                        int i9 = ctb.Hi;
                        int v04 = ctb.v0(i9, this.H0);
                        rf0 i02 = ctb.i0(M5, M5, M5, M5, v03, v04, v04);
                        wtb M6 = aub.M(i8);
                        wtb M7 = aub.M(i9);
                        textView6.setBackground(i02);
                        aub.j(textView6, i02, M6, M7, ysbVar);
                        f4f.b(textView6, 0.02f, 1.2f);
                        textView6.setEllipsize(TextUtils.TruncateAt.END);
                        textView6.setGravity(17);
                        textView6.setSingleLine(true);
                        textView6.setText(ve6.M0(z5 ? 2131746381 : 2131746380, null));
                        of4.x(textView6, ctb.Ji, ysbVar, 1, 14.0f);
                        linearLayout.addView(textView6, uxe.t(-1, 48, 8388611, 14, 0, 14, 14));
                        textView6.setOnClickListener(new xy(this, j, b));
                        return;
                    }
                    ry9Var = ctb.g1;
                }
                draVar.i(ry9Var);
                TLRPC.ChatInvite chatInvite72 = this.k1;
                if (chatInvite72 == null) {
                }
                isEmpty = TextUtils.isEmpty(str3);
                TextView textView7 = new TextView(context);
                textView7.setTextSize(1, 13.0f);
                int i42 = ctb.r5;
                aub.X(textView7, i42, ysbVar);
                textView7.setSingleLine(true);
                TextUtils.TruncateAt truncateAt2 = TextUtils.TruncateAt.END;
                textView7.setEllipsize(truncateAt2);
                if (z4) {
                }
                textView7.setText(lowerCase);
                linearLayout.addView(textView7, uxe.t(-2, -2, 49, 10, 0, 10, !isEmpty ? 0 : i2));
                if (!isEmpty) {
                }
                chatInvite2 = this.k1;
                if (chatInvite2 != null) {
                }
                FrameLayout frameLayout22 = new FrameLayout(getContext());
                linearLayout.addView(frameLayout22, uxe.o(-1, -2));
                RadialProgressView radialProgressView2 = new RadialProgressView(getContext(), ysbVar);
                this.n1 = radialProgressView2;
                int i52 = ctb.Fi;
                radialProgressView2.setProgressColorKey(i52);
                radialProgressView2.setSize(gl.M(32.0f));
                radialProgressView2.setVisibility(4);
                frameLayout22.addView(radialProgressView2, uxe.e(48, 48, 17));
                TextView textView32 = new TextView(getContext());
                this.m1 = textView32;
                int M22 = gl.M(24.0f);
                int v05 = ctb.v0(i52, this.H0);
                int i62 = ctb.Hi;
                int v022 = ctb.v0(i62, this.H0);
                rf0 i03 = ctb.i0(M22, M22, M22, M22, v05, v022, v022);
                wtb M32 = aub.M(i52);
                wtb M42 = aub.M(i62);
                textView32.setBackground(i03);
                aub.j(textView32, i03, M32, M42, ysbVar);
                textView32.setEllipsize(truncateAt2);
                textView32.setGravity(17);
                textView32.setSingleLine(true);
                textView32.setText(ve6.M0(z4 ? 2131745893 : 2131745889, null));
                aub.X(textView32, ctb.Ji, ysbVar);
                textView32.setTextSize(1, 14.0f);
                textView32.setTypeface(gl.o());
                textView32.setOnClickListener(new View.OnClickListener() { // from class: jz5
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        final mz5 mz5Var = mz5.this;
                        TLRPC.Chat chat5 = mz5Var.l1;
                        final byte b2 = 0;
                        gl.e3(new Runnable() { // from class: kz5
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b22 = b2;
                                mz5 mz5Var2 = mz5Var;
                                switch (b22) {
                                    case 0:
                                        if (!mz5Var2.I) {
                                            mz5Var2.m1.setVisibility(4);
                                            mz5Var2.n1.setVisibility(0);
                                            break;
                                        }
                                        break;
                                    default:
                                        mz5Var2.dismiss();
                                        break;
                                }
                            }
                        }, 400L);
                        TLRPC.ChatInvite chatInvite82 = mz5Var.k1;
                        boolean z7 = z4;
                        if (chatInvite82 != null || chat5 == null) {
                            TLRPC.TL_messages_importChatInvite tL_messages_importChatInvite = new TLRPC.TL_messages_importChatInvite();
                            tL_messages_importChatInvite.hash = mz5Var.i1;
                            ConnectionsManager.getInstance(mz5Var.a).sendRequest(tL_messages_importChatInvite, new ob7(mz5Var, j, z7, tL_messages_importChatInvite), 2);
                        } else {
                            final byte b22 = 1;
                            fg7.s1(mz5Var.a).k(chat5.id, bgc.h(mz5Var.a).f(), null, null, true, new Runnable() { // from class: kz5
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b222 = b22;
                                    mz5 mz5Var2 = mz5Var;
                                    switch (b222) {
                                        case 0:
                                            if (!mz5Var2.I) {
                                                mz5Var2.m1.setVisibility(4);
                                                mz5Var2.n1.setVisibility(0);
                                                break;
                                            }
                                            break;
                                        default:
                                            mz5Var2.dismiss();
                                            break;
                                    }
                                }
                            }, new f51((byte) 8, mz5Var, z7));
                        }
                    }
                });
                frameLayout22.addView(textView32, uxe.t(-1, 48, 8388611, 14, 0, 14, 0));
                TextView textView42 = new TextView(getContext());
                textView42.setGravity(17);
                textView42.setTextSize(1, 14.0f);
                textView42.setText(ve6.M0(z4 ? 2131745891 : 2131745887, null));
                aub.X(textView42, i42, ysbVar);
                linearLayout.addView(textView42, uxe.t(-1, -2, 48, 24, 17, 24, 15));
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
        imageView2.setBackground(ctb.f0(ctb.v0(ctb.i6, this.H0), 1, -1));
        aub.s(imageView2, ctb.Aj, ysbVar, PorterDuff.Mode.SRC_ATOP);
        imageView2.setImageResource(R.drawable.ic_layer_close);
        imageView2.setOnClickListener(new td5(this, (byte) 14));
        int M8 = gl.M(8.0f);
        imageView2.setPadding(M8, M8, M8, M8);
        frameLayout3.addView(imageView2, uxe.d(36, 36.0f, 8388661, 6.0f, 8.0f, 8.0f, 0.0f));
        ne0 ne0Var2 = new ne0(context);
        ne0Var2.setRoundRadius(gl.M(45.0f));
        linearLayout2.addView(ne0Var2, uxe.t(90, 90, 49, 0, 27, 0, 0));
        chatInvite = this.k1;
        if (chatInvite == null) {
        }
        dra draVar2 = new dra(context);
        draVar2.setTypeface(gl.o());
        draVar2.setTextSize(20);
        int i32 = ctb.j5;
        aub.W(draVar2, i32, ysbVar);
        draVar2.l(str4, false);
        draVar2.setGravity(17);
        linearLayout2.addView(draVar2, uxe.t(-2, -2, 49, 10, 10, 10, i <= 0 ? 0 : 20));
        if (!z) {
        }
        draVar2.i(ry9Var);
        TLRPC.ChatInvite chatInvite722 = this.k1;
        if (chatInvite722 == null) {
        }
        isEmpty = TextUtils.isEmpty(str3);
        TextView textView72 = new TextView(context);
        textView72.setTextSize(1, 13.0f);
        int i422 = ctb.r5;
        aub.X(textView72, i422, ysbVar);
        textView72.setSingleLine(true);
        TextUtils.TruncateAt truncateAt22 = TextUtils.TruncateAt.END;
        textView72.setEllipsize(truncateAt22);
        if (z4) {
        }
        textView72.setText(lowerCase);
        linearLayout2.addView(textView72, uxe.t(-2, -2, 49, 10, 0, 10, !isEmpty ? 0 : i2));
        if (!isEmpty) {
        }
        chatInvite2 = this.k1;
        if (chatInvite2 != null) {
        }
        FrameLayout frameLayout222 = new FrameLayout(getContext());
        linearLayout2.addView(frameLayout222, uxe.o(-1, -2));
        RadialProgressView radialProgressView22 = new RadialProgressView(getContext(), ysbVar);
        this.n1 = radialProgressView22;
        int i522 = ctb.Fi;
        radialProgressView22.setProgressColorKey(i522);
        radialProgressView22.setSize(gl.M(32.0f));
        radialProgressView22.setVisibility(4);
        frameLayout222.addView(radialProgressView22, uxe.e(48, 48, 17));
        TextView textView322 = new TextView(getContext());
        this.m1 = textView322;
        int M222 = gl.M(24.0f);
        int v052 = ctb.v0(i522, this.H0);
        int i622 = ctb.Hi;
        int v0222 = ctb.v0(i622, this.H0);
        rf0 i032 = ctb.i0(M222, M222, M222, M222, v052, v0222, v0222);
        wtb M322 = aub.M(i522);
        wtb M422 = aub.M(i622);
        textView322.setBackground(i032);
        aub.j(textView322, i032, M322, M422, ysbVar);
        textView322.setEllipsize(truncateAt22);
        textView322.setGravity(17);
        textView322.setSingleLine(true);
        textView322.setText(ve6.M0(z4 ? 2131745893 : 2131745889, null));
        aub.X(textView322, ctb.Ji, ysbVar);
        textView322.setTextSize(1, 14.0f);
        textView322.setTypeface(gl.o());
        textView322.setOnClickListener(new View.OnClickListener() { // from class: jz5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                final mz5 mz5Var = mz5.this;
                TLRPC.Chat chat52 = mz5Var.l1;
                final byte b2 = 0;
                gl.e3(new Runnable() { // from class: kz5
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b222 = b2;
                        mz5 mz5Var2 = mz5Var;
                        switch (b222) {
                            case 0:
                                if (!mz5Var2.I) {
                                    mz5Var2.m1.setVisibility(4);
                                    mz5Var2.n1.setVisibility(0);
                                    break;
                                }
                                break;
                            default:
                                mz5Var2.dismiss();
                                break;
                        }
                    }
                }, 400L);
                TLRPC.ChatInvite chatInvite82 = mz5Var.k1;
                boolean z7 = z4;
                if (chatInvite82 != null || chat52 == null) {
                    TLRPC.TL_messages_importChatInvite tL_messages_importChatInvite = new TLRPC.TL_messages_importChatInvite();
                    tL_messages_importChatInvite.hash = mz5Var.i1;
                    ConnectionsManager.getInstance(mz5Var.a).sendRequest(tL_messages_importChatInvite, new ob7(mz5Var, j, z7, tL_messages_importChatInvite), 2);
                } else {
                    final byte b22 = 1;
                    fg7.s1(mz5Var.a).k(chat52.id, bgc.h(mz5Var.a).f(), null, null, true, new Runnable() { // from class: kz5
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b222 = b22;
                            mz5 mz5Var2 = mz5Var;
                            switch (b222) {
                                case 0:
                                    if (!mz5Var2.I) {
                                        mz5Var2.m1.setVisibility(4);
                                        mz5Var2.n1.setVisibility(0);
                                        break;
                                    }
                                    break;
                                default:
                                    mz5Var2.dismiss();
                                    break;
                            }
                        }
                    }, new f51((byte) 8, mz5Var, z7));
                }
            }
        });
        frameLayout222.addView(textView322, uxe.t(-1, 48, 8388611, 14, 0, 14, 0));
        TextView textView422 = new TextView(getContext());
        textView422.setGravity(17);
        textView422.setTextSize(1, 14.0f);
        textView422.setText(ve6.M0(z4 ? 2131745891 : 2131745887, null));
        aub.X(textView422, i422, ysbVar);
        linearLayout2.addView(textView422, uxe.t(-1, -2, 48, 24, 17, 24, 15));
    }

    public static CharSequence y0(TextView textView, TLRPC.ChatInvite chatInvite, int i) {
        String str = chatInvite.participants.get(i).first_name;
        if (str == null) {
            str = "";
        }
        return TextUtils.ellipsize(str.trim(), textView.getPaint(), gl.M(120.0f), TextUtils.TruncateAt.END);
    }

    public static void z0(Context context, e eVar, p31 p31Var, boolean z) {
        if (context == null) {
            if (eVar != null) {
                eVar.getContext();
                return;
            }
            return;
        }
        if (p31Var == null) {
            p31Var = p31.b0(eVar);
        }
        e31 e31Var = new e31(context, eVar.getResourceProvider());
        e31Var.a.f(R.raw.timer_3, 28, 28, null);
        e31Var.b.setText(ve6.M0(2131745880, null));
        e31Var.c.setText(z ? ve6.M0(2131745890, null) : ve6.M0(2131745886, null));
        p31Var.b(e31Var, 2750).j();
    }

    @Override // yx0
    public final void l0() {
        int v0;
        super.l0();
        try {
            if (this.F0 != this.h1 || (v0 = ctb.v0(ctb.d6, this.H0)) == this.F0) {
                return;
            }
            H(v0);
            this.h1 = this.F0;
        } catch (Exception e) {
            ae4.g(e, true);
        }
    }
}
