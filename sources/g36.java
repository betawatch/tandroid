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
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.RadialProgressView;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class g36 extends dz0 {
    public static final /* synthetic */ int s1 = 0;
    public int k1;
    public final String l1;
    public final e m1;
    public final dwb n1;
    public final tub o1;
    public final TextView p1;
    public final RadialProgressView q1;
    public u41 r1;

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
    public g36(Context context, TLObject tLObject, String str, e eVar, wie wieVar) {
        super(1, wieVar, context, false);
        String str2;
        final long j;
        long j2;
        dwb dwbVar;
        int i;
        boolean z;
        boolean z2;
        boolean z3;
        int i2;
        String str3;
        String str4;
        e2a e2aVar;
        final boolean z4;
        boolean isEmpty;
        dwb dwbVar2;
        boolean z5;
        String format;
        this.x0 = false;
        this.w0 = false;
        F(aje.X5);
        this.k1 = this.I0;
        this.m1 = eVar;
        if (tLObject instanceof dwb) {
            dwb dwbVar3 = (dwb) tLObject;
            this.n1 = dwbVar3;
            tub tubVar = dwbVar3.chat;
            j2 = tubVar != null ? -tubVar.id : 0L;
        } else {
            if (!(tLObject instanceof tub)) {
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
                imageView.setBackground(aje.d0(aje.u0(aje.c6, this.K0), 1, -1));
                cke.s(imageView, aje.sj, wieVar, PorterDuff.Mode.SRC_ATOP);
                imageView.setImageResource(R.drawable.ic_layer_close);
                imageView.setOnClickListener(new s35(this, (byte) 20));
                int M = nm.M(8.0f);
                imageView.setPadding(M, M, M, M);
                frameLayout.addView(imageView, nqh.d(36, 36.0f, 8388661, 6.0f, 8.0f, 8.0f, 0.0f));
                cg0 cg0Var = new cg0(context);
                cg0Var.setRoundRadius(nm.M(45.0f));
                linearLayout.addView(cg0Var, nqh.t(90, 90, 49, 0, 27, 0, 0));
                dwbVar = this.n1;
                if (dwbVar == null) {
                    if (dwbVar.chat != null) {
                        sd0 sd0Var = new sd0(this.n1.chat);
                        dwb dwbVar4 = this.n1;
                        tub tubVar2 = dwbVar4.chat;
                        String str5 = tubVar2.title;
                        i2 = tubVar2.participants_count;
                        cg0Var.a.S(tubVar2, sd0Var, dwbVar4);
                        cg0Var.f();
                        str4 = str5;
                        i = 20;
                    } else {
                        sd0 sd0Var2 = new sd0((wie) null);
                        i = 20;
                        sd0Var2.j(0L, this.n1.title, null, null);
                        dwb dwbVar5 = this.n1;
                        String str6 = dwbVar5.title;
                        i2 = dwbVar5.participants_count;
                        cg0Var.m(yt5.i(og4.y(dwbVar5.photo.sizes, 50, false, null, false), this.n1.photo), "50_50", sd0Var2, this.n1);
                        str4 = str6;
                    }
                    dwb dwbVar6 = this.n1;
                    str3 = dwbVar6.about;
                    z2 = dwbVar6.verified;
                    z3 = dwbVar6.fake;
                    z = dwbVar6.scam;
                } else {
                    i = 20;
                    if (this.o1 != null) {
                        sd0 sd0Var3 = new sd0(this.o1);
                        str4 = this.o1.title;
                        vub P0 = gj7.w1(this.a).P0(this.o1.id);
                        String str7 = P0 != null ? P0.about : null;
                        i2 = Math.max(this.o1.participants_count, P0 != null ? P0.participants_count : 0);
                        tub tubVar3 = this.o1;
                        cg0Var.a.S(tubVar3, sd0Var3, tubVar3);
                        cg0Var.f();
                        tub tubVar4 = this.o1;
                        z2 = tubVar4.verified;
                        boolean z6 = tubVar4.fake;
                        z = tubVar4.scam;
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
                hua huaVar = new hua(context);
                huaVar.setTypeface(nm.o());
                huaVar.setTextSize(i);
                int i3 = aje.d5;
                cke.W(huaVar, i3, wieVar);
                huaVar.l(str4, false);
                huaVar.setGravity(17);
                linearLayout.addView(huaVar, nqh.t(-2, -2, 49, 10, 10, 10, i2 <= 0 ? 0 : i));
                if (!z) {
                    e2aVar = aje.d1;
                } else {
                    if (!z3) {
                        if (z2) {
                            huaVar.i(new vo2(aje.c1, aje.g1));
                        }
                        dwb dwbVar7 = this.n1;
                        z4 = (dwbVar7 == null && ((dwbVar7.channel && !dwbVar7.megagroup) || pe2.V(dwbVar7.chat))) || (pe2.T(this.o1) && !this.o1.megagroup);
                        isEmpty = TextUtils.isEmpty(str3);
                        TextView k = g59.k(context, 1, 13.0f);
                        int i4 = aje.l5;
                        cke.X(k, i4, wieVar);
                        k.setSingleLine(true);
                        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                        k.setEllipsize(truncateAt);
                        k.setText(z4 ? ki6.M0(2131752258, null).toLowerCase() : ki6.M0(2131748280, null).toLowerCase());
                        linearLayout.addView(k, nqh.t(-2, -2, 49, 10, 0, 10, !isEmpty ? 0 : 20));
                        if (!isEmpty) {
                            TextView textView = new TextView(context);
                            textView.setGravity(17);
                            textView.setText(str3);
                            cke.X(textView, i3, wieVar);
                            textView.setTextSize(1, 15.0f);
                            linearLayout.addView(textView, nqh.t(-1, -2, 48, 24, 10, 24, 20));
                        }
                        dwbVar2 = this.n1;
                        if (dwbVar2 != null || dwbVar2.request_needed) {
                            FrameLayout frameLayout2 = new FrameLayout(getContext());
                            linearLayout.addView(frameLayout2, nqh.o(-1, -2));
                            RadialProgressView radialProgressView = new RadialProgressView(getContext(), wieVar);
                            this.q1 = radialProgressView;
                            int i5 = aje.xi;
                            radialProgressView.setProgressColorKey(i5);
                            radialProgressView.setSize(nm.M(32.0f));
                            radialProgressView.setVisibility(4);
                            frameLayout2.addView(radialProgressView, nqh.e(48, 48, 17));
                            TextView textView2 = new TextView(getContext());
                            this.p1 = textView2;
                            int M2 = nm.M(24.0f);
                            int u0 = aje.u0(i5, this.K0);
                            int i6 = aje.zi;
                            int u02 = aje.u0(i6, this.K0);
                            wu9 h0 = aje.h0(M2, M2, M2, M2, u0, u02, u02);
                            yje M3 = cke.M(i5);
                            yje M4 = cke.M(i6);
                            textView2.setBackground(h0);
                            cke.j(textView2, h0, M3, M4, wieVar);
                            textView2.setEllipsize(truncateAt);
                            textView2.setGravity(17);
                            textView2.setSingleLine(true);
                            textView2.setText(ki6.M0(z4 ? 2131745736 : 2131745732, null));
                            cke.X(textView2, aje.Bi, wieVar);
                            textView2.setTextSize(1, 14.0f);
                            textView2.setTypeface(nm.o());
                            textView2.setOnClickListener(new View.OnClickListener() { // from class: d36
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    final g36 g36Var = g36.this;
                                    tub tubVar5 = g36Var.o1;
                                    final byte b = 0;
                                    nm.i3(new Runnable() { // from class: e36
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b2 = b;
                                            g36 g36Var2 = g36Var;
                                            switch (b2) {
                                                case 0:
                                                    if (!g36Var2.L) {
                                                        g36Var2.p1.setVisibility(4);
                                                        g36Var2.q1.setVisibility(0);
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    g36Var2.dismiss();
                                                    break;
                                            }
                                        }
                                    }, 400L);
                                    dwb dwbVar8 = g36Var.n1;
                                    boolean z7 = z4;
                                    if (dwbVar8 != null || tubVar5 == null) {
                                        v0e v0eVar = new v0e();
                                        v0eVar.hash = g36Var.l1;
                                        ConnectionsManager.getInstance(g36Var.a).sendRequest(v0eVar, new ke7(g36Var, j, z7, v0eVar), 2);
                                    } else {
                                        final byte b2 = 1;
                                        gj7.w1(g36Var.a).k(tubVar5.id, b6f.h(g36Var.a).f(), null, null, true, new Runnable() { // from class: e36
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b22 = b2;
                                                g36 g36Var2 = g36Var;
                                                switch (b22) {
                                                    case 0:
                                                        if (!g36Var2.L) {
                                                            g36Var2.p1.setVisibility(4);
                                                            g36Var2.q1.setVisibility(0);
                                                            break;
                                                        }
                                                        break;
                                                    default:
                                                        g36Var2.dismiss();
                                                        break;
                                                }
                                            }
                                        }, new j61(g36Var, z7, (byte) 8));
                                    }
                                }
                            });
                            frameLayout2.addView(textView2, nqh.t(-1, 48, 8388611, 14, 0, 14, 0));
                            TextView textView3 = new TextView(getContext());
                            textView3.setGravity(17);
                            textView3.setTextSize(1, 14.0f);
                            textView3.setText(ki6.M0(z4 ? 2131745734 : 2131745730, null));
                            cke.X(textView3, i4, wieVar);
                            linearLayout.addView(textView3, nqh.t(-1, -2, 48, 24, 17, 24, 15));
                        }
                        byte b = 3;
                        if (dwbVar2.participants.isEmpty()) {
                            z5 = false;
                        } else {
                            int min = Math.min(this.n1.participants.size(), 3);
                            ie0 ie0Var = new ie0(context, false);
                            ie0Var.setAvatarsTextSize(nm.M(20.0f));
                            ie0Var.setSize(nm.M(38.0f));
                            ie0Var.setCount(min);
                            ie0Var.setStepFactor(0.65f);
                            for (int i7 = 0; i7 < min; i7++) {
                                ie0Var.b(i7, b6f.w0, this.n1.participants.get(i7));
                            }
                            ie0Var.a(false);
                            linearLayout.addView(ie0Var, nqh.t((int) (((min - 1) * 25.699999f) + 38.0f), 44, 17, 0, 2, 0, 4));
                            TextView textView4 = new TextView(context);
                            textView4.setTextSize(1, 13.0f);
                            cke.X(textView4, aje.l5, wieVar);
                            textView4.setGravity(17);
                            if (min == 1) {
                                z5 = false;
                                format = z0(textView4, this.n1, 0).toString();
                            } else {
                                z5 = false;
                                if (min == 2) {
                                    format = ki6.a0("RequestToJoinMembersTwo", null, 2131745724, z0(textView4, this.n1, 0), z0(textView4, this.n1, 1));
                                } else if (i2 == 3) {
                                    format = ki6.a0("RequestToJoinMembersThree", null, 2131745725, z0(textView4, this.n1, 0), z0(textView4, this.n1, 1), z0(textView4, this.n1, 2));
                                    z5 = false;
                                } else {
                                    int max = Math.max(i2 - min, 2);
                                    z5 = false;
                                    format = String.format(ki6.J0(max, "RequestToJoinMembersAll"), z0(textView4, this.n1, 0), z0(textView4, this.n1, 1), Integer.valueOf(max));
                                }
                            }
                            textView4.setText(format);
                            linearLayout.addView(textView4, nqh.t(-2, -2, 49, 10, 0, 10, 24));
                        }
                        dwb dwbVar8 = this.n1;
                        if ((dwbVar8.channel && !dwbVar8.megagroup) || (pe2.T(dwbVar8.chat) && !this.n1.chat.megagroup)) {
                            z5 = true;
                        }
                        TextView textView5 = new TextView(getContext());
                        int M5 = nm.M(24.0f);
                        int i8 = aje.xi;
                        int u03 = aje.u0(i8, this.K0);
                        int i9 = aje.zi;
                        int u04 = aje.u0(i9, this.K0);
                        wu9 h02 = aje.h0(M5, M5, M5, M5, u03, u04, u04);
                        yje M6 = cke.M(i8);
                        yje M7 = cke.M(i9);
                        textView5.setBackground(h02);
                        cke.j(textView5, h02, M6, M7, wieVar);
                        cxh.b(textView5, 0.02f, 1.2f);
                        textView5.setEllipsize(TextUtils.TruncateAt.END);
                        textView5.setGravity(17);
                        textView5.setSingleLine(true);
                        textView5.setText(ki6.M0(z5 ? 2131746226 : 2131746225, null));
                        rh4.w(textView5, aje.Bi, wieVar, 1, 14.0f);
                        linearLayout.addView(textView5, nqh.t(-1, 48, 8388611, 14, 0, 14, 14));
                        textView5.setOnClickListener(new l00(this, j, b));
                        return;
                    }
                    e2aVar = aje.e1;
                }
                huaVar.i(e2aVar);
                dwb dwbVar72 = this.n1;
                if (dwbVar72 == null) {
                }
                isEmpty = TextUtils.isEmpty(str3);
                TextView k2 = g59.k(context, 1, 13.0f);
                int i42 = aje.l5;
                cke.X(k2, i42, wieVar);
                k2.setSingleLine(true);
                TextUtils.TruncateAt truncateAt2 = TextUtils.TruncateAt.END;
                k2.setEllipsize(truncateAt2);
                k2.setText(z4 ? ki6.M0(2131752258, null).toLowerCase() : ki6.M0(2131748280, null).toLowerCase());
                linearLayout.addView(k2, nqh.t(-2, -2, 49, 10, 0, 10, !isEmpty ? 0 : 20));
                if (!isEmpty) {
                }
                dwbVar2 = this.n1;
                if (dwbVar2 != null) {
                }
                FrameLayout frameLayout22 = new FrameLayout(getContext());
                linearLayout.addView(frameLayout22, nqh.o(-1, -2));
                RadialProgressView radialProgressView2 = new RadialProgressView(getContext(), wieVar);
                this.q1 = radialProgressView2;
                int i52 = aje.xi;
                radialProgressView2.setProgressColorKey(i52);
                radialProgressView2.setSize(nm.M(32.0f));
                radialProgressView2.setVisibility(4);
                frameLayout22.addView(radialProgressView2, nqh.e(48, 48, 17));
                TextView textView22 = new TextView(getContext());
                this.p1 = textView22;
                int M22 = nm.M(24.0f);
                int u05 = aje.u0(i52, this.K0);
                int i62 = aje.zi;
                int u022 = aje.u0(i62, this.K0);
                wu9 h03 = aje.h0(M22, M22, M22, M22, u05, u022, u022);
                yje M32 = cke.M(i52);
                yje M42 = cke.M(i62);
                textView22.setBackground(h03);
                cke.j(textView22, h03, M32, M42, wieVar);
                textView22.setEllipsize(truncateAt2);
                textView22.setGravity(17);
                textView22.setSingleLine(true);
                textView22.setText(ki6.M0(z4 ? 2131745736 : 2131745732, null));
                cke.X(textView22, aje.Bi, wieVar);
                textView22.setTextSize(1, 14.0f);
                textView22.setTypeface(nm.o());
                textView22.setOnClickListener(new View.OnClickListener() { // from class: d36
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        final g36 g36Var = g36.this;
                        tub tubVar5 = g36Var.o1;
                        final byte b2 = 0;
                        nm.i3(new Runnable() { // from class: e36
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b22 = b2;
                                g36 g36Var2 = g36Var;
                                switch (b22) {
                                    case 0:
                                        if (!g36Var2.L) {
                                            g36Var2.p1.setVisibility(4);
                                            g36Var2.q1.setVisibility(0);
                                            break;
                                        }
                                        break;
                                    default:
                                        g36Var2.dismiss();
                                        break;
                                }
                            }
                        }, 400L);
                        dwb dwbVar82 = g36Var.n1;
                        boolean z7 = z4;
                        if (dwbVar82 != null || tubVar5 == null) {
                            v0e v0eVar = new v0e();
                            v0eVar.hash = g36Var.l1;
                            ConnectionsManager.getInstance(g36Var.a).sendRequest(v0eVar, new ke7(g36Var, j, z7, v0eVar), 2);
                        } else {
                            final byte b22 = 1;
                            gj7.w1(g36Var.a).k(tubVar5.id, b6f.h(g36Var.a).f(), null, null, true, new Runnable() { // from class: e36
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b222 = b22;
                                    g36 g36Var2 = g36Var;
                                    switch (b222) {
                                        case 0:
                                            if (!g36Var2.L) {
                                                g36Var2.p1.setVisibility(4);
                                                g36Var2.q1.setVisibility(0);
                                                break;
                                            }
                                            break;
                                        default:
                                            g36Var2.dismiss();
                                            break;
                                    }
                                }
                            }, new j61(g36Var, z7, (byte) 8));
                        }
                    }
                });
                frameLayout22.addView(textView22, nqh.t(-1, 48, 8388611, 14, 0, 14, 0));
                TextView textView32 = new TextView(getContext());
                textView32.setGravity(17);
                textView32.setTextSize(1, 14.0f);
                textView32.setText(ki6.M0(z4 ? 2131745734 : 2131745730, null));
                cke.X(textView32, i42, wieVar);
                linearLayout.addView(textView32, nqh.t(-1, -2, 48, 24, 17, 24, 15));
            }
            tub tubVar5 = (tub) tLObject;
            this.o1 = tubVar5;
            j2 = tubVar5.id;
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
        imageView2.setBackground(aje.d0(aje.u0(aje.c6, this.K0), 1, -1));
        cke.s(imageView2, aje.sj, wieVar, PorterDuff.Mode.SRC_ATOP);
        imageView2.setImageResource(R.drawable.ic_layer_close);
        imageView2.setOnClickListener(new s35(this, (byte) 20));
        int M8 = nm.M(8.0f);
        imageView2.setPadding(M8, M8, M8, M8);
        frameLayout3.addView(imageView2, nqh.d(36, 36.0f, 8388661, 6.0f, 8.0f, 8.0f, 0.0f));
        cg0 cg0Var2 = new cg0(context);
        cg0Var2.setRoundRadius(nm.M(45.0f));
        linearLayout2.addView(cg0Var2, nqh.t(90, 90, 49, 0, 27, 0, 0));
        dwbVar = this.n1;
        if (dwbVar == null) {
        }
        hua huaVar2 = new hua(context);
        huaVar2.setTypeface(nm.o());
        huaVar2.setTextSize(i);
        int i32 = aje.d5;
        cke.W(huaVar2, i32, wieVar);
        huaVar2.l(str4, false);
        huaVar2.setGravity(17);
        linearLayout2.addView(huaVar2, nqh.t(-2, -2, 49, 10, 10, 10, i2 <= 0 ? 0 : i));
        if (!z) {
        }
        huaVar2.i(e2aVar);
        dwb dwbVar722 = this.n1;
        if (dwbVar722 == null) {
        }
        isEmpty = TextUtils.isEmpty(str3);
        TextView k22 = g59.k(context, 1, 13.0f);
        int i422 = aje.l5;
        cke.X(k22, i422, wieVar);
        k22.setSingleLine(true);
        TextUtils.TruncateAt truncateAt22 = TextUtils.TruncateAt.END;
        k22.setEllipsize(truncateAt22);
        k22.setText(z4 ? ki6.M0(2131752258, null).toLowerCase() : ki6.M0(2131748280, null).toLowerCase());
        linearLayout2.addView(k22, nqh.t(-2, -2, 49, 10, 0, 10, !isEmpty ? 0 : 20));
        if (!isEmpty) {
        }
        dwbVar2 = this.n1;
        if (dwbVar2 != null) {
        }
        FrameLayout frameLayout222 = new FrameLayout(getContext());
        linearLayout2.addView(frameLayout222, nqh.o(-1, -2));
        RadialProgressView radialProgressView22 = new RadialProgressView(getContext(), wieVar);
        this.q1 = radialProgressView22;
        int i522 = aje.xi;
        radialProgressView22.setProgressColorKey(i522);
        radialProgressView22.setSize(nm.M(32.0f));
        radialProgressView22.setVisibility(4);
        frameLayout222.addView(radialProgressView22, nqh.e(48, 48, 17));
        TextView textView222 = new TextView(getContext());
        this.p1 = textView222;
        int M222 = nm.M(24.0f);
        int u052 = aje.u0(i522, this.K0);
        int i622 = aje.zi;
        int u0222 = aje.u0(i622, this.K0);
        wu9 h032 = aje.h0(M222, M222, M222, M222, u052, u0222, u0222);
        yje M322 = cke.M(i522);
        yje M422 = cke.M(i622);
        textView222.setBackground(h032);
        cke.j(textView222, h032, M322, M422, wieVar);
        textView222.setEllipsize(truncateAt22);
        textView222.setGravity(17);
        textView222.setSingleLine(true);
        textView222.setText(ki6.M0(z4 ? 2131745736 : 2131745732, null));
        cke.X(textView222, aje.Bi, wieVar);
        textView222.setTextSize(1, 14.0f);
        textView222.setTypeface(nm.o());
        textView222.setOnClickListener(new View.OnClickListener() { // from class: d36
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                final g36 g36Var = g36.this;
                tub tubVar52 = g36Var.o1;
                final byte b2 = 0;
                nm.i3(new Runnable() { // from class: e36
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b222 = b2;
                        g36 g36Var2 = g36Var;
                        switch (b222) {
                            case 0:
                                if (!g36Var2.L) {
                                    g36Var2.p1.setVisibility(4);
                                    g36Var2.q1.setVisibility(0);
                                    break;
                                }
                                break;
                            default:
                                g36Var2.dismiss();
                                break;
                        }
                    }
                }, 400L);
                dwb dwbVar82 = g36Var.n1;
                boolean z7 = z4;
                if (dwbVar82 != null || tubVar52 == null) {
                    v0e v0eVar = new v0e();
                    v0eVar.hash = g36Var.l1;
                    ConnectionsManager.getInstance(g36Var.a).sendRequest(v0eVar, new ke7(g36Var, j, z7, v0eVar), 2);
                } else {
                    final byte b22 = 1;
                    gj7.w1(g36Var.a).k(tubVar52.id, b6f.h(g36Var.a).f(), null, null, true, new Runnable() { // from class: e36
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b222 = b22;
                            g36 g36Var2 = g36Var;
                            switch (b222) {
                                case 0:
                                    if (!g36Var2.L) {
                                        g36Var2.p1.setVisibility(4);
                                        g36Var2.q1.setVisibility(0);
                                        break;
                                    }
                                    break;
                                default:
                                    g36Var2.dismiss();
                                    break;
                            }
                        }
                    }, new j61(g36Var, z7, (byte) 8));
                }
            }
        });
        frameLayout222.addView(textView222, nqh.t(-1, 48, 8388611, 14, 0, 14, 0));
        TextView textView322 = new TextView(getContext());
        textView322.setGravity(17);
        textView322.setTextSize(1, 14.0f);
        textView322.setText(ki6.M0(z4 ? 2131745734 : 2131745730, null));
        cke.X(textView322, i422, wieVar);
        linearLayout2.addView(textView322, nqh.t(-1, -2, 48, 24, 17, 24, 15));
    }

    public static void A0(Context context, e eVar, u41 u41Var, boolean z) {
        if (context == null) {
            if (eVar != null) {
                eVar.getContext();
                return;
            }
            return;
        }
        if (u41Var == null) {
            u41Var = u41.b0(eVar);
        }
        k41 k41Var = new k41(context, eVar.getResourceProvider());
        k41Var.a.f(R.raw.timer_3, 28, 28, null);
        k41Var.b.setText(ki6.M0(2131745723, null));
        k41Var.c.setText(z ? ki6.M0(2131745733, null) : ki6.M0(2131745729, null));
        u41Var.b(k41Var, 2750).j();
    }

    public static CharSequence z0(TextView textView, dwb dwbVar, int i) {
        String str = dwbVar.participants.get(i).first_name;
        if (str == null) {
            str = "";
        }
        return TextUtils.ellipsize(str.trim(), textView.getPaint(), nm.M(120.0f), TextUtils.TruncateAt.END);
    }

    @Override // dz0
    public final void m0() {
        int u0;
        super.m0();
        try {
            if (this.I0 != this.k1 || (u0 = aje.u0(aje.X5, this.K0)) == this.I0) {
                return;
            }
            E(u0);
            this.k1 = this.I0;
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }
}
