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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class h36 extends dz0 {
    public static final /* synthetic */ int s1 = 0;
    public int k1;
    public final String l1;
    public final e m1;
    public final lyb n1;
    public final bxb o1;
    public final TextView p1;
    public final RadialProgressView q1;
    public v41 r1;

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
    public h36(Context context, TLObject tLObject, String str, e eVar, ule uleVar) {
        super(1, uleVar, context, false);
        String str2;
        final long j;
        long j2;
        lyb lybVar;
        int i;
        boolean z;
        boolean z2;
        boolean z3;
        int i2;
        String str3;
        String str4;
        z3a z3aVar;
        final boolean z4;
        boolean isEmpty;
        lyb lybVar2;
        boolean z5;
        String format;
        this.x0 = false;
        this.w0 = false;
        F(yle.X5);
        this.k1 = this.I0;
        this.m1 = eVar;
        if (tLObject instanceof lyb) {
            lyb lybVar3 = (lyb) tLObject;
            this.n1 = lybVar3;
            bxb bxbVar = lybVar3.chat;
            j2 = bxbVar != null ? -bxbVar.id : 0L;
        } else {
            if (!(tLObject instanceof bxb)) {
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
                imageView.setBackground(yle.d0(yle.u0(yle.c6, this.K0), 1, -1));
                ane.s(imageView, yle.sj, uleVar, PorterDuff.Mode.SRC_ATOP);
                imageView.setImageResource(R.drawable.ic_layer_close);
                imageView.setOnClickListener(new t35(this, (byte) 20));
                int M = nm.M(8.0f);
                imageView.setPadding(M, M, M, M);
                frameLayout.addView(imageView, euh.d(36, 36.0f, 8388661, 6.0f, 8.0f, 8.0f, 0.0f));
                cg0 cg0Var = new cg0(context);
                cg0Var.setRoundRadius(nm.M(45.0f));
                linearLayout.addView(cg0Var, euh.t(90, 90, 49, 0, 27, 0, 0));
                lybVar = this.n1;
                if (lybVar == null) {
                    if (lybVar.chat != null) {
                        sd0 sd0Var = new sd0(this.n1.chat);
                        lyb lybVar4 = this.n1;
                        bxb bxbVar2 = lybVar4.chat;
                        String str5 = bxbVar2.title;
                        i2 = bxbVar2.participants_count;
                        cg0Var.a.S(bxbVar2, sd0Var, lybVar4);
                        cg0Var.f();
                        str4 = str5;
                        i = 20;
                    } else {
                        sd0 sd0Var2 = new sd0((ule) null);
                        i = 20;
                        sd0Var2.j(0L, this.n1.title, null, null);
                        lyb lybVar5 = this.n1;
                        String str6 = lybVar5.title;
                        i2 = lybVar5.participants_count;
                        cg0Var.m(au5.i(pg4.y(lybVar5.photo.sizes, 50, false, null, false), this.n1.photo), "50_50", sd0Var2, this.n1);
                        str4 = str6;
                    }
                    lyb lybVar6 = this.n1;
                    str3 = lybVar6.about;
                    z2 = lybVar6.verified;
                    z3 = lybVar6.fake;
                    z = lybVar6.scam;
                } else {
                    i = 20;
                    if (this.o1 != null) {
                        sd0 sd0Var3 = new sd0(this.o1);
                        str4 = this.o1.title;
                        dxb P0 = mk7.w1(this.a).P0(this.o1.id);
                        String str7 = P0 != null ? P0.about : null;
                        i2 = Math.max(this.o1.participants_count, P0 != null ? P0.participants_count : 0);
                        bxb bxbVar3 = this.o1;
                        cg0Var.a.S(bxbVar3, sd0Var3, bxbVar3);
                        cg0Var.f();
                        bxb bxbVar4 = this.o1;
                        z2 = bxbVar4.verified;
                        boolean z6 = bxbVar4.fake;
                        z = bxbVar4.scam;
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
                bwa bwaVar = new bwa(context);
                bwaVar.setTypeface(nm.o());
                bwaVar.setTextSize(i);
                int i3 = yle.d5;
                ane.W(bwaVar, i3, uleVar);
                bwaVar.l(str4, false);
                bwaVar.setGravity(17);
                linearLayout.addView(bwaVar, euh.t(-2, -2, 49, 10, 10, 10, i2 <= 0 ? 0 : i));
                if (!z) {
                    z3aVar = yle.d1;
                } else {
                    if (!z3) {
                        if (z2) {
                            bwaVar.i(new wo2(yle.c1, yle.g1));
                        }
                        lyb lybVar7 = this.n1;
                        z4 = (lybVar7 == null && ((lybVar7.channel && !lybVar7.megagroup) || qe2.V(lybVar7.chat))) || (qe2.T(this.o1) && !this.o1.megagroup);
                        isEmpty = TextUtils.isEmpty(str3);
                        TextView k = y69.k(context, 1, 13.0f);
                        int i4 = yle.l5;
                        ane.X(k, i4, uleVar);
                        k.setSingleLine(true);
                        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                        k.setEllipsize(truncateAt);
                        k.setText(z4 ? fj6.M0(2131752258, null).toLowerCase() : fj6.M0(2131748247, null).toLowerCase());
                        linearLayout.addView(k, euh.t(-2, -2, 49, 10, 0, 10, !isEmpty ? 0 : 20));
                        if (!isEmpty) {
                            TextView textView = new TextView(context);
                            textView.setGravity(17);
                            textView.setText(str3);
                            ane.X(textView, i3, uleVar);
                            textView.setTextSize(1, 15.0f);
                            linearLayout.addView(textView, euh.t(-1, -2, 48, 24, 10, 24, 20));
                        }
                        lybVar2 = this.n1;
                        if (lybVar2 != null || lybVar2.request_needed) {
                            FrameLayout frameLayout2 = new FrameLayout(getContext());
                            linearLayout.addView(frameLayout2, euh.o(-1, -2));
                            RadialProgressView radialProgressView = new RadialProgressView(getContext(), uleVar);
                            this.q1 = radialProgressView;
                            int i5 = yle.xi;
                            radialProgressView.setProgressColorKey(i5);
                            radialProgressView.setSize(nm.M(32.0f));
                            radialProgressView.setVisibility(4);
                            frameLayout2.addView(radialProgressView, euh.e(48, 48, 17));
                            TextView textView2 = new TextView(getContext());
                            this.p1 = textView2;
                            int M2 = nm.M(24.0f);
                            int u0 = yle.u0(i5, this.K0);
                            int i6 = yle.zi;
                            int u02 = yle.u0(i6, this.K0);
                            qw9 h0 = yle.h0(M2, M2, M2, M2, u0, u02, u02);
                            wme M3 = ane.M(i5);
                            wme M4 = ane.M(i6);
                            textView2.setBackground(h0);
                            ane.j(textView2, h0, M3, M4, uleVar);
                            textView2.setEllipsize(truncateAt);
                            textView2.setGravity(17);
                            textView2.setSingleLine(true);
                            textView2.setText(fj6.M0(z4 ? 2131745703 : 2131745699, null));
                            ane.X(textView2, yle.Bi, uleVar);
                            textView2.setTextSize(1, 14.0f);
                            textView2.setTypeface(nm.o());
                            textView2.setOnClickListener(new View.OnClickListener() { // from class: e36
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    final h36 h36Var = h36.this;
                                    bxb bxbVar5 = h36Var.o1;
                                    final byte b = 0;
                                    nm.i3(new Runnable() { // from class: f36
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b2 = b;
                                            h36 h36Var2 = h36Var;
                                            switch (b2) {
                                                case 0:
                                                    if (!h36Var2.L) {
                                                        h36Var2.p1.setVisibility(4);
                                                        h36Var2.q1.setVisibility(0);
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    h36Var2.dismiss();
                                                    break;
                                            }
                                        }
                                    }, 400L);
                                    lyb lybVar8 = h36Var.n1;
                                    boolean z7 = z4;
                                    if (lybVar8 != null || bxbVar5 == null) {
                                        s3e s3eVar = new s3e();
                                        s3eVar.hash = h36Var.l1;
                                        ConnectionsManager.getInstance(h36Var.a).sendRequest(s3eVar, new rf7(h36Var, j, z7, s3eVar), 2);
                                    } else {
                                        final byte b2 = 1;
                                        mk7.w1(h36Var.a).k(bxbVar5.id, t9f.h(h36Var.a).f(), null, null, true, new Runnable() { // from class: f36
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b22 = b2;
                                                h36 h36Var2 = h36Var;
                                                switch (b22) {
                                                    case 0:
                                                        if (!h36Var2.L) {
                                                            h36Var2.p1.setVisibility(4);
                                                            h36Var2.q1.setVisibility(0);
                                                            break;
                                                        }
                                                        break;
                                                    default:
                                                        h36Var2.dismiss();
                                                        break;
                                                }
                                            }
                                        }, new k61(h36Var, z7, (byte) 8));
                                    }
                                }
                            });
                            frameLayout2.addView(textView2, euh.t(-1, 48, 8388611, 14, 0, 14, 0));
                            TextView textView3 = new TextView(getContext());
                            textView3.setGravity(17);
                            textView3.setTextSize(1, 14.0f);
                            textView3.setText(fj6.M0(z4 ? 2131745701 : 2131745697, null));
                            ane.X(textView3, i4, uleVar);
                            linearLayout.addView(textView3, euh.t(-1, -2, 48, 24, 17, 24, 15));
                        }
                        byte b = 3;
                        if (lybVar2.participants.isEmpty()) {
                            z5 = false;
                        } else {
                            int min = Math.min(this.n1.participants.size(), 3);
                            ie0 ie0Var = new ie0(context, false);
                            ie0Var.setAvatarsTextSize(nm.M(20.0f));
                            ie0Var.setSize(nm.M(38.0f));
                            ie0Var.setCount(min);
                            ie0Var.setStepFactor(0.65f);
                            for (int i7 = 0; i7 < min; i7++) {
                                ie0Var.b(i7, t9f.w0, this.n1.participants.get(i7));
                            }
                            ie0Var.a(false);
                            linearLayout.addView(ie0Var, euh.t((int) (((min - 1) * 25.699999f) + 38.0f), 44, 17, 0, 2, 0, 4));
                            TextView textView4 = new TextView(context);
                            textView4.setTextSize(1, 13.0f);
                            ane.X(textView4, yle.l5, uleVar);
                            textView4.setGravity(17);
                            if (min == 1) {
                                z5 = false;
                                format = z0(textView4, this.n1, 0).toString();
                            } else {
                                z5 = false;
                                if (min == 2) {
                                    format = fj6.a0("RequestToJoinMembersTwo", null, 2131745691, z0(textView4, this.n1, 0), z0(textView4, this.n1, 1));
                                } else if (i2 == 3) {
                                    format = fj6.a0("RequestToJoinMembersThree", null, 2131745692, z0(textView4, this.n1, 0), z0(textView4, this.n1, 1), z0(textView4, this.n1, 2));
                                    z5 = false;
                                } else {
                                    int max = Math.max(i2 - min, 2);
                                    z5 = false;
                                    format = String.format(fj6.J0(max, "RequestToJoinMembersAll"), z0(textView4, this.n1, 0), z0(textView4, this.n1, 1), Integer.valueOf(max));
                                }
                            }
                            textView4.setText(format);
                            linearLayout.addView(textView4, euh.t(-2, -2, 49, 10, 0, 10, 24));
                        }
                        lyb lybVar8 = this.n1;
                        if ((lybVar8.channel && !lybVar8.megagroup) || (qe2.T(lybVar8.chat) && !this.n1.chat.megagroup)) {
                            z5 = true;
                        }
                        TextView textView5 = new TextView(getContext());
                        int M5 = nm.M(24.0f);
                        int i8 = yle.xi;
                        int u03 = yle.u0(i8, this.K0);
                        int i9 = yle.zi;
                        int u04 = yle.u0(i9, this.K0);
                        qw9 h02 = yle.h0(M5, M5, M5, M5, u03, u04, u04);
                        wme M6 = ane.M(i8);
                        wme M7 = ane.M(i9);
                        textView5.setBackground(h02);
                        ane.j(textView5, h02, M6, M7, uleVar);
                        u0i.b(textView5, 0.02f, 1.2f);
                        textView5.setEllipsize(TextUtils.TruncateAt.END);
                        textView5.setGravity(17);
                        textView5.setSingleLine(true);
                        textView5.setText(fj6.M0(z5 ? 2131746193 : 2131746192, null));
                        sh4.w(textView5, yle.Bi, uleVar, 1, 14.0f);
                        linearLayout.addView(textView5, euh.t(-1, 48, 8388611, 14, 0, 14, 14));
                        textView5.setOnClickListener(new l00(this, j, b));
                        return;
                    }
                    z3aVar = yle.e1;
                }
                bwaVar.i(z3aVar);
                lyb lybVar72 = this.n1;
                if (lybVar72 == null) {
                }
                isEmpty = TextUtils.isEmpty(str3);
                TextView k2 = y69.k(context, 1, 13.0f);
                int i42 = yle.l5;
                ane.X(k2, i42, uleVar);
                k2.setSingleLine(true);
                TextUtils.TruncateAt truncateAt2 = TextUtils.TruncateAt.END;
                k2.setEllipsize(truncateAt2);
                k2.setText(z4 ? fj6.M0(2131752258, null).toLowerCase() : fj6.M0(2131748247, null).toLowerCase());
                linearLayout.addView(k2, euh.t(-2, -2, 49, 10, 0, 10, !isEmpty ? 0 : 20));
                if (!isEmpty) {
                }
                lybVar2 = this.n1;
                if (lybVar2 != null) {
                }
                FrameLayout frameLayout22 = new FrameLayout(getContext());
                linearLayout.addView(frameLayout22, euh.o(-1, -2));
                RadialProgressView radialProgressView2 = new RadialProgressView(getContext(), uleVar);
                this.q1 = radialProgressView2;
                int i52 = yle.xi;
                radialProgressView2.setProgressColorKey(i52);
                radialProgressView2.setSize(nm.M(32.0f));
                radialProgressView2.setVisibility(4);
                frameLayout22.addView(radialProgressView2, euh.e(48, 48, 17));
                TextView textView22 = new TextView(getContext());
                this.p1 = textView22;
                int M22 = nm.M(24.0f);
                int u05 = yle.u0(i52, this.K0);
                int i62 = yle.zi;
                int u022 = yle.u0(i62, this.K0);
                qw9 h03 = yle.h0(M22, M22, M22, M22, u05, u022, u022);
                wme M32 = ane.M(i52);
                wme M42 = ane.M(i62);
                textView22.setBackground(h03);
                ane.j(textView22, h03, M32, M42, uleVar);
                textView22.setEllipsize(truncateAt2);
                textView22.setGravity(17);
                textView22.setSingleLine(true);
                textView22.setText(fj6.M0(z4 ? 2131745703 : 2131745699, null));
                ane.X(textView22, yle.Bi, uleVar);
                textView22.setTextSize(1, 14.0f);
                textView22.setTypeface(nm.o());
                textView22.setOnClickListener(new View.OnClickListener() { // from class: e36
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        final h36 h36Var = h36.this;
                        bxb bxbVar5 = h36Var.o1;
                        final byte b2 = 0;
                        nm.i3(new Runnable() { // from class: f36
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b22 = b2;
                                h36 h36Var2 = h36Var;
                                switch (b22) {
                                    case 0:
                                        if (!h36Var2.L) {
                                            h36Var2.p1.setVisibility(4);
                                            h36Var2.q1.setVisibility(0);
                                            break;
                                        }
                                        break;
                                    default:
                                        h36Var2.dismiss();
                                        break;
                                }
                            }
                        }, 400L);
                        lyb lybVar82 = h36Var.n1;
                        boolean z7 = z4;
                        if (lybVar82 != null || bxbVar5 == null) {
                            s3e s3eVar = new s3e();
                            s3eVar.hash = h36Var.l1;
                            ConnectionsManager.getInstance(h36Var.a).sendRequest(s3eVar, new rf7(h36Var, j, z7, s3eVar), 2);
                        } else {
                            final byte b22 = 1;
                            mk7.w1(h36Var.a).k(bxbVar5.id, t9f.h(h36Var.a).f(), null, null, true, new Runnable() { // from class: f36
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b222 = b22;
                                    h36 h36Var2 = h36Var;
                                    switch (b222) {
                                        case 0:
                                            if (!h36Var2.L) {
                                                h36Var2.p1.setVisibility(4);
                                                h36Var2.q1.setVisibility(0);
                                                break;
                                            }
                                            break;
                                        default:
                                            h36Var2.dismiss();
                                            break;
                                    }
                                }
                            }, new k61(h36Var, z7, (byte) 8));
                        }
                    }
                });
                frameLayout22.addView(textView22, euh.t(-1, 48, 8388611, 14, 0, 14, 0));
                TextView textView32 = new TextView(getContext());
                textView32.setGravity(17);
                textView32.setTextSize(1, 14.0f);
                textView32.setText(fj6.M0(z4 ? 2131745701 : 2131745697, null));
                ane.X(textView32, i42, uleVar);
                linearLayout.addView(textView32, euh.t(-1, -2, 48, 24, 17, 24, 15));
            }
            bxb bxbVar5 = (bxb) tLObject;
            this.o1 = bxbVar5;
            j2 = bxbVar5.id;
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
        imageView2.setBackground(yle.d0(yle.u0(yle.c6, this.K0), 1, -1));
        ane.s(imageView2, yle.sj, uleVar, PorterDuff.Mode.SRC_ATOP);
        imageView2.setImageResource(R.drawable.ic_layer_close);
        imageView2.setOnClickListener(new t35(this, (byte) 20));
        int M8 = nm.M(8.0f);
        imageView2.setPadding(M8, M8, M8, M8);
        frameLayout3.addView(imageView2, euh.d(36, 36.0f, 8388661, 6.0f, 8.0f, 8.0f, 0.0f));
        cg0 cg0Var2 = new cg0(context);
        cg0Var2.setRoundRadius(nm.M(45.0f));
        linearLayout2.addView(cg0Var2, euh.t(90, 90, 49, 0, 27, 0, 0));
        lybVar = this.n1;
        if (lybVar == null) {
        }
        bwa bwaVar2 = new bwa(context);
        bwaVar2.setTypeface(nm.o());
        bwaVar2.setTextSize(i);
        int i32 = yle.d5;
        ane.W(bwaVar2, i32, uleVar);
        bwaVar2.l(str4, false);
        bwaVar2.setGravity(17);
        linearLayout2.addView(bwaVar2, euh.t(-2, -2, 49, 10, 10, 10, i2 <= 0 ? 0 : i));
        if (!z) {
        }
        bwaVar2.i(z3aVar);
        lyb lybVar722 = this.n1;
        if (lybVar722 == null) {
        }
        isEmpty = TextUtils.isEmpty(str3);
        TextView k22 = y69.k(context, 1, 13.0f);
        int i422 = yle.l5;
        ane.X(k22, i422, uleVar);
        k22.setSingleLine(true);
        TextUtils.TruncateAt truncateAt22 = TextUtils.TruncateAt.END;
        k22.setEllipsize(truncateAt22);
        k22.setText(z4 ? fj6.M0(2131752258, null).toLowerCase() : fj6.M0(2131748247, null).toLowerCase());
        linearLayout2.addView(k22, euh.t(-2, -2, 49, 10, 0, 10, !isEmpty ? 0 : 20));
        if (!isEmpty) {
        }
        lybVar2 = this.n1;
        if (lybVar2 != null) {
        }
        FrameLayout frameLayout222 = new FrameLayout(getContext());
        linearLayout2.addView(frameLayout222, euh.o(-1, -2));
        RadialProgressView radialProgressView22 = new RadialProgressView(getContext(), uleVar);
        this.q1 = radialProgressView22;
        int i522 = yle.xi;
        radialProgressView22.setProgressColorKey(i522);
        radialProgressView22.setSize(nm.M(32.0f));
        radialProgressView22.setVisibility(4);
        frameLayout222.addView(radialProgressView22, euh.e(48, 48, 17));
        TextView textView222 = new TextView(getContext());
        this.p1 = textView222;
        int M222 = nm.M(24.0f);
        int u052 = yle.u0(i522, this.K0);
        int i622 = yle.zi;
        int u0222 = yle.u0(i622, this.K0);
        qw9 h032 = yle.h0(M222, M222, M222, M222, u052, u0222, u0222);
        wme M322 = ane.M(i522);
        wme M422 = ane.M(i622);
        textView222.setBackground(h032);
        ane.j(textView222, h032, M322, M422, uleVar);
        textView222.setEllipsize(truncateAt22);
        textView222.setGravity(17);
        textView222.setSingleLine(true);
        textView222.setText(fj6.M0(z4 ? 2131745703 : 2131745699, null));
        ane.X(textView222, yle.Bi, uleVar);
        textView222.setTextSize(1, 14.0f);
        textView222.setTypeface(nm.o());
        textView222.setOnClickListener(new View.OnClickListener() { // from class: e36
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                final h36 h36Var = h36.this;
                bxb bxbVar52 = h36Var.o1;
                final byte b2 = 0;
                nm.i3(new Runnable() { // from class: f36
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b222 = b2;
                        h36 h36Var2 = h36Var;
                        switch (b222) {
                            case 0:
                                if (!h36Var2.L) {
                                    h36Var2.p1.setVisibility(4);
                                    h36Var2.q1.setVisibility(0);
                                    break;
                                }
                                break;
                            default:
                                h36Var2.dismiss();
                                break;
                        }
                    }
                }, 400L);
                lyb lybVar82 = h36Var.n1;
                boolean z7 = z4;
                if (lybVar82 != null || bxbVar52 == null) {
                    s3e s3eVar = new s3e();
                    s3eVar.hash = h36Var.l1;
                    ConnectionsManager.getInstance(h36Var.a).sendRequest(s3eVar, new rf7(h36Var, j, z7, s3eVar), 2);
                } else {
                    final byte b22 = 1;
                    mk7.w1(h36Var.a).k(bxbVar52.id, t9f.h(h36Var.a).f(), null, null, true, new Runnable() { // from class: f36
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b222 = b22;
                            h36 h36Var2 = h36Var;
                            switch (b222) {
                                case 0:
                                    if (!h36Var2.L) {
                                        h36Var2.p1.setVisibility(4);
                                        h36Var2.q1.setVisibility(0);
                                        break;
                                    }
                                    break;
                                default:
                                    h36Var2.dismiss();
                                    break;
                            }
                        }
                    }, new k61(h36Var, z7, (byte) 8));
                }
            }
        });
        frameLayout222.addView(textView222, euh.t(-1, 48, 8388611, 14, 0, 14, 0));
        TextView textView322 = new TextView(getContext());
        textView322.setGravity(17);
        textView322.setTextSize(1, 14.0f);
        textView322.setText(fj6.M0(z4 ? 2131745701 : 2131745697, null));
        ane.X(textView322, i422, uleVar);
        linearLayout2.addView(textView322, euh.t(-1, -2, 48, 24, 17, 24, 15));
    }

    public static void A0(Context context, e eVar, v41 v41Var, boolean z) {
        if (context == null) {
            if (eVar != null) {
                eVar.getContext();
                return;
            }
            return;
        }
        if (v41Var == null) {
            v41Var = v41.b0(eVar);
        }
        l41 l41Var = new l41(context, eVar.getResourceProvider());
        l41Var.a.f(R.raw.timer_3, 28, 28, null);
        l41Var.b.setText(fj6.M0(2131745690, null));
        l41Var.c.setText(z ? fj6.M0(2131745700, null) : fj6.M0(2131745696, null));
        v41Var.b(l41Var, 2750).j();
    }

    public static CharSequence z0(TextView textView, lyb lybVar, int i) {
        String str = lybVar.participants.get(i).first_name;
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
            if (this.I0 != this.k1 || (u0 = yle.u0(yle.X5, this.K0)) == this.I0) {
                return;
            }
            E(u0);
            this.k1 = this.I0;
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }
}
